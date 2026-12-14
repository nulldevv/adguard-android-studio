package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public HttpsInstallCAFragment$c$c(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        String text = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c.i(other);
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c item = (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
