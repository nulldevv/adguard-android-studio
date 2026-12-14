package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$B$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.c$d i;

    public UserRulesFragment$B$a$c(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.c$d item) {
        super(1);
        this.e = userRulesFragment;
        this.i = item;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        N4.Z item2 = N4.Z.Left;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.c$d item3 = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$a item4 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$a(userRulesFragment, item3);
        item.c(item2, (kotlin.jvm.functions.Function1) item4);
        N4.Z item5 = N4.Z.Right;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.e;
        X2.c$d item6 = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$b item7 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$b(userRulesFragment2, item6);
        item.a(item5, (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
