package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) */
public final class FirewallFragment$m {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment; */
    public Object e;
    /** LA7/f; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;LA7/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.B(o0);
                    o1 = api.z.EventName.MoreInfoClick;
                    o2 = api.z.EventRefererPage.RequiredUsageStatsAccessToastNotification;
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).i;
                    o0 = bridge.Runtime.cast(o0, api.t7.Functions$a.class);
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.I2.FirewallViewModel$b.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.FirewallViewModel$b) o0).getPrivacyUrl();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).e;
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment.F(o1, o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
