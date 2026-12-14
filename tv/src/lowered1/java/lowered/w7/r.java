package lowered.w7;

/** w7.r */
public final class r {

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.w7.o) self).$init(oA1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.w7.r) self).c(arg1);
        return arg1;
    }

    /** c(LR6/H;)LI7/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.R6.H) arg1).n();
        arg1 = ((api.O6.h) arg1).F();
        o0 = "getLongType(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.w7.g) self).b();
        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
        l1 = ((api.java.lang.Number) o1).longValue();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ".toLong()";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
