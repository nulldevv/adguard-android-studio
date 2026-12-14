package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final android.view.View i;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment j;

    public UserRulesFragment$B(C5.b item, android.view.View view, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = item;
        this.i = view;
        this.j = userRulesFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a item3 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a(item2, view, userRulesFragment, item);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
