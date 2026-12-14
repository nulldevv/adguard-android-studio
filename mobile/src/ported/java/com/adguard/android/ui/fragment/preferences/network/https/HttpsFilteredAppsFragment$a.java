package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$a extends N4.x {
    public final String g;
    public final String h;
    public final int i;
    public final boolean j;
    public final C5.a k;
    public final boolean l;
    public final X4.a m;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment n;

    public HttpsFilteredAppsFragment$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, String text, String text2, int value, boolean flag, C5.a item, boolean flag2, X4.a item2) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a(text, flag2, httpsFilteredAppsFragment, flag, text2, item2, item, value), (t7.a) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$b(httpsFilteredAppsFragment, text, text2, value, flag, item, flag2, item2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$c(text2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$d(text, value, item, flag2, item2), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "name");
        kotlin.jvm.internal.p.g((Object) text2, "packageName");
        kotlin.jvm.internal.p.g((Object) item, "checkedHolder");
        kotlin.jvm.internal.p.g((Object) item2, "colorStrategy");
        this.n = httpsFilteredAppsFragment;
        this.g = text;
        this.h = text2;
        this.i = value;
        this.j = flag;
        this.k = item;
        this.l = flag2;
        this.m = item2;
    }

    public final C5.a i() {
        return this.k;
    }

    public final X4.a j() {
        return this.m;
    }

    public final boolean k() {
        return this.l;
    }

    public final String l() {
        return this.g;
    }

    public final String m() {
        return this.h;
    }

    public final int n() {
        return this.i;
    }
}
