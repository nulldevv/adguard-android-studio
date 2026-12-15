package lowered.A8;

/** AbstractTypeChecker.kt (A8.g0$c$c) */
public final class AbstractTypeChecker$c$c {
    /** LA8/g0$c$c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.A8.AbstractTypeChecker$c$c.$allocate();
        ((api.A8.AbstractTypeChecker$c$c) o0).$init();
        api.A8.AbstractTypeChecker$c$c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.A8.AbstractTypeChecker$c) self).$init(o0);
        return;
    }

    /** a(LA8/g0;LE8/i;)LE8/j; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.A8.AbstractTypeChecker$c$c) self).b(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$j.class);
        return arg1;
    }

    /** b(LA8/g0;LE8/i;)Ljava/lang/Void; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Should not be called";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }
}
