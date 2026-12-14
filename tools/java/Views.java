import org.objectweb.asm.*;
import java.util.*;
import java.util.jar.*;
import java.io.*;
import java.nio.file.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Compile-only, erased Java views of Android and application symbols. References
 * use Object, and int represents every integral value smaller than a long.
 * The linker restores the exact owner, descriptor and invocation kind.
 */
final class Views {
    static final String OBJ = "Ljava/lang/Object;";
    static String erased(Type t) {
        return switch (t.getSort()) {
            case Type.ARRAY, Type.OBJECT -> OBJ;
            case Type.SHORT, Type.BYTE, Type.CHAR, Type.BOOLEAN -> "I";
            default -> t.getDescriptor();
        };
    }
    static String descriptor(String signature) {
        if (signature.isEmpty()) return "()" + OBJ;
        int at = signature.indexOf('(');
        if (at < 0) return erased(Type.getType(signature.substring(signature.indexOf(':') + 1)));
        Type mt = Type.getMethodType(signature.substring(at));
        var s = new StringBuilder("(");
        for (var t : mt.getArgumentTypes()) s.append(erased(t));
        return s.append(")").append(erased(mt.getReturnType())).toString();
    }

    record Member(String mode, String alias, String original) {
        String desc() { return descriptor(original); }
        String id() { return alias + desc(); }
    }
    static final class View {
        final String type;
        final boolean handler;
        final List<Member> members = new ArrayList<>();
        View(String type, boolean handler) {
            this.type = type;
            this.handler = handler;
        }
    }
    static Map<String,View> read(Path file) throws IOException {
        var index = new LinkedHashMap<String,View>();
        try (var rows = Files.newBufferedReader(file)) {
            String row;
            while ((row = rows.readLine()) != null) {
                String[] item = row.split("\t", -1);
                if (item[0].equals("type") || item[0].equals("exception")) {
                    if (index.put(item[1], new View(item[2], item[0].equals("exception"))) != null)
                        throw new IOException("Duplicate view " + item[1]);
                } else index.get(item[1]).members.add(new Member(item[0], item[2], item[0].equals("new") ? "" : item[3]));
            }
        }
        return index;
    }

    static void put(JarOutputStream jar, String name, byte[] bytes) throws IOException {
        var e = new JarEntry(name + ".class");
        e.setTime(0);
        jar.putNextEntry(e);
        jar.write(bytes);
        jar.closeEntry();
    }
    static void generate(Path file, Path output) throws IOException {
        Files.createDirectories(output.getParent());
        try (var jar = new JarOutputStream(new BufferedOutputStream(Files.newOutputStream(output)))) {
            for (var e : read(file).entrySet()) {
                var view = e.getValue();
                var cw = new ClassWriter(0);
                cw.visit(V1_8, ACC_PUBLIC, e.getKey(), null,
                         view.handler ? "java/lang/RuntimeException" : "java/lang/Object", null);
                for (var m : view.members) {
                    int flags = ACC_PUBLIC;
                    if (m.mode.equals("static") || m.mode.equals("new")) flags |= ACC_STATIC;
                    String desc = m.desc();
                    if (desc.startsWith("(")) cw.visitMethod(flags|ACC_NATIVE, m.alias, desc, null, null).visitEnd();
                    else cw.visitField(flags, m.alias, desc, null, null).visitEnd();
                }
                cw.visitEnd();
                put(jar, e.getKey(), cw.toByteArray());
            }
            var cw = new ClassWriter(0);
            cw.visit(V1_8, ACC_PUBLIC, "bridge/Runtime", null, "java/lang/Object", null);
            for (String line : List.of("lock(Ljava/lang/Object;)V", "unlock(Ljava/lang/Object;)V",
                    "cast(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;",
                    "cmpl(DD)I", "cmpg(DD)I", "cmpl(FF)I", "cmpg(FF)I")) {
                int sep = line.indexOf('(');
                cw.visitMethod(ACC_PUBLIC|ACC_STATIC|ACC_NATIVE,line.substring(0,sep),line.substring(sep),null,null).visitEnd();
            }
            cw.visitEnd();
            put(jar,"bridge/Runtime",cw.toByteArray());
        }
    }
    public static void main(String[] args) throws IOException {
        generate(Path.of(args[0]), Path.of(args[1]));
    }
}
