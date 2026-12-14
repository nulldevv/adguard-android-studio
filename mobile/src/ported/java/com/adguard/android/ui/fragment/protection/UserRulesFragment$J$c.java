package com.adguard.android.ui.fragment.protection;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;
import C4.f;

/** UserRulesFragment.kt */
public final class UserRulesFragment$J$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final android.app.Activity i;

    public UserRulesFragment$J$c(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, android.app.Activity activity) {
        super(1);
        this.e = userRulesFragment;
        this.i = activity;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.s5;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$a item2 = com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$a.e;
        item.l(value, (kotlin.jvm.functions.Function1) item2);
        d item3 = item.j();
        int value2 = l.eF;
        item3.h(value2);
        f item4 = item.h();
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        android.app.Activity activity = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$b item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$b(userRulesFragment, activity);
        item4.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$c item6 = com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$c.e;
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
