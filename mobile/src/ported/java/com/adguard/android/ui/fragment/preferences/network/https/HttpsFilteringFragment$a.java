package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteringFragment.kt */
public final class HttpsFilteringFragment$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public HttpsFilteringFragment$a(Object object) {
        super(2, object, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void b(int value, android.os.Bundle bundle) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment = (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) object;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.E(httpsFilteringFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
