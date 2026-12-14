package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public HttpsExclusionsFragment$a$a$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public final Boolean invoke(String rule) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        boolean flag = item.k(httpsFilteringMode, rule);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
