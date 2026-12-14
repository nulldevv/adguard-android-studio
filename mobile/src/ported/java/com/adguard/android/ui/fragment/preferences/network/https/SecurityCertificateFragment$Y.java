package com.adguard.android.ui.fragment.preferences.network.https;
import i5.d;
import e7.E;
import e.l;
import I5.b$b$a;
import C4.f;
import C4.b;
import C4.a;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$Y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final b$b$a i;
    public final android.view.View j;

    public SecurityCertificateFragment$Y(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, b$b$a item, android.view.View view) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = item;
        this.j = view;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Nr;
        item2.h(value);
        f item3 = ((a) item).o();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        b$b$a item4 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$a item5 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$a(securityCertificateFragment, item4);
        item3.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
        b$b$a item6 = this.i;
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$b item7 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$b(securityCertificateFragment2, item6, view);
        item.A((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
