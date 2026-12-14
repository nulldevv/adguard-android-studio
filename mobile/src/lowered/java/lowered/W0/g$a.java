package lowered.W0;

/** W0.g$a */
public final class g$a {

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.FilterAction.BYPASS;
                    if (arg1 == 0) { block = 2; continue; }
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
                    ((api.W0.g) self).$init(o0, arg1, o1, o2);
                    return;
            }
        }
    }
}
