package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$w$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X2.c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment$d j;

    public UserRulesFragment$w$a(X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, com.adguard.android.ui.fragment.protection.UserRulesFragment$d item2) {
        super(1);
        this.e = item;
        this.i = userRulesFragment;
        this.j = item2;
    }

    public final X2.c$c a(String newRule) {
        kotlin.jvm.internal.p.g((Object) newRule, "newRule");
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
            com.adguard.android.ui.fragment.protection.UserRulesFragment$d item4 = this.j;
            String text = item4.k();
            com.adguard.android.ui.fragment.protection.UserRulesFragment$d item5 = this.j;
            boolean flag3 = item5.j();
            return item3.A(text, newRule, flag3);
        }
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.i;
        X2.c item6 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment2);
        com.adguard.android.ui.fragment.protection.UserRulesFragment$d item7 = this.j;
        String text2 = item7.k();
        com.adguard.android.ui.fragment.protection.UserRulesFragment$d item8 = this.j;
        boolean flag4 = item8.j();
        X2.c$c item9 = item6.B(text2, newRule, flag4);
        return item9;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        X2.c$c item = this.a(text);
        return item;
    }
}
