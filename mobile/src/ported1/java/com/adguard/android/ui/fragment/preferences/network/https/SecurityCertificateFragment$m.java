package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$m extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Context e;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment i;

    public SecurityCertificateFragment$m(android.content.Context context, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(0);
        this.e = context;
        this.i = securityCertificateFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        android.content.Context context = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.i;
        D1.h item2 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.T(securityCertificateFragment);
        String text = item2.A("adguard-security-certificate");
        g5.k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
    }
}
