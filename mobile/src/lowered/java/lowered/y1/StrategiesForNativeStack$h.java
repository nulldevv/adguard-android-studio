package lowered.y1;

/** StrategiesForNativeStack.kt (y1.i$h) */
public final class StrategiesForNativeStack$h {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object filterRule;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;Z)V */
    public static void initialize(Object self, Object filterRule, int throughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterRule";
                    api.kotlin.jvm.internal.Intrinsics.g(filterRule, o0);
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
                    o2 = "Connection whitelisted by the rule \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(filterRule);
                    o2 = "\', traffic ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    oA2 = " to be routed through the outbound proxy";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    ((api.y1.StrategiesForNativeStack) self).$init(o0, oA2, o1);
                    ((api.y1.StrategiesForNativeStack$h) self).filterRule = filterRule;
                    return;
            }
        }
    }
}
