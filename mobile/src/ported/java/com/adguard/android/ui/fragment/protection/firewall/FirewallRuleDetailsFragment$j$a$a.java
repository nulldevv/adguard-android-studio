package com.adguard.android.ui.fragment.protection.firewall;
import e7.E;
import e.f;
import L4.e;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final int i;
    public final java.util.List j;
    public final android.view.View k;
    public final android.widget.ImageView l;

    public FirewallRuleDetailsFragment$j$a$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, int value, java.util.List list, android.view.View view, android.widget.ImageView imageView) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = value;
        this.j = list;
        this.k = view;
        this.l = imageView;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.k1;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        int value2 = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$a item2 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$a(firewallRuleDetailsFragment, value2);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value3 = f.s9;
        java.util.List list = this.j;
        android.view.View view = this.k;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
        android.widget.ImageView imageView = this.l;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b item3 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b(list, view, firewallRuleDetailsFragment2, imageView);
        item.c(value3, (kotlin.jvm.functions.Function1) item3);
        int value4 = f.c8;
        android.view.View view2 = this.k;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
        int value5 = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c item4 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c(view2, firewallRuleDetailsFragment3, value5);
        item.c(value4, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
