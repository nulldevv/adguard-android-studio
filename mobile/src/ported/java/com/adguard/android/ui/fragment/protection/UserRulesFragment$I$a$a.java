package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$I$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.a i;
    public final android.net.Uri j;
    public final int k;
    public final int l;

    public UserRulesFragment$I$a$a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2) {
        super(1);
        this.e = userRulesFragment;
        this.i = item;
        this.j = uri;
        this.k = value;
        this.l = value2;
    }

    public static void a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2, android.view.View view, y4.p item2) {
        com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a.c(userRulesFragment, item, uri, value, value2, view, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, int value, int value2, android.view.View view, y4.p dialog) {
        kotlin.jvm.internal.p.g((Object) userRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$userRuleType");
        kotlin.jvm.internal.p.g((Object) uri, "$uri");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        m3.N item2 = com.adguard.android.ui.fragment.protection.UserRulesFragment.L(userRulesFragment);
        m3.P item3 = item2.getBackground();
        com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a$a item4 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a$a(userRulesFragment, item, uri, dialog, value, value2);
        item3.d((t7.a) item4);
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$preview");
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.a item2 = this.i;
        android.net.Uri uri = this.j;
        int value = this.k;
        int value2 = this.l;
        d2.C item3 = new d2.C(userRulesFragment, item2, uri, value, value2);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
