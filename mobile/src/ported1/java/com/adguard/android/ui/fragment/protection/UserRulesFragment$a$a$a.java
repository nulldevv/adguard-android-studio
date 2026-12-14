package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X2.c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;

    public UserRulesFragment$a$a$a(X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = item;
        this.i = userRulesFragment;
    }

    public final X2.c$c a(String rule) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        X2.c$d item = this.e;
        boolean flag = item instanceof X2.c$d$b;
        if (!flag) {
            boolean flag2 = item instanceof X2.c$d$a;
            if (!flag2) {
                e7.l item2 = new e7.l();
                throw item2;
            }
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
            X2.c item3 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment);
            return item3.s(rule);
        }
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.i;
        X2.c item4 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment2);
        X2.c$c item5 = item4.t(rule);
        return item5;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        X2.c$c item = this.a(text);
        return item;
    }
}
