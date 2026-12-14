package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$j$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final android.view.View i;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment j;
    public final android.widget.ImageView k;

    public FirewallRuleDetailsFragment$j$a$a$b(java.util.List list, android.view.View view, com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = list;
        this.i = view;
        this.j = firewallRuleDetailsFragment;
        this.k = imageView;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        java.util.List list = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.j;
        android.widget.ImageView imageView = this.k;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a item2 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a(list, view, firewallRuleDetailsFragment, imageView);
        item.f((t7.a) item2);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
