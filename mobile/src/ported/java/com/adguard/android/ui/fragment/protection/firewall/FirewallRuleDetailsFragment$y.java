package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final int i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public FirewallRuleDetailsFragment$y(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, int value, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = value;
        this.j = recyclerView;
    }

    public final void a(C5.b configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        int value = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.Z(firewallRuleDetailsFragment, configuration, value);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
        N4.Q item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.L(firewallRuleDetailsFragment2);
        if (item == null) {
            if (0 != 0) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            kotlin.jvm.internal.p.d((Object) recyclerView);
            N4.Q item2 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.Y(firewallRuleDetailsFragment3, recyclerView, configuration);
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.V(firewallRuleDetailsFragment3, item2);
            return;
        }
        item.a();
        e7.E item3 = e7.E.a;
        if (item3 != null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
        kotlin.jvm.internal.p.d((Object) recyclerView2);
        N4.Q item4 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.Y(firewallRuleDetailsFragment4, recyclerView2, configuration);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.V(firewallRuleDetailsFragment4, item4);
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
