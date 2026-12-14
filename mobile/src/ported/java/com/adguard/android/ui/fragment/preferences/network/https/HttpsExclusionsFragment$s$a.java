package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$s$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public HttpsExclusionsFragment$s$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a(httpsExclusionsFragment, httpsFilteringMode);
        item.m((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
