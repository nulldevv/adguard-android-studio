package lowered.T2;

/** T2.i$b */
public final class i$b {
    public String c;

    /** <init>(ZLjava/lang/String;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "appName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.APPNAME;
        i1 = 0;
        o1 = null;
        ((api.T2.i) self).$init(arg1, o0, o1);
        ((api.T2.i$b) self).c = arg2;
        return;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.i$b) self).c;
        return o0;
    }
}
