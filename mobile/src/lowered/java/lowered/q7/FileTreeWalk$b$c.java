package lowered.q7;

/** FileTreeWalk.kt (q7.g$b$c) */
public final class FileTreeWalk$b$c {
    public boolean rootVisited;
    /** [Ljava/io/File; */
    public Object[] fileList;
    public int fileIndex;
    /** Lq7/g$b; */
    public Object e;

    /** <init>(Lq7/g$b;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootDir";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.q7.FileTreeWalk$b$c) self).e = arg1;
        ((api.q7.FileTreeWalk$a) self).$init(arg2);
        return;
    }

    /** b()Ljava/io/File; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FileTreeWalk$b$c) self).rootVisited;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).e;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.e(o0);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.q7.FileTreeWalk$c) self).a();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = 1;
                    ((api.q7.FileTreeWalk$b$c) self).rootVisited = i0;
                    o0 = ((api.q7.FileTreeWalk$c) self).a();
                    return o0;
                case 5:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).fileList;
                    if (o0 == null) { block = 11; continue; }
                case 6:
                    i2 = ((api.q7.FileTreeWalk$b$c) self).fileIndex;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).e;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.g(o0);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.q7.FileTreeWalk$c) self).a();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                case 10:
                    return o1;
                case 11:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).fileList;
                    if (o0 != null) { block = 20; continue; }
                case 12:
                    o0 = ((api.q7.FileTreeWalk$c) self).a();
                    o0 = ((api.java.io.File) o0).listFiles();
                    ((api.q7.FileTreeWalk$b$c) self).fileList = o0;
                    if (o0 != null) { block = 15; continue; }
                case 13:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).e;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.f(o0);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o2 = ((api.q7.FileTreeWalk$c) self).a();
                    o9 = api.q7.Exceptions$a.$allocate();
                    o4 = ((api.q7.FileTreeWalk$c) self).a();
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = "Cannot list files in a directory";
                    o3 = o9;
                    ((api.q7.Exceptions$a) o3).$init(o4, o5, o6, i7, o8);
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(o2, o9);
                case 15:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).fileList;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).e;
                    o0 = ((api.q7.FileTreeWalk$b) o0).k;
                    o0 = api.q7.FileTreeWalk$g.g(o0);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o2 = ((api.q7.FileTreeWalk$c) self).a();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                case 19:
                    return o1;
                case 20:
                    o0 = ((api.q7.FileTreeWalk$b$c) self).fileList;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.q7.FileTreeWalk$b$c) self).fileIndex;
                    i2 = i1 + 1;
                    ((api.q7.FileTreeWalk$b$c) self).fileIndex = i2;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
            }
        }
    }
}
