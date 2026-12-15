package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) */
public final class FirewallRuleDetailsFragment$s {
    public int titleId;
    /** Ljava/lang/Integer; */
    public Object summaryId;
    public boolean showSummary;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;Z)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).j = arg1;
        i1 = api.e.g.D3;
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$a) o2).$init(arg2, arg3, arg4);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$c) o5).$init(arg4);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).titleId = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).summaryId = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).showSummary = arg4;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA4 = null;
                case 4:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** i()Z */
    public static int getShowSummary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s) self).showSummary;
        return i0;
    }
}
