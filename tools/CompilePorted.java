import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import javax.tools.*;
import org.objectweb.asm.*;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.objectweb.asm.Opcodes.*;

/**
 * Compile the recovered source roots with javac. Write straight to a JAR so
 * that classes such as I2.a and I2.A never share an output path on Windows.
 * All executable code comes from Java. The optional JSON lines only describe
 * names, annotations and JVM attributes missing from Java's type system.
 */
public final class CompilePorted {
    static final class Attributes {
        String name;
        Map<String,String> methods = Map.of();
        Map<String,String> signatures = Map.of();
        Map<String,Integer> flags = Map.of();
        Map<String,String[]> exceptions = Map.of();
        Map<String,JsonElement> kotlin;
        String[] outer;
        String[] inner;
        Map<String,String[]> members = Map.of();
    }

    private static void kotlinMetadata(ClassVisitor cv, Map<String,JsonElement> metadata) {
        var annotation = cv.visitAnnotation("Lkotlin/Metadata;", true);
        metadata.forEach((key, value) -> {
            if (value.isJsonArray()) {
                var array = annotation.visitArray(key);
                for (JsonElement element : value.getAsJsonArray()) {
                    if (element.getAsJsonPrimitive().isNumber()) array.visit(null, element.getAsInt());
                    else array.visit(null, element.getAsString());
                }
                array.visitEnd();
            } else if (value.getAsJsonPrimitive().isNumber()) {
                annotation.visit(key, value.getAsInt());
            } else {
                annotation.visit(key, value.getAsString());
            }
        });
        annotation.visitEnd();
    }

    private static String originalName(Map<String,Attributes> index, String owner, String name, String desc) {
        var attr = index.get(owner);
        return attr == null || attr.methods.isEmpty() ? name : attr.methods.getOrDefault(name + desc, name);
    }

    private static byte[] restoreAttributes(byte[] input, Map<String,Attributes> index) {
        var reader = new ClassReader(input);
        var writer = new ClassWriter(0);
        String owner = reader.getClassName();
        var attr = index.getOrDefault(owner, new Attributes());
        reader.accept(new ClassVisitor(ASM9, writer) {
            private int access(String key, int flags) {
                return flags | attr.flags.getOrDefault(key, 0);
            }

            @Override
            public void visit(int version, int flags, String name, String signature,
                              String parent, String[] interfaces) {
                super.visit(version, access("", flags), name, attr.signatures.getOrDefault("", signature),
                        parent, interfaces);
                if (attr.outer != null) super.visitOuterClass(attr.outer[0], attr.outer[1], attr.outer[2]);
                if (attr.kotlin != null) kotlinMetadata(cv, attr.kotlin);
                if ((access("", flags) & ACC_DEPRECATED) != 0)
                    cv.visitAnnotation("Ljava/lang/Deprecated;", true).visitEnd();
            }

            @Override
            public FieldVisitor visitField(int flags, String name, String desc, String signature, Object value) {
                String key = name + ":" + desc;
                var field = super.visitField(access(key, flags), name, desc,
                        attr.signatures.getOrDefault(key, signature), value);
                if ((access(key, flags) & ACC_DEPRECATED) != 0)
                    field.visitAnnotation("Ljava/lang/Deprecated;", true).visitEnd();
                return field;
            }

            @Override
            public MethodVisitor visitMethod(int flags, String name, String desc, String signature,
                                             String[] exceptions) {
                String original = originalName(index, owner, name, desc);
                String key = original + desc;
                var method = super.visitMethod(access(key, flags), original, desc,
                        attr.signatures.getOrDefault(key, signature), attr.exceptions.getOrDefault(key, exceptions));
                if ((access(key, flags) & ACC_DEPRECATED) != 0)
                    method.visitAnnotation("Ljava/lang/Deprecated;", true).visitEnd();
                return new MethodVisitor(ASM9, method) {
                    @Override
                    public void visitMethodInsn(int opcode, String target, String methodName,
                                                String descriptor, boolean itf) {
                        super.visitMethodInsn(opcode, target, originalName(index, target, methodName, descriptor),
                                descriptor, itf);
                    }
                };
            }

            private void innerClass(String type, String[] info) {
                super.visitInnerClass(type, info[0], info[1], Integer.parseInt(info[2]));
            }

            @Override
            public void visitEnd() {
                if (attr.inner != null) innerClass(owner, attr.inner);
                attr.members.forEach(this::innerClass);
                super.visitEnd();
            }
        }, 0);
        return writer.toByteArray();
    }

    private static final class JarOutput extends ForwardingJavaFileManager<StandardJavaFileManager> {
        private final JarOutputStream jar;
        private final Map<String,Attributes> attributes;
        private final Set<String> direct;

        JarOutput(StandardJavaFileManager manager, JarOutputStream jar, Map<String,Attributes> attributes,
                  Set<String> direct) {
            super(manager);
            this.jar = jar;
            this.attributes = attributes;
            this.direct = direct;
        }

        @Override
        public JavaFileObject getJavaFileForOutput(Location location, String name,
                                                   JavaFileObject.Kind kind, FileObject sibling) {
            String path = name.replace('.', '/') + kind.extension;
            return new SimpleJavaFileObject(URI.create("mem:///" + path), kind) {
                @Override
                public OutputStream openOutputStream() {
                    return new ByteArrayOutputStream() {
                        @Override
                        public void close() throws IOException {
                            var entry = new JarEntry(path);
                            entry.setTime(0);
                            jar.putNextEntry(entry);
                            // Sources in readable*/java are final as emitted by javac.
                            // Only the older ported sources use metadata restoration.
                            if (direct.contains(name)) writeTo(jar);
                            else jar.write(restoreAttributes(toByteArray(), attributes));
                            jar.closeEntry();
                        }
                    };
                }
            };
        }
    }

    public static void main(String[] args) throws IOException {
        var module = Path.of(args[0]);
        var destination = Path.of(args[1]);
        var sources = new ArrayList<Path>();
        var direct = new HashSet<String>();
        for (String line : Files.readAllLines(module.resolve("sources.tsv"))) {
            String[] entry = line.split("\t", -1);
            String file = entry[2];
            boolean readable = file.startsWith("src/readable");
            if (readable) direct.add(entry[0]);
            if ((readable || file.startsWith("src/ported")) && file.endsWith(".java"))
                sources.add(module.resolve(file).normalize());
        }
        var attributes = new HashMap<String,Attributes>();
        var gson = new Gson();
        try (var lines = Files.lines(module.resolve("attributes.jsonl"))) {
            lines.forEach(line -> {
                var item = gson.fromJson(line, Attributes.class);
                if (attributes.put(item.name, item) != null)
                    throw new IllegalArgumentException("Duplicate attributes for " + item.name);
            });
        }
        Files.createDirectories(destination.getParent());
        var compiler = ToolProvider.getSystemJavaCompiler();
        try (var manager = compiler.getStandardFileManager(null, Locale.ROOT, UTF_8);
             var jar = new JarOutputStream(Files.newOutputStream(destination))) {
            var output = new JarOutput(manager, jar, attributes, direct);
            var options = List.of("-encoding", "UTF-8", "-proc:none", "-source", "8", "-target", "8",
                    "-Xlint:none", "-classpath", args[2]);
            var files = manager.getJavaFileObjectsFromPaths(sources);
            if (!compiler.getTask(null, output, null, options, null, files).call())
                throw new IOException("Java compilation failed in " + module.getFileName());
        }
        System.out.println("Compiled " + sources.size() + " Java sources (" + direct.size()
                + " direct) to " + destination);
    }
}
