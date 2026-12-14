package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$A$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public FirewallRuleDetailsFragment$A$b$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = recyclerView;
    }

    public final void a(N4.d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$a item2 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$a.e;
        ((N4.a0) item).i((kotlin.jvm.functions.Function1) item2);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$b item3 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$b(firewallRuleDetailsFragment, recyclerView);
        ((N4.a0) item).a((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.d0 item = (N4.d0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
