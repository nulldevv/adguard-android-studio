package lowered.R6;

/** ConstUtil.kt (R6.j) */
public final class ConstUtil$j {
    /** LR6/j; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.R6.ConstUtil$j.$allocate();
        ((api.R6.ConstUtil$j) o0).$init();
        api.R6.ConstUtil$j.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LI7/G;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = api.R6.ConstUtil$k.a(arg1);
        return iA0;
    }
}
