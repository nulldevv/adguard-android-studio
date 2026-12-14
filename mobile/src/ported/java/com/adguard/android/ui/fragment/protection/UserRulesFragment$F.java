package com.adguard.android.ui.fragment.protection;
import i5.d;
import e7.E;
import e.l;
import X2.c$d;
import C4.f;
import C4.b;
import C4.a;

/** UserRulesFragment.kt */
public final class UserRulesFragment$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;

    public UserRulesFragment$F(c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = item;
        this.i = userRulesFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.pF;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.mF;
        item3.g(value2);
        c$d item4 = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a(item4, userRulesFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
