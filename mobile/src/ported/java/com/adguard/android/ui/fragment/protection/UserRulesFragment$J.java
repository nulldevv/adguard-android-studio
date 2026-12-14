package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$J extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.a i;
    public final android.net.Uri j;
    public final android.app.Activity k;

    public UserRulesFragment$J(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, android.app.Activity activity) {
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
        int value4 = item.e();
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.a item2 = this.i;
        android.net.Uri uri = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a item3 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a(userRulesFragment, item2, uri, value3, value4, value2);
        item.a(value, "Processing import", (kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b item4 = com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b.e;
        item.a(value2, "Successfully finish import", (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.e;
        android.app.Activity activity = this.k;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c(userRulesFragment2, activity);
        item.a(value3, "Failed import", (kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment3 = this.e;
        android.app.Activity activity2 = this.k;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d item6 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d(userRulesFragment3, activity2);
        item.a(value4, "Wrong file format", (kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
