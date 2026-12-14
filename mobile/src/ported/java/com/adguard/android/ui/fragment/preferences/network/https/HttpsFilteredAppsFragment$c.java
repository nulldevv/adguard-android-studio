package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$c extends N4.v {
    public final String g;
    public final String h;
    public final int i;
    public final C5.b j;
    public final X4.a k;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment l;

    public HttpsFilteredAppsFragment$c(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, String text, String text2, int value, C5.b item, X4.a item2) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$a(text, httpsFilteredAppsFragment, text2, item2), (t7.a) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$b(httpsFilteredAppsFragment, text, text2, value, item, item2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$c(text2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$d(item2), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "name");
        kotlin.jvm.internal.p.g((Object) text2, "packageName");
        kotlin.jvm.internal.p.g((Object) item, "appGroupHolder");
        kotlin.jvm.internal.p.g((Object) item2, "colorStrategy");
        this.l = httpsFilteredAppsFragment;
        this.g = text;
        this.h = text2;
        this.i = value;
        this.j = item;
        this.k = item2;
    }

    public final C5.b i() {
        return this.j;
    }

    public final X4.a j() {
        return this.k;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.h;
    }
}
