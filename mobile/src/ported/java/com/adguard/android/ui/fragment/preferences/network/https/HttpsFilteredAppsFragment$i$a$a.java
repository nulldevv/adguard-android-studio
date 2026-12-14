package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment i;
    public final int j;

    public HttpsFilteredAppsFragment$i$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, int value) {
        super(1);
        this.e = item;
        this.i = httpsFilteredAppsFragment;
        this.j = value;
    }

    public final Integer a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.internal.G item = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.i;
        S2.b item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.M(httpsFilteredAppsFragment);
        S2.b$h item3 = item2.z();
        item.e = item3;
        int value = this.j;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        Integer integer = this.a(view);
        return integer;
    }
}
