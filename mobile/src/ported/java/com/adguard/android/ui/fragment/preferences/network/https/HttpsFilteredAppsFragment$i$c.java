package com.adguard.android.ui.fragment.preferences.network.https;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;
import C4.f;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment i;
    public final p j;
    public final int k;

    public HttpsFilteredAppsFragment$i$c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, p item2, int value) {
        super(1);
        this.e = item;
        this.i = httpsFilteredAppsFragment;
        this.j = item2;
        this.k = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.De;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.Ce;
        item3.g(value2);
        int value3 = g.o5;
        kotlin.jvm.internal.G item4 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a(item4, httpsFilteredAppsFragment);
        item.e(value3, (kotlin.jvm.functions.Function1) item5);
        p item6 = this.j;
        kotlin.jvm.internal.G item7 = this.e;
        int value4 = this.k;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b item8 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b(item6, item7, value4);
        item.d((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
