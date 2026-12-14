package lowered.Q0;

/** Q0.g$b */
public final class g$b {
    /** LQ0/g$b; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.Q0.g$b.$allocate();
        ((api.Q0.g$b) o0).$init();
        api.Q0.g$b.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.adguard.corelibs.proxy.FilterAction.REJECT;
        o1 = "Destination address is null but the routing mode is not \'Manual proxy\'";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.Q0.g) self).$init(o0, i3, o1, o2);
        return;
    }
}
