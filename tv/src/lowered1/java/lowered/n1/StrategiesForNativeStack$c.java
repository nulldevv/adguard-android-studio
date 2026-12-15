package lowered.n1;

/** StrategiesForNativeStack.kt (n1.i$c) */
public final class StrategiesForNativeStack$c {
    /** Ln1/i$c; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.n1.StrategiesForNativeStack$c.$allocate();
        ((api.n1.StrategiesForNativeStack$c) o0).$init();
        api.n1.StrategiesForNativeStack$c.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = "The UDP request to 443 port is likely the GQUIC that is not supported yet";
        i2 = 0;
        o2 = null;
        ((api.n1.StrategiesForNativeStack) self).$init(o0, o1, o2);
        return;
    }
}
