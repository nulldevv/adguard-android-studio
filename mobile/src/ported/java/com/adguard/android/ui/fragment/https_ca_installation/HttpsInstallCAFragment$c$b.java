package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public HttpsInstallCAFragment$c$b(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        int value = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c.j(other);
        int value2 = this.e;
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c item = (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
