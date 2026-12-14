import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.ClassWriter;
import static org.objectweb.asm.Opcodes.*;

/** Builds javac's compile-only view directly from Smali declarations. */
public final class Headers {
    private static int access(String[] words) {
        int flags = 0;
        for (int i = 1; i < words.length - 1; ++i) {
            flags |= switch (words[i]) {
                case "public" -> ACC_PUBLIC;
                case "protected" -> ACC_PROTECTED;
                case "private" -> ACC_PRIVATE;
                case "static" -> ACC_STATIC;
                case "final" -> ACC_FINAL;
                case "abstract" -> ACC_ABSTRACT;
                case "native" -> ACC_NATIVE;
                case "interface" -> ACC_INTERFACE;
                case "annotation" -> ACC_ANNOTATION;
                case "enum" -> ACC_ENUM;
                case "varargs" -> ACC_VARARGS;
                case "volatile" -> ACC_VOLATILE;
                case "transient" -> ACC_TRANSIENT;
                default -> 0;
            };
        }
        return flags;
    }

    private static String name(String descriptor) {
        return descriptor.substring(1, descriptor.length() - 1);
    }

    private static byte[] stub(Path file, String type, Queue<String> dependencies) throws IOException {
        int modifiers = 0;
        String parent = null;
        List<String> interfaces = new ArrayList<>();
        List<String[]> members = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            if (line.startsWith(".class ")) {
                String[] parts = line.split(" +");
                if (!name(parts[parts.length-1]).equals(type)) throw new IOException("Wrong class in " + file);
                modifiers = access(parts);
            } else if (line.startsWith(".super ")) {
                parent = name(line.substring(7));
                dependencies.add(parent);
            } else if (line.startsWith(".implements ")) {
                String iface = name(line.substring(12));
                interfaces.add(iface);
                dependencies.add(iface);
            } else if (line.startsWith(".field ") || line.startsWith(".method ")) {
                members.add(line.split(" = ", 2)[0].split(" +"));
            }
        }
        var cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        String signature = null;
        if ("java/lang/Enum".equals(parent)) {
            var generic = new StringBuilder("Ljava/lang/Enum<L").append(type).append(";>;");
            for (String iface : interfaces) generic.append('L').append(iface).append(';');
            signature = generic.toString();
        }
        cw.visit(V1_8, modifiers, type, signature, parent, interfaces.toArray(String[]::new));
        for (String[] member : members) {
            String entry = member[member.length-1];
            int flags = access(member);
            if (member[0].equals(".field")) {
                int sep = entry.indexOf(':');
                cw.visitField(flags, entry.substring(0,sep), entry.substring(sep+1), null, null).visitEnd();
            } else if (!entry.startsWith("<clinit>")) {
                int sep = entry.indexOf('(');
                var mv = cw.visitMethod(flags, entry.substring(0,sep), entry.substring(sep), null, null);
                if ((flags & (ACC_ABSTRACT | ACC_NATIVE)) == 0) {
                    mv.visitCode();
                    mv.visitInsn(ACONST_NULL);
                    mv.visitInsn(ATHROW);
                    mv.visitMaxs(0, 0);
                }
                mv.visitEnd();
            }
        }
        cw.visitEnd();
        return cw.toByteArray();
    }

    public static void main(String[] args) throws IOException {
        Path module = Path.of(args[0]);
        Path output = Path.of(args[1]);
        Map<String,Path> index = new HashMap<>();
        var rows = Files.readAllLines(module.resolve("sources.tsv"));
        for (String row : rows.subList(1, rows.size())) {
            String[] fields = row.split("\t");
            if (fields[2].endsWith(".smali")) index.put(fields[0].replace('.', '/'), module.resolve(fields[2]));
        }
        Queue<String> queue = new ArrayDeque<>();
        Collection<String> requested = args.length > 2 && "--all".equals(args[2])
                ? new TreeSet<>(index.keySet()) : Files.readAllLines(module.resolve("headers.txt"));
        for (String line : requested) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String type = line.trim().replace('.', '/');
            if (!index.containsKey(type)) throw new IOException("Unknown Smali type " + line);
            queue.add(type);
        }
        Set<String> seen = new HashSet<>();
        Files.createDirectories(output.getParent());
        try (var jar = new JarOutputStream(Files.newOutputStream(output))) {
            while (!queue.isEmpty()) {
                String type = queue.remove();
                if (!index.containsKey(type) || !seen.add(type)) continue;
                if (type.contains("$")) queue.add(type.substring(0, type.indexOf('$')));
                var entry = new JarEntry(type + ".class");
                entry.setTime(0);
                jar.putNextEntry(entry);
                jar.write(stub(index.get(type), type, queue));
                jar.closeEntry();
            }
        }
        System.out.println("Generated " + seen.size() + " compile-only declarations from Smali");
    }
}
