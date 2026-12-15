package lowered.H;

/** FirewallStrategies.kt (H.r) */
public final class FirewallStrategies$r {

    /** <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void initialize(Object self, Object networkType) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Traffic on ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(networkType);
        o1 = " with roaming was blocked by global rule";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        i2 = 10;
        ((api.H.FirewallStrategies$w) self).$init(networkType, i2, o0, o1);
        return;
    }
}
