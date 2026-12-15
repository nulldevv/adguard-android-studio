package lowered.y6;

/** FileTreeWalk.kt (y6.g) */
public final class FileTreeWalk$g {
    /** Ljava/io/File; */
    public Object start;
    /** Ly6/h; */
    public Object direction;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onEnter;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onLeave;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onFail;
    public int maxDepth;

    /** <init>(Ljava/io/File;Ly6/h;)V */
    public static void initialize(Object self, Object start, Object direction) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "start";
        api.kotlin.jvm.internal.Intrinsics.f(start, o0);
        o0 = "direction";
        api.kotlin.jvm.internal.Intrinsics.f(direction, o0);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = start;
        o3 = direction;
        ((api.y6.FileTreeWalk$g) o1).$init(o2, o3, o4, o5, o6, i7, i8, o9);
        return;
    }

    /** <init>(Ljava/io/File;Ly6/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V */
    public static void initialize$2(Object self, Object start, Object direction, Object onEnter, Object onLeave, Object onFail, int maxDepth) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.y6.FileTreeWalk$g) self).start = start;
        ((api.y6.FileTreeWalk$g) self).direction = direction;
        ((api.y6.FileTreeWalk$g) self).onEnter = onEnter;
        ((api.y6.FileTreeWalk$g) self).onLeave = onLeave;
        ((api.y6.FileTreeWalk$g) self).onFail = onFail;
        ((api.y6.FileTreeWalk$g) self).maxDepth = maxDepth;
        return;
    }

    /** <init>(Ljava/io/File;Ly6/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0, iA2 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 2;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.y6.FileTreeWalk$h.TOP_DOWN;
                case 2:
                    o2 = arg2;
                    iA2 = arg7 & 32;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg6 = 0x7fffffff;
                case 4:
                    i6 = arg6;
                    o0 = self;
                    o1 = arg1;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.y6.FileTreeWalk$g) o0).$init(o1, o2, o3, o4, o5, i6);
                    return;
            }
        }
    }

    /** b(Ly6/g;)Ly6/h; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y6.FileTreeWalk$g) arg1).direction;
        return arg1;
    }

    /** c(Ly6/g;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y6.FileTreeWalk$g) arg1).maxDepth;
        return iA0;
    }

    /** d(Ly6/g;)Lkotlin/jvm/functions/Function1; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.y6.FileTreeWalk$g) arg1).onEnter;
        return arg1;
    }

    /** e(Ly6/g;)Lkotlin/jvm/functions/Function2; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.y6.FileTreeWalk$g) arg1).onFail;
        return arg1;
    }

    /** f(Ly6/g;)Lkotlin/jvm/functions/Function1; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.y6.FileTreeWalk$g) arg1).onLeave;
        return arg1;
    }

    /** g(Ly6/g;)Ljava/io/File; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.y6.FileTreeWalk$g) arg1).start;
        return arg1;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y6.FileTreeWalk$b.$allocate();
        ((api.y6.FileTreeWalk$b) o0).$init(self);
        return o0;
    }
}
