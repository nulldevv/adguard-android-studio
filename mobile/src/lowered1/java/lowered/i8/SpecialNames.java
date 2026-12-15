package lowered.i8;

/** SpecialNames.kt (i8.h) */
public final class SpecialNames {
    /** Li8/h; */
    public static Object a;
    /** Li8/f; */
    public static Object b;
    /** Li8/f; */
    public static Object c;
    /** Li8/f; */
    public static Object d;
    /** Li8/f; */
    public static Object e;
    /** Li8/f; */
    public static Object f;
    /** Li8/f; */
    public static Object g;
    /** Li8/f; */
    public static Object h;
    /** Li8/f; */
    public static Object i;
    /** Li8/f; */
    public static Object j;
    /** Li8/f; */
    public static Object k;
    /** Li8/f; */
    public static Object l;
    /** Li8/f; */
    public static Object m;
    /** Li8/f; */
    public static Object n;
    /** Li8/f; */
    public static Object o;
    /** Li8/f; */
    public static Object p;
    /** Li8/f; */
    public static Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.i8.SpecialNames.$allocate();
        ((api.i8.SpecialNames) o0).$init();
        api.i8.SpecialNames.a = o0;
        o0 = "<no name provided>";
        o0 = api.i8.Name.m(o0);
        o1 = "special(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.b = o0;
        o0 = "<root package>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.c = o0;
        o0 = "Companion";
        o0 = api.i8.Name.j(o0);
        o2 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
        api.i8.SpecialNames.d = o0;
        o0 = "no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40";
        o0 = api.i8.Name.j(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
        api.i8.SpecialNames.e = o0;
        o0 = "<anonymous>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.f = o0;
        o0 = "<unary>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.g = o0;
        o0 = "<this>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.h = o0;
        o0 = "<init>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.i = o0;
        o0 = "<iterator>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.j = o0;
        o0 = "<destruct>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.k = o0;
        o0 = "<local>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.l = o0;
        o0 = "<unused var>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.m = o0;
        o0 = "<set-?>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.n = o0;
        o0 = "<array>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.o = o0;
        o0 = "<receiver>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.p = o0;
        o0 = "<get-entries>";
        o0 = api.i8.Name.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.SpecialNames.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Li8/f;)Li8/f; */
    public static Object b(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.i8.Name) arg1).k();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.i8.SpecialNames.e;
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Li8/f;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.i8.Name) arg1).d();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.i8.Name) arg1).k();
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
