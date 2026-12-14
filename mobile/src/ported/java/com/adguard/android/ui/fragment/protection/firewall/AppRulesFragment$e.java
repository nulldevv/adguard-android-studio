package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$e extends N4.s {
    public final String g;
    public final C5.a h;
    public final java.util.List i;
    public final X4.a j;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment k;

    public AppRulesFragment$e(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value, String text, C5.a item, java.util.List list, y4.b item2, X4.a item3) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a(list, item, text, appRulesFragment, item3, value, item2), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$b(text), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$c(item, item3), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "label");
        kotlin.jvm.internal.p.g((Object) item, "openedHolder");
        kotlin.jvm.internal.p.g((Object) list, "inGroupApps");
        kotlin.jvm.internal.p.g((Object) item2, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "colorStrategy");
        this.k = appRulesFragment;
        this.g = text;
        this.h = item;
        this.i = list;
        this.j = item3;
    }

    public final X4.a i() {
        return this.j;
    }

    public final java.util.List j() {
        return this.i;
    }

    public final String k() {
        return this.g;
    }

    public final C5.a l() {
        return this.h;
    }
}
