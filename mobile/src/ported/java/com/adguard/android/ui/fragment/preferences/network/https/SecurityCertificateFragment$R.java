package com.adguard.android.ui.fragment.preferences.network.https;
import e7.E;
import e.f;
import S2.i$d;
import L4.e;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$R extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment i;
    public final i$d j;

    public SecurityCertificateFragment$R(android.view.View view, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, i$d item) {
        super(1);
        this.e = view;
        this.i = securityCertificateFragment;
        this.j = item;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.e6;
        android.view.View view = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$a(view, securityCertificateFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value2 = f.M2;
        i$d item3 = this.j;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b item4 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b(item3, view2, securityCertificateFragment2);
        item.c(value2, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
