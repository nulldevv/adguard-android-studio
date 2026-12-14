package lowered.o8;

/** o8.c */
public final class c {

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.o8.g) self).$init(oA1);
        return;
    }

    /** a(LJ7/H;)LA8/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.o8.c) self).c(arg1);
        return arg1;
    }

    /** c(LJ7/H;)LA8/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.J7.H) arg1).o();
        arg1 = ((api.G7.h) arg1).n();
        o0 = "getBooleanType(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }
}
