package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final I2.I$c j;

    public HttpsInstallCAFragment$k(com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment httpsInstallCAFragment, androidx.recyclerview.widget.RecyclerView recyclerView, I2.I$c item) {
        super(1);
        this.e = httpsInstallCAFragment;
        this.i = recyclerView;
        this.j = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment httpsInstallCAFragment = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        I2.I$c item2 = this.j;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a item3 = new com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a(httpsInstallCAFragment, recyclerView, item2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$b item4 = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
