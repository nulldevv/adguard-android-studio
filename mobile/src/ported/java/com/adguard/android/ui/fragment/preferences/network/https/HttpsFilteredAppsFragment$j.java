package com.adguard.android.ui.fragment.preferences.network.https;
import e7.E;
import e.f;
import L4.e;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment e;
    public final android.view.View i;

    public HttpsFilteredAppsFragment$j(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, android.view.View view) {
        super(1);
        this.e = httpsFilteredAppsFragment;
        this.i = view;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.q3;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$a(httpsFilteredAppsFragment, view);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value2 = f.V2;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.e;
        android.view.View view2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$b item3 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$b(httpsFilteredAppsFragment2, view2);
        item.c(value2, (kotlin.jvm.functions.Function1) item3);
        int value3 = f.X0;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$c item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$c(httpsFilteredAppsFragment3);
        item.c(value3, (kotlin.jvm.functions.Function1) item4);
        int value4 = f.e8;
        android.view.View view3 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment4 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d(view3, httpsFilteredAppsFragment4);
        item.c(value4, (kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
