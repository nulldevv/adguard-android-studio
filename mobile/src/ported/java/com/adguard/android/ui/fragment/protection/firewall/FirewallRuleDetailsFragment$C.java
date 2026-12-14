package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final A7.f i;
    public final android.content.Context j;
    public final int k;

    public FirewallRuleDetailsFragment$C(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, A7.f item, android.content.Context context, int value) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = item;
        this.j = context;
        this.k = value;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        A2.b item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.O(firewallRuleDetailsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.X(firewallRuleDetailsFragment2, (A2.b) null);
            A7.f item2 = this.i;
            t7.a item3 = (t7.a) item2;
            Object object = item3.invoke();
            I2.E$c item4 = (I2.E$c) object;
            if (item4 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
            android.content.Context context = this.j;
            int value = this.k;
            boolean flag = item4.c();
            if (flag) {
                boolean flag2 = item4.o();
                if (flag2) {
                    boolean flag3 = item4.e();
                    if (flag3) {
                        boolean flag4 = item4.m();
                        if (flag4) {
                            return;
                        }
                        I2.E item5 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment3);
                        item5.q(context, value);
                        return;
                    }
                    I2.E item6 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment3);
                    item6.r(context, value);
                    return;
                }
                String text = item4.l();
                com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.c0(firewallRuleDetailsFragment3, text, it);
                return;
            }
            I2.E item7 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment3);
            item7.p(context, value);
            return;
        }
        item.b();
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.X(firewallRuleDetailsFragment4, (A2.b) null);
        A7.f item8 = this.i;
        t7.a item9 = (t7.a) item8;
        Object object2 = item9.invoke();
        I2.E$c item10 = (I2.E$c) object2;
        if (item10 == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment5 = this.e;
        android.content.Context context2 = this.j;
        int value2 = this.k;
        boolean flag5 = item10.c();
        if (flag5) {
            boolean flag6 = item10.o();
            if (flag6) {
                boolean flag7 = item10.e();
                if (flag7) {
                    boolean flag8 = item10.m();
                    if (flag8) {
                        return;
                    }
                    I2.E item11 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment5);
                    item11.q(context2, value2);
                    return;
                }
                I2.E item12 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment5);
                item12.r(context2, value2);
                return;
            }
            String text2 = item10.l();
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.c0(firewallRuleDetailsFragment5, text2, it);
            return;
        }
        I2.E item13 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment5);
        item13.p(context2, value2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
