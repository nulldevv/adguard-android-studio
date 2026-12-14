package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallGlobalRulesFragment.kt */
public final class FirewallGlobalRulesFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A7.f e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment i;

    public FirewallGlobalRulesFragment$e(A7.f item, com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment firewallGlobalRulesFragment) {
        super(1);
        this.e = item;
        this.i = firewallGlobalRulesFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.C$b item3 = (I2.C$b) object;
        if (item3 == null) {
            if (item3 == null) {
                return;
            }
            boolean flag = item3.e();
            if (flag) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment firewallGlobalRulesFragment = this.i;
            I2.C item4 = com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment.C(firewallGlobalRulesFragment);
            item4.k();
            return;
        }
        boolean flag2 = item3.n();
        if (flag2) {
            if (item3 == null) {
                return;
            }
            boolean flag3 = item3.e();
            if (flag3) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment firewallGlobalRulesFragment2 = this.i;
            I2.C item5 = com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment.C(firewallGlobalRulesFragment2);
            item5.k();
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment firewallGlobalRulesFragment3 = this.i;
        String text = item3.l();
        com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment.G(firewallGlobalRulesFragment3, text, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
