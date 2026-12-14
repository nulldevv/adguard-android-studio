package lowered.Q6;

/** Q6.b */
public final class b {
    /** LQ6/b$a; */
    public static Object h;
    /** LO6/h; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Q6.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q6.b$a) o0).$init(o1);
        api.Q6.b.h = o0;
        o0 = api.Q6.b.$allocate();
        ((api.Q6.b) o0).$init();
        api.Q6.b.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.H7.f.$allocate();
        o1 = "FallbackBuiltIns";
        ((api.H7.f) o0).$init(o1);
        ((api.O6.h) self).$init(o0);
        i0 = 1;
        ((api.O6.h) self).f(i0);
        return;
    }

    /** F0()LO6/h; */
    public static Object F0() throws Throwable {
        Object o0 = null;
        o0 = api.Q6.b.i;
        return o0;
    }

    /** G0()LT6/c$a; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.T6.c$a.a;
        return o0;
    }

    /** M()LT6/c; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q6.b) self).G0();
        return o0;
    }
}
