package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$m extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment e;
    public final S2.b$g i;

    public HttpsFilteredAppsFragment$m(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, S2.b$g item) {
        super(0);
        this.e = httpsFilteredAppsFragment;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.e;
        S2.b item = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.M(httpsFilteredAppsFragment);
        item.B(true);
        S2.b$g item2 = this.i;
        boolean flag = item2.d();
        if (!flag) {
            com.adguard.android.ui.activity.HttpsCaActivationActivity$a item3 = com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.e;
            com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(item3, (androidx.fragment.app.Fragment) httpsFilteredAppsFragment2, false, (J.q) null, 6, (Object) null);
            return;
        }
    }
}
