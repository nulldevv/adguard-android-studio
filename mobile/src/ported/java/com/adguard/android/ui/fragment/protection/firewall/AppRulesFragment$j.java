package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$j extends N4.x {
    public final boolean g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;

    public AppRulesFragment$j(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a(flag, colorStrategy, appRulesFragment), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = appRulesFragment;
        this.g = flag;
        this.h = colorStrategy;
    }

    public final boolean i() {
        return this.g;
    }

    public final X4.a j() {
        return this.h;
    }
}
