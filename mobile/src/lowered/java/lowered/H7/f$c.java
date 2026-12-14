package lowered.H7;

/** H7.f$c */
public final class f$c {
    /** LH7/f$c; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H7.f$c.$allocate();
        ((api.H7.f$c) o0).$init();
        api.H7.f$c.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.G7.k.v;
        i1 = 1;
        i2 = 0;
        o2 = null;
        o3 = "KSuspendFunction";
        ((api.H7.f) self).$init(o0, o3, i1, o2);
        return;
    }
}
