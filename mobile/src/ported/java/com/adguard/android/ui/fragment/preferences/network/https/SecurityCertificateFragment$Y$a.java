package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$Y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final I5.b$b$a i;

    public SecurityCertificateFragment$Y$a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, I5.b$b$a item) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = item;
    }

    public final void a(C4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        item.i(true);
        i5.d item2 = item.d();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        I5.b$b$a item3 = this.i;
        int value = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.h0(securityCertificateFragment, item3);
        item2.h(value);
        item.g(2);
    }

    public Object invoke(Object object) {
        C4.e item = (C4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
