package com.adguard.android.ui.fragment.protection;
import e7.E;
import e.l;
import C4.e;

/** UserRulesFragment.kt */
public final class UserRulesFragment$J$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final android.app.Activity i;

    public UserRulesFragment$J$d$b(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, android.app.Activity activity) {
        super(1);
        this.e = userRulesFragment;
        this.i = activity;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        android.app.Activity activity = this.i;
        int value = l.hF;
        com.adguard.android.ui.fragment.protection.UserRulesFragment.T(userRulesFragment, item, activity, value);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
