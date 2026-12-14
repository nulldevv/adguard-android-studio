package com.adguard.android.ui.fragment.preferences.network.https;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment e;

    public HttpsFilteredAppsFragment$p(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
        super(1);
        this.e = httpsFilteredAppsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.j0;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.i0;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p$a(httpsFilteredAppsFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
