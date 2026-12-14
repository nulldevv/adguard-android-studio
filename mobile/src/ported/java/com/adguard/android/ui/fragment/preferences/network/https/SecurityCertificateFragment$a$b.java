package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public SecurityCertificateFragment$a$b(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.l();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a item = (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
