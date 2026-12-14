package lowered.I7;

/** I7.b */
public final class b {
    /** LI7/b$a; */
    public static Object h;
    /** LG7/h; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I7.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I7.b$a) o0).$init(o1);
        api.I7.b.h = o0;
        o0 = api.I7.b.$allocate();
        ((api.I7.b) o0).$init();
        api.I7.b.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.z8.f.$allocate();
        o1 = "FallbackBuiltIns";
        ((api.z8.f) o0).$init(o1);
        ((api.G7.h) self).$init(o0);
        i0 = 1;
        ((api.G7.h) self).f(i0);
        return;
    }

    /** F0()LG7/h; */
    public static Object F0() throws Throwable {
        Object o0 = null;
        o0 = api.I7.b.i;
        return o0;
    }

    /** G0()LL7/c$a; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.L7.c$a.a;
        return o0;
    }

    /** M()LL7/c; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.b) self).G0();
        return o0;
    }
}
