package lowered.T2;

/** RuleModifier.kt (T2.i$b) */
public final class RuleModifier$b {
    public String appName;

    /** <init>(ZLjava/lang/String;)V */
    public static void initialize(Object self, int enabled, Object appName) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "appName";
        api.kotlin.jvm.internal.Intrinsics.g(appName, o0);
        o0 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.APPNAME;
        i1 = 0;
        o1 = null;
        ((api.T2.RuleModifier) self).$init(enabled, o0, o1);
        ((api.T2.RuleModifier$b) self).appName = appName;
        return;
    }

    /** c()Ljava/lang/String; */
    public static Object getAppName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RuleModifier$b) self).appName;
        return o0;
    }
}
