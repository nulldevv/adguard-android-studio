package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$l extends N4.v {
    public final String g;
    public final String h;
    public final C5.b i;
    public final X4.a j;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment k;

    public FirewallRuleDetailsFragment$l(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, String packageName, String name, C5.b appGroupHolder, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a(name, firewallRuleDetailsFragment, packageName, colorStrategy), (t7.a) new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$b(firewallRuleDetailsFragment, name, packageName, appGroupHolder, colorStrategy), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$c(packageName), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$d(name, colorStrategy), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) appGroupHolder, "appGroupHolder");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.k = firewallRuleDetailsFragment;
        this.g = packageName;
        this.h = name;
        this.i = appGroupHolder;
        this.j = colorStrategy;
    }

    public final X4.a i() {
        return this.j;
    }

    public final String j() {
        return this.h;
    }

    public final String k() {
        return this.g;
    }
}
