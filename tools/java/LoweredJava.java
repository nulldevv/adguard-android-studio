import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import javax.tools.*;
import static java.nio.charset.StandardCharsets.UTF_8;

/** Compile ordinary Java files in batches, preserving case in a JAR on Windows. */
public class LoweredJava {
    private static class Output extends ForwardingJavaFileManager<StandardJavaFileManager> {
        final JarOutputStream jar;
        Output(StandardJavaFileManager manager, JarOutputStream jar) {
            super(manager);
            this.jar = jar;
        }
        public JavaFileObject getJavaFileForOutput(Location location, String name,
                                                   JavaFileObject.Kind kind, FileObject sibling) {
            String key = name.replace('.', '/');
            return new SimpleJavaFileObject(URI.create("out:///" + key + ".class"), kind) {
                @Override public OutputStream openOutputStream() {
                    return new ByteArrayOutputStream() {
                        @Override public void close() throws IOException {
                            Views.put(jar, key, toByteArray());
                        }
                    };
                }
            };
        }
    }
    static void compile(Path module, Path views, Path target) throws Exception {
        var compiler = ToolProvider.getSystemJavaCompiler();
        var options = List.of("-g:vars", "-Xlint:none", "-XDcompilePolicy=byfile",
                "-source","8", "-target","8", "-proc:none", "-encoding","UTF-8","-Xmaxerrs","1000",
                "-classpath",views.toString());
        Files.createDirectories(target.getParent());
        var paths = new ArrayList<Path>();
        try (var rows = Files.newBufferedReader(module.resolve("sources.tsv"))) {
            String row;
            while ((row = rows.readLine()) != null) {
                String source = row.split("\\t",-1)[2];
                if (source.startsWith("src/lowered") && source.endsWith(".java"))
                    paths.add(module.resolve(source));
            }
        }
        boolean failed = false;
        try (var manager = compiler.getStandardFileManager(null,Locale.ROOT,UTF_8);
             var jar = new JarOutputStream(new BufferedOutputStream(Files.newOutputStream(target)))) {
            var output = new Output(manager,jar);
            var files = new ArrayList<JavaFileObject>();
            manager.getJavaFileObjectsFromPaths(paths).forEach(files::add);
            int size = 1400;
            for (int start=0; start < files.size(); start+=size) {
                int end = Math.min(start+size, files.size());
                var batch = files.subList(start,end);
                if (!compiler.getTask(null,output,null,options,null,batch).call()) failed=true;
                System.out.println("javac " + end + "/" + files.size());
            }
        }
        if (failed) throw new IOException("Java compilation failed");
    }
    public static void main(String[] args) throws Exception {
        var module = Path.of(args[0]);
        compile(module,Path.of(args[1]),Path.of(args[2]));
    }
}
