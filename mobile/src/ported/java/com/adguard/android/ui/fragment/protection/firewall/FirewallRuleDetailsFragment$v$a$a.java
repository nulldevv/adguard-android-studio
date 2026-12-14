package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$v$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS i;
    public final int j;
    public final I2.E$c k;

    public FirewallRuleDetailsFragment$v$a$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, int value, I2.E$c item) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = constructITS;
        this.j = value;
        this.k = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        I2.E item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.P(firewallRuleDetailsFragment);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.i;
        android.content.Context context = ((android.view.View) constructITS).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = this.j;
        Boolean item2 = Boolean.valueOf(flag);
        item.t(context, value, item2);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
        I2.E$c item3 = this.k;
        i2.j item4 = item3.j();
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.E(firewallRuleDetailsFragment2, item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
