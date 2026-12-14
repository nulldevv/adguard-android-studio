package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$T extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final S2.i$d i;

    public SecurityCertificateFragment$T(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, S2.i$d item) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        S2.i item = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.Y(securityCertificateFragment);
        item.u(true);
        S2.i$d item2 = this.i;
        boolean flag = item2.b();
        if (flag) {
            return;
        }
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a item3 = com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(item3, (androidx.fragment.app.Fragment) securityCertificateFragment2, false, (J.q) null, 6, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
