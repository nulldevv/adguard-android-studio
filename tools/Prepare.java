import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import java.nio.file.*;
import java.io.*;
import java.util.*;
import java.util.jar.*;
import java.util.stream.Collectors;

/** Offline conversion tool. The Gradle build does not open an APK or run this tool. */
public final class Prepare {
    static String internal(String name) { return name.substring(1, name.length()-1); }
    static String dotted(String type) { return internal(type).replace('/', '.'); }
    static String top(String type) { return dotted(type).split("[$]",2)[0]; }
    static byte[] header(ClassDef cls) {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        String[] interfaces = cls.getInterfaces().stream().map(Prepare::internal).toArray(String[]::new);
        cw.visit(52, cls.getAccessFlags() & 0x6611, internal(cls.getType()), "Ljava/lang/Enum;".equals(cls.getSuperclass()) ? "Ljava/lang/Enum<"+cls.getType()+">;" : null,
            cls.getSuperclass() == null ? null : internal(cls.getSuperclass()), interfaces);
        for (var f: cls.getFields()) cw.visitField(f.getAccessFlags() & 0x40df, f.getName(), f.getType(), null, null).visitEnd();
        for (var m: cls.getMethods()) {
            if (m.getName().equals("<clinit>")) continue;
            String desc = m.getParameterTypes().stream().collect(Collectors.joining("", "(", ")")) + m.getReturnType();
            int access = m.getAccessFlags() & 0x1dff;
            var mv = cw.visitMethod(access, m.getName(), desc, null, null);
            if ((access & 0x500)==0) {
                mv.visitCode();
                mv.visitInsn(1);
                mv.visitInsn(191);
                mv.visitMaxs(0, 0);
            }
            mv.visitEnd();
        }
        cw.visitEnd();
        return cw.toByteArray();
    }
    public static void main(String[] args) throws Exception {
        var apk = new File(args[0]);
        var module = Path.of(args[1]);
        var library = module.resolve("prebuilt");
        var names = new TreeSet<String>();
        for (Path root : List.of(module.resolve("src/main/java"),module.resolve("../shared/src/main/java"))) {
            if (!Files.exists(root)) continue;
            try (var files=Files.walk(root)) {
                files.filter(x->x.toString().endsWith(".java")).forEach(f->
                    names.add(root.relativize(f).toString().replace(File.separatorChar,'.').replaceFirst("[.]java$","")));
            }
        }
        var container = DexFileFactory.loadDexContainer(apk, Opcodes.forApi(28));
        var classes = new TreeMap<String, ClassDef>();
        var moved = new TreeSet<String>();
        var index = new ArrayList<String>();
        index.add("\ufeffClass\tSourceFile\tDEX");
        boolean full = args.length==2;
        Files.createDirectories(library.resolve("dex"));
        for (String file:container.getDexEntryNames()) {
            if (!file.matches("classes[0-9]*[.]dex")) continue;
            var dex = container.getEntry(file).getDexFile();
            var pool = new DexPool(dex.getOpcodes());
            int retained = 0;
            for (var cls : dex.getClasses()) {
                if (names.contains(top(cls.getType()))) {
                    moved.add(dotted(cls.getType()));
                    continue;
                }
                classes.put(cls.getType(), cls);
                index.add(dotted(cls.getType()) + "\t" + Objects.toString(cls.getSourceFile(), "") + "\t" + file);
                if (full) pool.internClass(cls);
                retained++;
            }
            if (full) {
                var out = new FileDataStore(library.resolve("dex").resolve(file).toFile());
                try { pool.writeTo(out); } finally {out.close();}
            }
            System.out.printf("%s: %d remaining classes%n",file,retained);
        }
        var required = new TreeSet<String>();
        var pending = new ArrayDeque<String>();
        for (var line: Files.readAllLines(module.resolve("headers.txt"))) {
            if (line.isBlank() || line.startsWith("#")) continue;
            pending.add("L"+line.trim().replace('.','/')+";");
        }
        while (!pending.isEmpty()) {
            var name=pending.remove();
            var cls=classes.get(name);
            if (cls==null || !required.add(name)) continue;
            if (cls.getSuperclass()!=null) pending.add(cls.getSuperclass());
            pending.addAll(cls.getInterfaces());
            if (name.contains("$")) pending.add(name.substring(0,name.indexOf(36))+";");
        }
        try (var jar = new JarOutputStream(Files.newOutputStream(library.resolve("headers.jar")))) {
            for (String type : required) {
                var entry=new JarEntry(internal(type)+".class");
                entry.setTime(0);
                jar.putNextEntry(entry);
                jar.write(header(classes.get(type)));
                jar.closeEntry();
            }
        }
        Files.write(library.resolve("migrated.txt"),moved);
        Files.write(library.resolve("runtime.tsv"),index);
        System.out.printf("Java: %d types, compile-only: %d types%n",moved.size(),required.size());
    }
}

