package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final C5.b j;

    public FirewallRuleDetailsFragment$A(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, androidx.recyclerview.widget.RecyclerView recyclerView, C5.b item) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = recyclerView;
        this.j = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$a item2 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$a.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item2);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b item3 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b(firewallRuleDetailsFragment, recyclerView);
        ((N4.a) item).v((kotlin.jvm.functions.Function1) item3);
        C5.b item4 = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c item5 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c(item4, firewallRuleDetailsFragment2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
