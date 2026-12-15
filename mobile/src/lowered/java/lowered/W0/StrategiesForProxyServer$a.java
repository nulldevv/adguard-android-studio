package lowered.W0;

/** StrategiesForProxyServer.kt (W0.g$a) */
public final class StrategiesForProxyServer$a {

    /** <init>(Z)V */
    public static void initialize(Object self, int throughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.FilterAction.BYPASS;
                    if (throughOutboundProxy == 0) { block = 2; continue; }
                case 1:
                    o1 = "allowed";
                    block = 3; continue;
                case 2:
                    o1 = "not allowed";
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Ad blocking should not be used for this connection, traffic ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " to be routed through outbound proxy";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.W0.StrategiesForProxyServer) self).$init(o0, throughOutboundProxy, o1, o2);
                    return;
            }
        }
    }
}
