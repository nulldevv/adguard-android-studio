package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.https.HttpsFilteringMode e;

    public HttpsExclusionsFragment$a$c(com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = httpsFilteringMode;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = it.i();
        if (httpsFilteringMode != httpsFilteringMode2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
