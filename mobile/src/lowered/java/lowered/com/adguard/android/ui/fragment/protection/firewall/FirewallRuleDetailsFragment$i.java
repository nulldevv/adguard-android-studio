package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i) */
public final class FirewallRuleDetailsFragment$i {
    public String appNames;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;LX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "appNames";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i) self).k = arg1;
        i3 = api.e.g.A3;
        o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i$a) o6).$init(arg1, arg4, arg6, arg5);
        o1 = self;
        o2 = arg1;
        i4 = arg2;
        o5 = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j) o1).$init(o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i) self).appNames = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i) self).colorStrategy = arg6;
        return;
    }
}
