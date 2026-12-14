package lowered.Q0;

/** Q0.g$c */
public final class g$c {
    public int d;
    /** LF/w; */
    public Object e;

    /** <init>(ILF/w;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.com.adguard.corelibs.proxy.FilterAction.REJECT;
        o1 = ((api.F.w) arg2).c();
        o2 = ((api.F.A) arg2).a();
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
        i3 = 1;
        ((api.Q0.g) self).$init(o0, i3, o1, o2);
        ((api.Q0.g$c) self).d = arg1;
        ((api.Q0.g$c) self).e = arg2;
        return;
    }
}
