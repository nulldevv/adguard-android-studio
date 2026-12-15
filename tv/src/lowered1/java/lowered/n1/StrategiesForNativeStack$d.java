package lowered.n1;

/** StrategiesForNativeStack.kt (n1.i$d) */
public final class StrategiesForNativeStack$d {
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object filterRule;

    /** <init>(Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object filterRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "filterRule";
        api.kotlin.jvm.internal.Intrinsics.f(filterRule, o0);
        o0 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.REJECT;
        o1 = "REJECT";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Connection blocked by the rule \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(filterRule);
        o2 = "\'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        i2 = 0;
        o2 = null;
        ((api.n1.StrategiesForNativeStack) self).$init(o0, o1, o2);
        ((api.n1.StrategiesForNativeStack$d) self).filterRule = filterRule;
        return;
    }

    /** c()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getFilterRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n1.StrategiesForNativeStack$d) self).filterRule;
        return o0;
    }
}
