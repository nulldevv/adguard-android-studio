package com.adguard.android.ui.fragment.preferences.network.https;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public HttpsExclusionsFragment$s(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.de;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.ce;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a(httpsExclusionsFragment, httpsFilteringMode);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
