package lowered.I7;

/** AbstractTypeChecker.kt (I7.g0$c$c) */
public final class AbstractTypeChecker$c$c {
    /** LI7/g0$c$c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.AbstractTypeChecker$c$c.$allocate();
        ((api.I7.AbstractTypeChecker$c$c) o0).$init();
        api.I7.AbstractTypeChecker$c$c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.I7.AbstractTypeChecker$c) self).$init(o0);
        return;
    }

    /** a(LI7/g0;LM7/i;)LM7/j; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I7.AbstractTypeChecker$c$c) self).b(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$j.class);
        return arg1;
    }

    /** b(LI7/g0;LM7/i;)Ljava/lang/Void; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Should not be called";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }
}
