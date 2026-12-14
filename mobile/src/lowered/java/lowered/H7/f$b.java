package lowered.H7;

/** H7.f$b */
public final class f$b {
    /** LH7/f$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H7.f$b.$allocate();
        ((api.H7.f$b) o0).$init();
        api.H7.f$b.e = o0;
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
        o3 = "KFunction";
        ((api.H7.f) self).$init(o0, o3, i1, o2);
        return;
    }
}
