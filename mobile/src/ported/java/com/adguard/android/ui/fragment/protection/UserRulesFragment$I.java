package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$I extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.a i;
    public final android.net.Uri j;
    public final android.app.Activity k;

    public UserRulesFragment$I(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, android.app.Activity activity) {
        super(1);
        this.e = userRulesFragment;
        this.i = item;
        this.j = uri;
        this.k = activity;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        int value3 = item.e();
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.a item2 = this.i;
        android.net.Uri uri = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a item3 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a(userRulesFragment, item2, uri, value3, value2);
        item.a(value, "Export processing", (kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b item4 = com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b.e;
        item.a(value2, "Export successfully ended", (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.e;
        android.app.Activity activity = this.k;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c(userRulesFragment2, activity);
        item.a(value3, "Export failed", (kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
