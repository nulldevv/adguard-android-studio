package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$l$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final S2.a$a i;

    public HttpsExclusionsFragment$l$a$c(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = item;
    }

    public final void a(String rule) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
        S2.a$a item2 = this.i;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item2.c();
        item.n(httpsFilteringMode, rule);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
