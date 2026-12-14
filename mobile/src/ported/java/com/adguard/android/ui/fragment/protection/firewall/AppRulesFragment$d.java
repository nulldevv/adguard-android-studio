package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$d extends N4.v {
    public final String g;
    public final String h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment j;

    public AppRulesFragment$d(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value, String label, String packageName, y4.b dialog, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a(appRulesFragment, packageName, colorStrategy, label, value, dialog), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$b(packageName), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$c(label, packageName, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) label, "label");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = appRulesFragment;
        this.g = label;
        this.h = packageName;
        this.i = colorStrategy;
    }

    public final X4.a i() {
        return this.i;
    }

    public final String j() {
        return this.g;
    }

    public final String k() {
        return this.h;
    }
}
