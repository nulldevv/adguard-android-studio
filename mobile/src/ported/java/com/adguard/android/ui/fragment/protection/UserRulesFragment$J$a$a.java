package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$J$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.a i;
    public final android.net.Uri j;
    public final int k;
    public final int l;
    public final int m;

    public UserRulesFragment$J$a$a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2, int value3) {
        super(1);
        this.e = userRulesFragment;
        this.i = item;
        this.j = uri;
        this.k = value;
        this.l = value2;
        this.m = value3;
    }

    public static void a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2, int value3, android.view.View view, y4.p item2) {
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a.c(userRulesFragment, item, uri, value, value2, value3, view, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2, int value3, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) userRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$userRuleType");
        kotlin.jvm.internal.p.g((Object) uri, "$uri");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "dialog");
        m3.N item3 = com.adguard.android.ui.fragment.protection.UserRulesFragment.L(userRulesFragment);
        m3.P item4 = item3.getBackground();
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a$a item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a$a(userRulesFragment, item, uri, item2, value, value2, value3);
        item4.d((t7.a) item5);
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$preview");
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.a item2 = this.i;
        android.net.Uri uri = this.j;
        int value = this.k;
        int value2 = this.l;
        int value3 = this.m;
        d2.F item3 = new d2.F(userRulesFragment, item2, uri, value, value2, value3);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
