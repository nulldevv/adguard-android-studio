package lowered.P6;

/** P6.f$c */
public final class f$c {
    /** LP6/f$c; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P6.f$c.$allocate();
        ((api.P6.f$c) o0).$init();
        api.P6.f$c.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.O6.k.v;
        i1 = 1;
        i2 = 0;
        o2 = null;
        o3 = "KSuspendFunction";
        ((api.P6.f) self).$init(o0, o3, i1, o2);
        return;
    }
}
