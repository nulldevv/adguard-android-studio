package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment e;

    public HttpsFilteredAppsFragment$i(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
        super(1);
        this.e = httpsFilteredAppsFragment;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        java.util.List list = f7.q.m();
        java.util.List list2 = f7.q.m();
        java.util.List list3 = f7.q.m();
        java.util.List list4 = f7.q.m();
        S2.b$h item3 = new S2.b$h(list, list2, list3, list4, false);
        item2.e = item3;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d(httpsFilteredAppsFragment);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$a item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$a(item2, httpsFilteredAppsFragment2, value);
        item.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b item6 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b((t7.p) item4, item2, value2);
        item.a(value, "Https filtering: enable for all apps, act 1", (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c item7 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c(item2, httpsFilteredAppsFragment3, (t7.p) item4, value);
        item.a(value2, "Https filtering: enable for all apps, act 2", (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
