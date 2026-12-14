package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsSaveCAFragment.kt */
public final class HttpsSaveCAFragment$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public HttpsSaveCAFragment$f(Object object) {
        super(1, object, com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.class, "onFailure", "onFailure(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Error;)V", 0);
    }

    public final void b(J.i$c$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment httpsSaveCAFragment = (com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) object;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.J(httpsSaveCAFragment, p0);
    }

    public Object invoke(Object object) {
        J.i$c$a item = (J.i$c$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
