package lowered.q7;

/** FileTreeWalk.kt (q7.g$b$a) */
public final class FileTreeWalk$b$a {
    public boolean rootVisited;
    /** [Ljava/io/File; */
    public Object[] fileList;
    public int fileIndex;
    public boolean failed;
    /** Lq7/g$b; */
    public Object f;

    /** <init>(Lq7/g$b;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootDir";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.q7.FileTreeWalk$b$a) self).f = arg1;
        ((api.q7.FileTreeWalk$a) self).$init(arg2);
        return;
    }

    /** b()Ljava/io/File; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FileTreeWalk$b$a) self).failed;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).fileList;
                    if (o0 != null) { block = 9; continue; }
                case 2:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).f;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.e(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.q7.FileTreeWalk$c) self).a();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.q7.FileTreeWalk$c) self).a();
                    o0 = ((api.java.io.File) o0).listFiles();
                    ((api.q7.FileTreeWalk$b$a) self).fileList = o0;
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).f;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.f(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o3 = ((api.q7.FileTreeWalk$c) self).a();
                    o10 = api.q7.Exceptions$a.$allocate();
                    o5 = ((api.q7.FileTreeWalk$c) self).a();
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = "Cannot list files in a directory";
                    o4 = o10;
                    ((api.q7.Exceptions$a) o4).$init(o5, o6, o7, i8, o9);
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(o3, o10);
                case 8:
                    ((api.q7.FileTreeWalk$b$a) self).failed = i2;
                case 9:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).fileList;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i3 = ((api.q7.FileTreeWalk$b$a) self).fileIndex;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i3 >= i0) { block = 12; continue; }
                case 11:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).fileList;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.q7.FileTreeWalk$b$a) self).fileIndex;
                    i2 = i1 + 1;
                    ((api.q7.FileTreeWalk$b$a) self).fileIndex = i2;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 12:
                    i0 = ((api.q7.FileTreeWalk$b$a) self).rootVisited;
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    ((api.q7.FileTreeWalk$b$a) self).rootVisited = i2;
                    o0 = ((api.q7.FileTreeWalk$c) self).a();
                    return o0;
                case 14:
                    o0 = ((api.q7.FileTreeWalk$b$a) self).f;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.g(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o2 = ((api.q7.FileTreeWalk$c) self).a();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                case 16:
                    return o1;
            }
        }
    }
}
