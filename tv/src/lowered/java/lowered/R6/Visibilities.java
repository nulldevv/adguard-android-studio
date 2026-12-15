package lowered.R6;

/** Visibilities.kt (R6.n0) */
public final class Visibilities {
    /** LR6/n0; */
    public static Object a;
    /** Ljava/util/Map; */
    public static Object b;
    /** LR6/n0$h; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.R6.Visibilities.$allocate();
        ((api.R6.Visibilities) o0).$init();
        api.R6.Visibilities.a = o0;
        o0 = api.n6.L.c();
        o1 = api.R6.Visibilities$f.c;
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = api.R6.Visibilities$e.c;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = api.R6.Visibilities$b.c;
        i2 = 1;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = api.R6.Visibilities$g.c;
        ((api.java.util.Map) o0).put(o1, o2);
        o1 = api.R6.Visibilities$h.c;
        i2 = 2;
        o2 = api.java.lang.Integer.valueOf(i2);
        ((api.java.util.Map) o0).put(o1, o2);
        o0 = api.n6.L.b(o0);
        api.R6.Visibilities.b = o0;
        api.R6.Visibilities.c = o1;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/o0;LR6/o0;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "first";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "second";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    o0 = api.R6.Visibilities.b;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    arg2 = ((api.java.util.Map) o0).get(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    iA1 = iA1 - iA2;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return arg1;
            }
        }
    }

    /** b(LR6/o0;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "visibility";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.R6.Visibilities$e.c;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    o0 = api.R6.Visibilities$f.c;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }
}
