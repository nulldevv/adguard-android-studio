package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public class AppRulesFragment$a extends N4.w {
    public final int g;
    public final String h;
    public final String i;
    public final I2.B$g j;
    public final X4.a k;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment l;

    public AppRulesFragment$a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value, String label, String packageName, I2.B$g firewallAppSettings, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a(appRulesFragment, label, firewallAppSettings, packageName, colorStrategy, value), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$c(firewallAppSettings, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) label, "label");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) firewallAppSettings, "firewallAppSettings");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.l = appRulesFragment;
        this.g = value;
        this.h = label;
        this.i = packageName;
        this.j = firewallAppSettings;
        this.k = colorStrategy;
    }

    public final X4.a i() {
        return this.k;
    }

    public final I2.B$g j() {
        return this.j;
    }

    public final String k() {
        return this.h;
    }

    public final int l() {
        return this.g;
    }
}
