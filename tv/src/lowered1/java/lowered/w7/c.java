package lowered.w7;

/** w7.c */
public final class c {

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.w7.g) self).$init(oA1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.w7.c) self).c(arg1);
        return arg1;
    }

    /** c(LR6/H;)LI7/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.R6.H) arg1).n();
        arg1 = ((api.O6.h) arg1).n();
        o0 = "getBooleanType(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }
}
