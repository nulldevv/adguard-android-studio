package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final int i;

    public SecurityCertificateFragment$e$c(int value, int value2) {
        super(1);
        this.e = value;
        this.i = value2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.j();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        int value3 = this.i;
        int value4 = it.i();
        if (value3 != value4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e item = (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
