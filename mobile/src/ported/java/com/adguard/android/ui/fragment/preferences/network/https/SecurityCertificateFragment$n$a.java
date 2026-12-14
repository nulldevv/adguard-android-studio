package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final android.content.Context i;

    public SecurityCertificateFragment$n$a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, android.content.Context context) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = context;
    }

    public final void a(J.f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        m3.N item = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.X(securityCertificateFragment);
        m3.L item2 = item.a();
        android.content.Context context = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n$a$a(context, it);
        m3.M.a(item2, (t7.a) item3);
    }

    public Object invoke(Object object) {
        J.f item = (J.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
