package lowered.n1;

/** StrategiesForNativeStack.kt (n1.i$k) */
public final class StrategiesForNativeStack$k {

    /** <init>(Z)V */
    public static void initialize(Object self, int throughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = throughOutboundProxy ^ 1;
                    o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.bypass(i0);
                    o1 = "bypass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    if (throughOutboundProxy == 0) { block = 2; continue; }
                case 1:
                    oA1 = "allowed";
                    block = 3; continue;
                case 2:
                    oA1 = "not allowed";
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Nothing of the protection configuration is applied, traffic ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = " to be routed through the outbound proxy";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    ((api.n1.StrategiesForNativeStack) self).$init(o0, oA1, o1);
                    return;
            }
        }
    }
}
