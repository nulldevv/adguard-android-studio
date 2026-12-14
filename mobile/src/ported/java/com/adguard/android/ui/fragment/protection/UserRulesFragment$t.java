package com.adguard.android.ui.fragment.protection;
import y4.o;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import X2.a;

/** UserRulesFragment.kt */
public final class UserRulesFragment$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final a i;
    public final android.view.View j;

    public UserRulesFragment$t(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, a item, android.view.View view) {
        super(1);
        this.e = userRulesFragment;
        this.i = item;
        this.j = view;
    }

    public final void a(o requestResult) {
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        int[] array = com.adguard.android.ui.fragment.protection.UserRulesFragment$t$a.a;
        int value = ((Enum) requestResult).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
            a item = this.i;
            com.adguard.android.ui.fragment.protection.UserRulesFragment.h0(userRulesFragment, item);
            return;
        }
        if (value2 == 2) {
            android.view.View view = this.j;
            h item2 = new h(view);
            int value3 = l.YE;
            b item3 = ((b) item2).r(value3);
            h item4 = (h) item3;
            ((b) item4).y();
            return;
        }
        if (value2 == 3) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.e;
            int value4 = l.XE;
            com.adguard.android.ui.fragment.protection.UserRulesFragment.g0(userRulesFragment2, value4);
            return;
        }
    }

    public Object invoke(Object object) {
        o item = (o) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
