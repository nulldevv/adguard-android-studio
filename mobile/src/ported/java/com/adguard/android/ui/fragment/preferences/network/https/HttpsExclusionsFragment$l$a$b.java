package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$l$a$b extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final S2.a$a i;

    public HttpsExclusionsFragment$l$a$b(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item) {
        super(3);
        this.e = httpsExclusionsFragment;
        this.i = item;
    }

    public final void a(String oldRule, String newRule, boolean flag) {
        kotlin.jvm.internal.p.g((Object) oldRule, "oldRule");
        kotlin.jvm.internal.p.g((Object) newRule, "newRule");
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
        S2.a$a item2 = this.i;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item2.c();
        item.f(httpsFilteringMode, oldRule, newRule, flag);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.e;
        S2.a item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment2);
        S2.a$a item4 = this.i;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = item4.c();
        boolean flag2 = (flag ^ true);
        item3.s(httpsFilteringMode2, newRule, flag2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        String text = (String) object;
        String text2 = (String) object2;
        Boolean item = (Boolean) object3;
        boolean flag = item.booleanValue();
        this.a(text, text2, flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
