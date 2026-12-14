package com.adguard.android.ui.fragment.protection.firewall;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$j$a$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment i;
    public final int j;

    public FirewallRuleDetailsFragment$j$a$a$c(android.view.View view, com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, int value) {
        super(1);
        this.e = view;
        this.i = firewallRuleDetailsFragment;
        this.j = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.i;
        int value3 = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c$a item2 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c$a(firewallRuleDetailsFragment, value3);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
