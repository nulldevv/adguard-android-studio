package lowered.J7;

/** ConstUtil.kt (J7.j) */
public final class ConstUtil$j {
    /** LJ7/j; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.J7.ConstUtil$j.$allocate();
        ((api.J7.ConstUtil$j) o0).$init();
        api.J7.ConstUtil$j.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LA8/G;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = api.J7.ConstUtil$k.a(arg1);
        return iA0;
    }
}
