package lowered.q7;

/** SpecialNames.kt (q7.h) */
public final class SpecialNames {
    /** Lq7/h; */
    public static Object a;
    /** Lq7/f; */
    public static Object b;
    /** Lq7/f; */
    public static Object c;
    /** Lq7/f; */
    public static Object d;
    /** Lq7/f; */
    public static Object e;
    /** Lq7/f; */
    public static Object f;
    /** Lq7/f; */
    public static Object g;
    /** Lq7/f; */
    public static Object h;
    /** Lq7/f; */
    public static Object i;
    /** Lq7/f; */
    public static Object j;
    /** Lq7/f; */
    public static Object k;
    /** Lq7/f; */
    public static Object l;
    /** Lq7/f; */
    public static Object m;
    /** Lq7/f; */
    public static Object n;
    /** Lq7/f; */
    public static Object o;
    /** Lq7/f; */
    public static Object p;
    /** Lq7/f; */
    public static Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.q7.SpecialNames.$allocate();
        ((api.q7.SpecialNames) o0).$init();
        api.q7.SpecialNames.a = o0;
        o0 = "<no name provided>";
        o0 = api.q7.Name.m(o0);
        o1 = "special(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.b = o0;
        o0 = "<root package>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.c = o0;
        o0 = "Companion";
        o0 = api.q7.Name.j(o0);
        o2 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
        api.q7.SpecialNames.d = o0;
        o0 = "no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40";
        o0 = api.q7.Name.j(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
        api.q7.SpecialNames.e = o0;
        o0 = "<anonymous>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.f = o0;
        o0 = "<unary>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.g = o0;
        o0 = "<this>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.h = o0;
        o0 = "<init>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.i = o0;
        o0 = "<iterator>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.j = o0;
        o0 = "<destruct>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.k = o0;
        o0 = "<local>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.l = o0;
        o0 = "<unused var>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.m = o0;
        o0 = "<set-?>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.n = o0;
        o0 = "<array>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.o = o0;
        o0 = "<receiver>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.p = o0;
        o0 = "<get-entries>";
        o0 = api.q7.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.q7.SpecialNames.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Lq7/f;)Lq7/f; */
    public static Object b(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.q7.Name) arg1).k();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.q7.SpecialNames.e;
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Lq7/f;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.q7.Name) arg1).e();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.q7.Name) arg1).k();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
