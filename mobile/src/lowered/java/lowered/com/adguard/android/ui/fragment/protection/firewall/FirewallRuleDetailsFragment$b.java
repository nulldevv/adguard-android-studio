package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) */
public final class FirewallRuleDetailsFragment$b {
    /** Ljava/util/List; */
    public Object inGroupApps;
    /** LC5/a; */
    public Object openedHolder;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/util/List;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "inGroupApps";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "openedHolder";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) self).i = arg1;
        i2 = api.e.g.y3;
        o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) o3).$init(arg1, arg2, arg3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$b) o4).$init(arg1, arg2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$c.e;
        o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$d) o6).$init(arg3);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) self).inGroupApps = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) self).openedHolder = arg3;
        return;
    }

    /** i()LC5/a; */
    public static Object getOpenedHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b) self).openedHolder;
        return o0;
    }
}
