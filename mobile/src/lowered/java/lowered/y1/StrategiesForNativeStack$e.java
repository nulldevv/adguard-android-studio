package lowered.y1;

/** StrategiesForNativeStack.kt (y1.i$e) */
public final class StrategiesForNativeStack$e {

    /** <init>(Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object packageName, int throughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    i0 = throughOutboundProxy ^ 1;
                    o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.bypass(i0);
                    o1 = "bypass(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    if (throughOutboundProxy == 0) { block = 2; continue; }
                case 1:
                    oA2 = "allowed";
                    block = 3; continue;
                case 2:
                    oA2 = "not allowed";
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Bypassing QUIC connection for app ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = " from exclusions list, traffic ";
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    packageName = " to be routed through the outbound proxy";
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o1).$toString();
                    throughOutboundProxy = 0;
                    oA2 = null;
                    ((api.y1.StrategiesForNativeStack) self).$init(o0, packageName, oA2);
                    return;
            }
        }
    }
}
