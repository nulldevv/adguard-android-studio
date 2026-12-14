package com.adguard.android.ui.fragment.preferences.network.https;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$j$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment i;

    public HttpsFilteredAppsFragment$j$d(android.view.View view, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
        super(1);
        this.e = view;
        this.i = httpsFilteredAppsFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.i;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d$a(httpsFilteredAppsFragment, view2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
