package com.adguard.android.ui.fragment.protection;
import y4.o;
import e7.E;
import e.l;
import a5.h;
import a5.b;

/** UserRulesFragment.kt */
public final class UserRulesFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final android.view.View i;

    public UserRulesFragment$s(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, android.view.View view) {
        super(1);
        this.e = userRulesFragment;
        this.i = view;
    }

    public final void a(o requestResult) {
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        int[] array = com.adguard.android.ui.fragment.protection.UserRulesFragment$s$a.a;
        int value = ((Enum) requestResult).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
            com.adguard.android.ui.fragment.protection.UserRulesFragment.i0(userRulesFragment);
            return;
        }
        if (value2 == 2) {
            android.view.View view = this.i;
            h item = new h(view);
            int value3 = l.eF;
            b item2 = ((b) item).r(value3);
            h item3 = (h) item2;
            ((b) item3).y();
            return;
        }
        if (value2 == 3) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.e;
            int value4 = l.dF;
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
