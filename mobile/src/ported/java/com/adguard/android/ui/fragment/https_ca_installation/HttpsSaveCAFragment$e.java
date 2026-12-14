package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsSaveCAFragment.kt */
public final class HttpsSaveCAFragment$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public HttpsSaveCAFragment$e(Object object) {
        super(1, object, com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.class, "onCertificateExported", "onCertificateExported(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Success;)V", 0);
    }

    public final void b(J.i$c$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment httpsSaveCAFragment = (com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) object;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.I(httpsSaveCAFragment, p0);
    }

    public Object invoke(Object object) {
        J.i$c$b item = (J.i$c$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
