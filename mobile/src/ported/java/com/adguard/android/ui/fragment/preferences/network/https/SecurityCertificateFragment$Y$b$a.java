package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$Y$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final I5.b$b$a i;
    public final android.view.View j;

    public SecurityCertificateFragment$Y$b$a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, I5.b$b$a item, android.view.View view) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = item;
        this.j = view;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, I5.b$b$a item, android.view.View view, y4.b item2, D4.j item3) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$b$a.c(securityCertificateFragment, item, view, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, I5.b$b$a item, android.view.View view, y4.b dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) securityCertificateFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$rootManager");
        kotlin.jvm.internal.p.g((Object) view, "$sourceView");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.c0(securityCertificateFragment, item, view);
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.d();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        I5.b$b$a item3 = this.i;
        int value = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.d0(securityCertificateFragment, item3);
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
        I5.b$b$a item4 = this.i;
        android.view.View view = this.j;
        Z1.H item5 = new Z1.H(securityCertificateFragment2, item4, view);
        item.e((y4.d$b) item5);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
