package lowered.y1;

/** StrategiesForNativeStack.kt (y1.i$c) */
public final class StrategiesForNativeStack$c {
    /** Ly1/i$c; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.y1.StrategiesForNativeStack$c.$allocate();
        ((api.y1.StrategiesForNativeStack$c) o0).$init();
        api.y1.StrategiesForNativeStack$c.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = "The UDP request to 443 port is likely the GQUIC that is not supported yet";
        i2 = 0;
        o2 = null;
        ((api.y1.StrategiesForNativeStack) self).$init(o0, o1, o2);
        return;
    }
}
