package lowered.Q0;

/** Q0.g$f */
public final class g$f {
    /** LQ0/g$f; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.Q0.g$f.$allocate();
        ((api.Q0.g$f) o0).$init();
        api.Q0.g$f.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.adguard.corelibs.proxy.FilterAction.REJECT;
        o1 = "Open connections limit is maxed out";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.Q0.g) self).$init(o0, i3, o1, o2);
        return;
    }
}
