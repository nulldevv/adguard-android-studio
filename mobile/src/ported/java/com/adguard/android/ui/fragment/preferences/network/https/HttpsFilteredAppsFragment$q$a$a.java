package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import y4.b;
import t7.a;
import m3.P;
import m3.N;
import i5.d;
import e7.E;
import e.l;
import Z1.u;
import D4.j;
import D4.e;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$q$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment e;

    public HttpsFilteredAppsFragment$q$a$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
        super(1);
        this.e = httpsFilteredAppsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a.c(httpsFilteredAppsFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, b dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) httpsFilteredAppsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        progress.start();
        N item = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.K(httpsFilteredAppsFragment);
        P item2 = item.getBackground();
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a(httpsFilteredAppsFragment, progress, dialog);
        item2.d((a) item3);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.we;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.e;
        u item3 = new u(httpsFilteredAppsFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
