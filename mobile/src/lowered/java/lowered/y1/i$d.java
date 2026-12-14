package lowered.y1;

/** y1.i$d */
public final class i$d {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object c;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "filterRule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Connection blocked by the rule \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        o2 = "\'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        i2 = 0;
        o2 = null;
        ((api.y1.i) self).$init(o0, o1, o2);
        ((api.y1.i$d) self).c = arg1;
        return;
    }

    /** c()Lcom/adguard/filter/NativeFilterRule; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y1.i$d) self).c;
        return o0;
    }
}
