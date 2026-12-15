package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) */
public final class FirewallRuleDetailsFragment$k {
    public String packageName;
    public String appName;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILI2/E$a;Ljava/lang/String;Ljava/lang/String;LX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "appName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) self).l = arg1;
                    i3 = api.e.g.A3;
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    arg3 = api.f7.q.e(arg3);
                case 2:
                    o5 = arg3;
                    block = 4; continue;
                case 3:
                    iA3 = 0;
                    arg3 = null;
                    block = 2; continue;
                case 4:
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k$a) o6).$init(arg1, arg4, arg6, arg5);
                    o1 = self;
                    o2 = arg1;
                    i4 = arg2;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j) o1).$init(o2, i3, i4, o5, o6);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) self).packageName = arg4;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) self).appName = arg5;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k) self).colorStrategy = arg6;
                    return;
            }
        }
    }
}
