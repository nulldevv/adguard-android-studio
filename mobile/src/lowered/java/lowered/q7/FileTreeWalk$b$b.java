package lowered.q7;

/** FileTreeWalk.kt (q7.g$b$b) */
public final class FileTreeWalk$b$b {
    public boolean visited;
    /** Lq7/g$b; */
    public Object c;

    /** <init>(Lq7/g$b;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootFile";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.q7.FileTreeWalk$b$b) self).c = arg1;
        ((api.q7.FileTreeWalk$c) self).$init(arg2);
        return;
    }

    /** b()Ljava/io/File; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FileTreeWalk$b$b) self).visited;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i0 = 1;
                    ((api.q7.FileTreeWalk$b$b) self).visited = i0;
                    o0 = ((api.q7.FileTreeWalk$c) self).a();
                    return o0;
            }
        }
    }
}
