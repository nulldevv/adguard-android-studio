package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) */
public final class FirewallRuleDetailsFragment$j$a$a$b$a {
    /** Ljava/util/List; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object j;
    /** Landroid/widget/ImageView; */
    public Object k;

    /** <init>(Ljava/util/List;Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/widget/ImageView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).j;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).k;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.b0(o1, o0, o2);
                    o0 = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.a5.Snack$h.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a) self).i;
                    ((api.a5.Snack$h) o0).$init(o1);
                    i1 = api.e.l.v9;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                case 5:
                    return;
            }
        }
    }
}
