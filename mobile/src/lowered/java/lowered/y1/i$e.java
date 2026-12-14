package lowered.y1;

/** y1.i$e */
public final class i$e {

    /** <init>(Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = arg2 ^ 1;
                    o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.bypass(i0);
                    o1 = "bypass(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    if (arg2 == 0) { block = 2; continue; }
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
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " from exclusions list, traffic ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    arg1 = " to be routed through the outbound proxy";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg2 = 0;
                    oA2 = null;
                    ((api.y1.i) self).$init(o0, arg1, oA2);
                    return;
            }
        }
    }
}
