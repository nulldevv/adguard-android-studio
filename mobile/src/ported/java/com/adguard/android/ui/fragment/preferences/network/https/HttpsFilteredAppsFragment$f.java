package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$f extends N4.v {
    public final int g;
    public final String h;
    public final String i;
    public final java.util.List j;
    public final C5.a k;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment l;

    public HttpsFilteredAppsFragment$f(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, int value, String name, String summary, java.util.List inGroupApps, C5.a openedHolder) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$a(name, summary, inGroupApps, openedHolder, httpsFilteredAppsFragment), (t7.a) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$b(httpsFilteredAppsFragment, value, name, summary, inGroupApps), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$c(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$d(name, summary, openedHolder), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) summary, "summary");
        kotlin.jvm.internal.p.g((Object) inGroupApps, "inGroupApps");
        kotlin.jvm.internal.p.g((Object) openedHolder, "openedHolder");
        this.l = httpsFilteredAppsFragment;
        this.g = value;
        this.h = name;
        this.i = summary;
        this.j = inGroupApps;
        this.k = openedHolder;
    }

    public final int i() {
        return this.g;
    }

    public final String j() {
        return this.h;
    }

    public final C5.a k() {
        return this.k;
    }

    public final String l() {
        return this.i;
    }
}
