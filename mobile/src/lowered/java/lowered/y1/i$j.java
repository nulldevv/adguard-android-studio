package lowered.y1;

/** y1.i$j */
public final class i$j {
    public int c;
    /** LH/w; */
    public Object d;

    /** <init>(ILH/w;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = ((api.H.w) arg2).c();
        o2 = ((api.H.A) arg2).a();
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Firewall blocked the connection ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(arg1);
        o4 = ", network type is ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o1 = ", the Firewall\'s reason: [";
        ((api.java.lang.StringBuilder) o3).append(o1);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o1 = "]";
        ((api.java.lang.StringBuilder) o3).append(o1);
        o1 = ((api.java.lang.StringBuilder) o3).$toString();
        i2 = 0;
        o2 = null;
        ((api.y1.i) self).$init(o0, o1, o2);
        ((api.y1.i$j) self).c = arg1;
        ((api.y1.i$j) self).d = arg2;
        return;
    }

    /** c()LH/w; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y1.i$j) self).d;
        return o0;
    }
}
