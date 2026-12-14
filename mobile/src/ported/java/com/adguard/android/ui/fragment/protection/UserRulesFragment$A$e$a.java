package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$A$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;
    public final X2.a j;

    public UserRulesFragment$A$e$a(X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item2) {
        super(0);
        this.e = item;
        this.i = userRulesFragment;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        X2.c$d item = this.e;
        java.util.List list = item.a();
        boolean flag = list.isEmpty();
        if (!flag) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
            X2.a item2 = this.j;
            com.adguard.android.ui.fragment.protection.UserRulesFragment.h0(userRulesFragment, item2);
            return;
        }
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment.f0(userRulesFragment2);
    }
}
