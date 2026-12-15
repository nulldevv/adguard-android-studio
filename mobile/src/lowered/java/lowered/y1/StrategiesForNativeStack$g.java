package lowered.y1;

/** StrategiesForNativeStack.kt (y1.i$g) */
public final class StrategiesForNativeStack$g {
    /** Ly1/i$g; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.y1.StrategiesForNativeStack$g.$allocate();
        ((api.y1.StrategiesForNativeStack$g) o0).$init();
        api.y1.StrategiesForNativeStack$g.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.BYPASS;
        o1 = "BYPASS";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = "Connection to AdGuard DNS should be bypassed if no redirect rule found";
        i2 = 0;
        o2 = null;
        ((api.y1.StrategiesForNativeStack) self).$init(o0, o1, o2);
        return;
    }
}
