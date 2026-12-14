package com.adguard.android.ui.fragment.protection.firewall;
import t7.o;
import p5.m;
import p5.l$a;
import i2.j;
import e7.E;
import e.l;
import X4.b;
import X4.a;
import N4.e0$a;
import N4.P$b;
import I2.E$c;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$p$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final E$c i;
    public final boolean j;
    public final int k;

    public FirewallRuleDetailsFragment$p$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, E$c item, boolean flag, int value) {
        super(3);
        this.e = firewallRuleDetailsFragment;
        this.i = item;
        this.j = flag;
        this.k = value;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$bindViewHolder");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        E$c item3 = this.i;
        j item4 = item3.i();
        int value = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.D(firewallRuleDetailsFragment, item4);
        l$a.a((p5.l) view, value, false, 2, (Object) null);
        int value2 = l.u9;
        view.setMiddleTitle(value2);
        boolean flag = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
        int value3 = this.k;
        E$c item5 = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$a$a item6 = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$a$a(firewallRuleDetailsFragment2, view, value3, item5);
        view.w(flag, (kotlin.jvm.functions.Function1) item6);
        E$c item7 = this.i;
        a item8 = item7.a();
        b.h((m) view, item8);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructITS, item2);
        E item3 = E.a;
        return item3;
    }
}
