package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$F$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final android.content.Context i;

    public FirewallRuleDetailsFragment$F$a$a$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.content.Context context) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = context;
    }

    public final CharSequence a(I2.E$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        android.content.Context context = this.i;
        String text = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.I(firewallRuleDetailsFragment, it, context);
        return text;
    }

    public Object invoke(Object object) {
        I2.E$a item = (I2.E$a) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
