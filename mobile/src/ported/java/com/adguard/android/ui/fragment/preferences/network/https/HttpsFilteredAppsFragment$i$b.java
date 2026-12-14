package com.adguard.android.ui.fragment.preferences.network.https;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p e;
    public final kotlin.jvm.internal.G i;
    public final int j;

    public HttpsFilteredAppsFragment$i$b(p item, kotlin.jvm.internal.G item2, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.ze;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.ye;
        item3.g(value2);
        p item4 = this.e;
        kotlin.jvm.internal.G item5 = this.i;
        int value3 = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b$a item6 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b$a(item4, item5, value3);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
