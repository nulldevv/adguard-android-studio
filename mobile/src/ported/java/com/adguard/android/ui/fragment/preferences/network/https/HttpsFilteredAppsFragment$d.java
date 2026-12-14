package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$d extends N4.v {
    public final String g;
    public final String h;
    public final int i;
    public final C5.b j;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment k;

    public HttpsFilteredAppsFragment$d(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, String name, String packageName, int value, C5.b appGroupHolder) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$a(name, httpsFilteredAppsFragment, packageName), (t7.a) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$b(httpsFilteredAppsFragment, name, packageName, value, appGroupHolder), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$c(packageName), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$d(name, value), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) appGroupHolder, "appGroupHolder");
        this.k = httpsFilteredAppsFragment;
        this.g = name;
        this.h = packageName;
        this.i = value;
        this.j = appGroupHolder;
    }

    public final String i() {
        return this.g;
    }

    public final String j() {
        return this.h;
    }

    public final int k() {
        return this.i;
    }
}
