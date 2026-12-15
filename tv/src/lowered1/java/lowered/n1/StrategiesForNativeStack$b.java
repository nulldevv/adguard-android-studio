package lowered.n1;

/** StrategiesForNativeStack.kt (n1.i$b) */
public final class StrategiesForNativeStack$b {
    /** Ln1/i$b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.n1.StrategiesForNativeStack$b.$allocate();
        ((api.n1.StrategiesForNativeStack$b) o0).$init();
        api.n1.StrategiesForNativeStack$b.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = "The GQUIC protocol is not supported";
        i2 = 0;
        o2 = null;
        ((api.n1.StrategiesForNativeStack) self).$init(o0, o1, o2);
        return;
    }
}
