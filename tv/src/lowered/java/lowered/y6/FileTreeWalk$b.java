package lowered.y6;

/** FileTreeWalk.kt (y6.g$b) */
public final class FileTreeWalk$b {
    /** Ljava/util/ArrayDeque; */
    public Object state;
    /** Ly6/g; */
    public Object k;

    /** <init>(Ly6/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.y6.FileTreeWalk$b) self).k = arg1;
                    ((api.n6.AbstractIterator$b) self).$init();
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    ((api.y6.FileTreeWalk$b) self).state = o0;
                    o1 = api.y6.FileTreeWalk$g.g(arg1);
                    i1 = ((api.java.io.File) o1).isDirectory();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y6.FileTreeWalk$g.g(arg1);
                    arg1 = ((api.y6.FileTreeWalk$b) self).e(arg1);
                    ((api.java.util.ArrayDeque) o0).push(arg1);
                    block = 5; continue;
                case 2:
                    o1 = api.y6.FileTreeWalk$g.g(arg1);
                    i1 = ((api.java.io.File) o1).isFile();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.y6.FileTreeWalk$b$b.$allocate();
                    arg1 = api.y6.FileTreeWalk$g.g(arg1);
                    ((api.y6.FileTreeWalk$b$b) o1).$init(self, arg1);
                    ((api.java.util.ArrayDeque) o0).push(o1);
                    block = 5; continue;
                case 4:
                    ((api.n6.AbstractIterator$b) self).b();
                case 5:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.FileTreeWalk$b) self).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.n6.AbstractIterator$b) self).c(o0);
                    block = 3; continue;
                case 2:
                    ((api.n6.AbstractIterator$b) self).b();
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/io/File;)Ly6/g$a; */
    public static Object e(Object self, Object root) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.FileTreeWalk$b) self).k;
                    o0 = api.y6.FileTreeWalk$g.b(o0);
                    o1 = api.y6.FileTreeWalk$b$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = api.y6.FileTreeWalk$b$a.$allocate();
                    ((api.y6.FileTreeWalk$b$a) o0).$init(self, root);
                    block = 5; continue;
                case 3:
                    root = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) root).$init();
                    throw (Throwable) root;
                case 4:
                    o0 = api.y6.FileTreeWalk$b$c.$allocate();
                    ((api.y6.FileTreeWalk$b$c) o0).$init(self, root);
                case 5:
                    return o0;
            }
        }
    }

    /** g()Ljava/io/File; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.FileTreeWalk$b) self).state;
                    o0 = ((api.java.util.ArrayDeque) o0).peek();
                    o0 = bridge.Runtime.cast(o0, api.y6.FileTreeWalk$c.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.y6.FileTreeWalk$c) o0).b();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.y6.FileTreeWalk$b) self).state;
                    ((api.java.util.ArrayDeque) o0).pop();
                    block = 0; continue;
                case 4:
                    o0 = ((api.y6.FileTreeWalk$c) o0).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, o0);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = ((api.java.io.File) o1).isDirectory();
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.y6.FileTreeWalk$b) self).state;
                    i0 = ((api.java.util.ArrayDeque) o0).size();
                    o2 = ((api.y6.FileTreeWalk$b) self).k;
                    i2 = api.y6.FileTreeWalk$g.c(o2);
                    if (i0 < i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.y6.FileTreeWalk$b) self).state;
                    o1 = ((api.y6.FileTreeWalk$b) self).e(o1);
                    ((api.java.util.ArrayDeque) o0).push(o1);
                    block = 0; continue;
                case 9:
                    return o1;
            }
        }
    }
}
