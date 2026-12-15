package lowered.y6;

/** FileTreeWalk.kt (y6.g$b$b) */
public final class FileTreeWalk$b$b {
    public boolean visited;
    /** Ly6/g$b; */
    public Object c;

    /** <init>(Ly6/g$b;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootFile";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.y6.FileTreeWalk$b$b) self).c = arg1;
        ((api.y6.FileTreeWalk$c) self).$init(arg2);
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
                    i0 = ((api.y6.FileTreeWalk$b$b) self).visited;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i0 = 1;
                    ((api.y6.FileTreeWalk$b$b) self).visited = i0;
                    o0 = ((api.y6.FileTreeWalk$c) self).a();
                    return o0;
            }
        }
    }
}
