package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X4.a e;

    public AppRulesFragment$g$d(X4.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        X4.a item = this.e;
        X4.a item2 = it.i();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g item = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
