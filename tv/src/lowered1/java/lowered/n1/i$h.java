package lowered.n1;

/** n1.i$h */
public final class i$h {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object c;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterRule";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = arg2 ^ 1;
                    o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.bypass(i0);
                    o1 = "bypass(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    if (arg2 == 0) { block = 2; continue; }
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
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = "\', traffic ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    oA2 = " to be routed through the outbound proxy";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    ((api.n1.i) self).$init(o0, oA2, o1);
                    ((api.n1.i$h) self).c = arg1;
                    return;
            }
        }
    }
}
