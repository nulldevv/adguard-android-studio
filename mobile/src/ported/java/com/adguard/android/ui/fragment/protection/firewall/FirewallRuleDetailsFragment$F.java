package com.adguard.android.ui.fragment.protection.firewall;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment i;
    public final kotlin.jvm.internal.G j;
    public final androidx.fragment.app.FragmentActivity k;

    public FirewallRuleDetailsFragment$F(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, kotlin.jvm.internal.G item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = list;
        this.i = firewallRuleDetailsFragment;
        this.j = item;
        this.k = fragmentActivity;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.p9;
        item2.h(value);
        f item3 = ((a) item).o();
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.i;
        kotlin.jvm.internal.G item4 = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a item5 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a(list, firewallRuleDetailsFragment, item4);
        item3.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.k;
        kotlin.jvm.internal.G item6 = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$b item7 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$b(firewallRuleDetailsFragment2, fragmentActivity, item6);
        item.A((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
