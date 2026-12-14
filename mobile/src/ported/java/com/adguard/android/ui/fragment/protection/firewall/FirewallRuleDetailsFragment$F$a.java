package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$F$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment i;
    public final kotlin.jvm.internal.G j;

    public FirewallRuleDetailsFragment$F$a(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, kotlin.jvm.internal.G item) {
        super(1);
        this.e = list;
        this.i = firewallRuleDetailsFragment;
        this.j = item;
    }

    public final void a(C4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        i5.d item2 = item.d();
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a item4 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a(list, firewallRuleDetailsFragment, item3);
        item2.j((kotlin.jvm.functions.Function1) item4);
        item.g(4);
    }

    public Object invoke(Object object) {
        C4.e item = (C4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
