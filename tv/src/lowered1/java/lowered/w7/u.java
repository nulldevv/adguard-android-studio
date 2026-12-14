package lowered.w7;

/** w7.u */
public final class u {

    /** <init>(S)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Short.valueOf(arg1);
        ((api.w7.o) self).$init(oA1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.w7.u) self).c(arg1);
        return arg1;
    }

    /** c(LR6/H;)LI7/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.R6.H) arg1).n();
        arg1 = ((api.O6.h) arg1).T();
        o0 = "getShortType(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.w7.g) self).b();
        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
        i1 = ((api.java.lang.Number) o1).intValue();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ".toShort()";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
