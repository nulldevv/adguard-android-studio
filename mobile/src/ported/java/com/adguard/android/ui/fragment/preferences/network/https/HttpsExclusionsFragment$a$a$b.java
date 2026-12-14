package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public HttpsExclusionsFragment$a$a$b(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(2);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public final void a(String rule, boolean flag) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        item.b(httpsFilteringMode, rule);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.e;
        S2.a item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment2);
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = this.i;
        boolean flag2 = (flag ^ true);
        item2.s(httpsFilteringMode2, rule, flag2);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        this.a(text, flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
