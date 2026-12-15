package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) */
public final class FirewallRuleDetailsFragment$D {
    /** LA7/f; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object i;
    public int j;

    /** <init>(LA7/f;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.t7.Functions$a.class);
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    iA1 = ((api.I2.FirewallRuleDetailsViewModel$c) arg1).c();
                    i0 = 1;
                    if (iA1 != i0) { block = 11; continue; }
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.t7.Functions$a.class);
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    iA1 = ((api.I2.FirewallRuleDetailsViewModel$c) arg1).o();
                    if (iA1 != i0) { block = 10; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.t7.Functions$a.class);
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (arg1 == null) { block = 10; continue; }
                case 5:
                    iA1 = ((api.I2.FirewallRuleDetailsViewModel$c) arg1).e();
                    if (iA1 != i0) { block = 10; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.t7.Functions$a.class);
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.I2.FirewallRuleDetailsViewModel$c) arg1).m();
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    i0 = api.e.f.L4;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o2).p0();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.S(arg1, i0, o1);
                    block = 12; continue;
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    i0 = api.e.f.u;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    i2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).j;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    o4 = "uid";
                    ((api.android.os.BaseBundle) o1).putInt(o4, i2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o3).p0();
                    api.x3.BundleExtensions.i(o1, o2);
                    o2 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.S(arg1, i0, o1);
                    block = 12; continue;
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    i0 = api.e.f.L4;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o2).p0();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.S(arg1, i0, o1);
                    block = 12; continue;
                case 11:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    i0 = api.e.f.M4;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o2).p0();
                    o1 = api.x3.BundleExtensions.i(o1, o2);
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.S(arg1, i0, o1);
                case 12:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
