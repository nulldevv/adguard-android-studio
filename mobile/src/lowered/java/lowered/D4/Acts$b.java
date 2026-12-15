package lowered.D4;

/** Acts.kt (D4.b) */
public final class Acts$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.D4.Acts$b) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object acts) throws Throwable {
        Object o0 = null;
        o0 = "acts";
        api.kotlin.jvm.internal.Intrinsics.g(acts, o0);
        ((api.java.util.ArrayList) self).$init(acts);
        return;
    }

    /** <init>(Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    ((api.D4.Acts$b) self).$init(arg1);
                    return;
            }
        }
    }

    /** a(LD4/a;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.ArrayList) self).$parent$size();
        return i0;
    }

    /** c(LD4/a;)I */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Acts$a ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Acts$a.class);
                    iA1 = ((api.D4.Acts$b) self).a(arg1);
                    return iA1;
            }
        }
    }

    /** d(LD4/a;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** e(LD4/a;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Acts$a ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Acts$a.class);
                    iA1 = ((api.D4.Acts$b) self).c(arg1);
                    return iA1;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Acts$a ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Acts$a.class);
                    iA1 = ((api.D4.Acts$b) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Acts$a ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Acts$a.class);
                    iA1 = ((api.D4.Acts$b) self).e(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D4.Acts$b) self).b();
        return i0;
    }
}
