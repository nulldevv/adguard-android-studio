import brut.androlib.smali.SmaliBuilder;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.writer.builder.DexBuilder;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import java.nio.file.*;
import java.io.*;
import java.util.*;

public class AssembleSmali {
    public static void main(String[] args) throws Exception {
        Path source = Path.of(args[0]);
        Path target = Path.of(args[1]);
        int api = Integer.parseInt(args[2]);
        var builder = new DexBuilder(new Opcodes(api));
        var assembler = new SmaliBuilder(api);
        List<Path> files;
        try (var paths = Files.walk(source)) {
            files = paths.filter(p -> p.toString().endsWith(".smali")).sorted().toList();
        }
        if (files.isEmpty()) throw new IOException("No Smali in " + source);
        for (var file : files) {
            if (!assembler.buildFile(file.toFile(), builder)) throw new IOException("Assembly failed for " + file);
        }
        Files.createDirectories(target.getParent());
        var store = new FileDataStore(target.toFile());
        builder.writeTo(store);
        System.out.println(target.getFileName() + " from " + files.size() + " Smali files");
    }
}
