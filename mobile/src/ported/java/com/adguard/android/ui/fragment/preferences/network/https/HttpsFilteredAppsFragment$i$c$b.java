package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.p e;
    public final kotlin.jvm.internal.G i;
    public final int j;

    public HttpsFilteredAppsFragment$i$c$b(t7.p item, kotlin.jvm.internal.G item2, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.u(true);
        item.w(true);
        t7.p item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$a(item2, item3);
        item.m((kotlin.jvm.functions.Function1) item4);
        int value = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$b item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$b(value);
        item.o((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
