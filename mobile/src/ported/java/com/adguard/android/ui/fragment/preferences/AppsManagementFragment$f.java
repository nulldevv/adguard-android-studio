package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$f extends N4.v {
    public final int g;
    public final String h;
    public final String i;
    public final java.util.List j;
    public final C5.a k;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment l;

    public AppsManagementFragment$f(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, int value, String name, String summary, java.util.List inGroupApps, C5.a openedHolder) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a(name, summary, appsManagementFragment, inGroupApps, openedHolder), (t7.a) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$b(appsManagementFragment, value, name, summary, inGroupApps), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$c(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$d(name, summary, openedHolder), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) summary, "summary");
        kotlin.jvm.internal.p.g((Object) inGroupApps, "inGroupApps");
        kotlin.jvm.internal.p.g((Object) openedHolder, "openedHolder");
        this.l = appsManagementFragment;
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
