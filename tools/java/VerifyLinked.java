import java.io.IOException;
import java.util.Collections;
import java.util.jar.JarFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicVerifier;

/** Check control-flow joins, stack size and primitive operand types before D8. */
public final class VerifyLinked {
    public static void main(String[] args) throws IOException {
        int count = 0;
        try (var jar = new JarFile(args[0])) {
            for (var entry : Collections.list(jar.entries())) {
                if (!entry.getName().endsWith(".class")) continue;
                var type = new ClassNode();
                try (var input = jar.getInputStream(entry)) {
                    new ClassReader(input).accept(type, ClassReader.SKIP_DEBUG);
                }
                for (var method : type.methods) {
                    if ((method.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_NATIVE)) != 0) continue;
                    try {
                        new Analyzer<>(new BasicVerifier()).analyze(type.name, method);
                    } catch (AnalyzerException ex) {
                        throw new IOException(type.name+"."+method.name+method.desc, ex);
                    }
                    count++;
                }
            }
        }
        if (count == 0) throw new IOException("No linked methods");
        System.out.println("Verified stack and control flow for " + count + " Java methods");
    }
}
