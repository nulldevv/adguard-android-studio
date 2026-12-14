package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$B$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X2.c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;

    public UserRulesFragment$B$a$a(X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = item;
        this.i = userRulesFragment;
    }

    public final void a(boolean flag) {
        X2.c$d item = this.e;
        boolean flag2 = item instanceof X2.c$d$b;
        if (!flag2) {
            boolean flag3 = item instanceof X2.c$d$a;
            if (!flag3) {
                return;
            }
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
            X2.c item2 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment);
            item2.d0(flag);
            return;
        }
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.i;
        X2.c item3 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment2);
        item3.f0(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
