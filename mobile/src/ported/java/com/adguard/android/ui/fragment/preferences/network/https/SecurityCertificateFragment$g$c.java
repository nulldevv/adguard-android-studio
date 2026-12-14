package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public SecurityCertificateFragment$g$c(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.i();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g item = (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
