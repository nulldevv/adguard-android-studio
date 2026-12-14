package lowered.y1;

/** y1.i$b */
public final class i$b {
    /** Ly1/i$b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.y1.i$b.$allocate();
        ((api.y1.i$b) o0).$init();
        api.y1.i$b.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = "The GQUIC protocol is not supported";
        i2 = 0;
        o2 = null;
        ((api.y1.i) self).$init(o0, o1, o2);
        return;
    }
}
