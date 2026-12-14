package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$b extends N4.u {
    public final int g;
    public final String h;
    public final String i;
    public final boolean j;
    public final C5.a k;
    public final boolean l;
    public final java.util.List m;
    public final C5.a n;
    public final X4.a o;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment p;

    public HttpsFilteredAppsFragment$b(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, int value, String text, String text2, boolean flag, C5.a item, boolean flag2, java.util.List list, C5.a item2, X4.a item3) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a(text, text2, flag2, httpsFilteredAppsFragment, flag, list, item2, item, item3, value), (t7.a) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$b(httpsFilteredAppsFragment, value, text, text2, flag, item, flag2, list, item3), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$c(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$d(text, text2, item, flag2, item2, item3), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "name");
        kotlin.jvm.internal.p.g((Object) text2, "summary");
        kotlin.jvm.internal.p.g((Object) item, "checkedHolder");
        kotlin.jvm.internal.p.g((Object) list, "inGroupApps");
        kotlin.jvm.internal.p.g((Object) item2, "openedHolder");
        kotlin.jvm.internal.p.g((Object) item3, "colorStrategy");
        this.p = httpsFilteredAppsFragment;
        this.g = value;
        this.h = text;
        this.i = text2;
        this.j = flag;
        this.k = item;
        this.l = flag2;
        this.m = list;
        this.n = item2;
        this.o = item3;
    }

    public final C5.a i() {
        return this.k;
    }

    public final X4.a j() {
        return this.o;
    }

    public final boolean k() {
        return this.l;
    }

    public final int l() {
        return this.g;
    }

    public final java.util.List m() {
        return this.m;
    }

    public final String n() {
        return this.h;
    }

    public final C5.a o() {
        return this.n;
    }

    public final String p() {
        return this.i;
    }
}
