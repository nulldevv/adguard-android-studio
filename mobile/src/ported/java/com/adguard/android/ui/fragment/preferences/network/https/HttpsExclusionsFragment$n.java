package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$n extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final S2.a$a i;

    public HttpsExclusionsFragment$n(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item) {
        super(0);
        this.e = httpsExclusionsFragment;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.F(httpsExclusionsFragment);
        if (httpsFilteringMode != null) {
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.e;
            S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment2);
            item.p(true, httpsFilteringMode);
            S2.a$a item2 = this.i;
            boolean flag = item2.d();
            if (!flag) {
                com.adguard.android.ui.activity.HttpsCaActivationActivity$a item3 = com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment3 = this.e;
                com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(item3, (androidx.fragment.app.Fragment) httpsExclusionsFragment3, false, (J.q) null, 6, (Object) null);
                return;
            }
            return;
        }
    }
}
