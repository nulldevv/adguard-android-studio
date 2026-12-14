package lowered.y1;

/** y1.i$f */
public final class i$f {

    /** <init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "requestResult";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.corelibs.tcpip.ConnectionRequestResult) arg1).getRedirectAddress();
                    i1 = ((api.com.adguard.corelibs.tcpip.ConnectionRequestResult) arg1).isForceDirectConnection();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "allowed";
                    block = 3; continue;
                case 2:
                    o1 = "not allowed";
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Connection redirected by redirect rule, the redirect address: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ", traffic ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o0 = " to be routed through the proxy";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    i1 = 0;
                    o1 = null;
                    ((api.y1.i) self).$init(arg1, o0, o1);
                    return;
            }
        }
    }
}
