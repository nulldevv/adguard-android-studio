package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) */
public final class FirewallRuleDetailsFragment$a {
    /** LI2/E$c; */
    public Object configuration;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LI2/E$c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) self).h = arg1;
        i2 = api.e.g.z3;
        o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$a) o3).$init(arg1, arg2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$b.e;
        o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) self).configuration = arg2;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;)LI2/E$c; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a) arg1).configuration;
        return arg1;
    }
}
