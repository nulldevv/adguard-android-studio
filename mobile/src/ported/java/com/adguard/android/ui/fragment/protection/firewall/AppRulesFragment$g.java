package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$g extends N4.v {
    public final String g;
    public final String h;
    public final int i;
    public final C5.b j;
    public final X4.a k;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment l;

    public AppRulesFragment$g(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, String text, String text2, int value, C5.b item, X4.a item2) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$a(text, appRulesFragment, text2, item2), (t7.a) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$b(appRulesFragment, text, text2, value, item, item2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$c(text2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$d(item2), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "name");
        kotlin.jvm.internal.p.g((Object) text2, "packageName");
        kotlin.jvm.internal.p.g((Object) item, "appGroupHolder");
        kotlin.jvm.internal.p.g((Object) item2, "colorStrategy");
        this.l = appRulesFragment;
        this.g = text;
        this.h = text2;
        this.i = value;
        this.j = item;
        this.k = item2;
    }

    public final X4.a i() {
        return this.k;
    }

    public final String j() {
        return this.h;
    }
}
