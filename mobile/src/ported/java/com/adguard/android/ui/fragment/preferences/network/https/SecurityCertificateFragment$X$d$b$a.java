package com.adguard.android.ui.fragment.preferences.network.https;
import y4.p;
import y4.d$b;
import t7.a;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import Z1.G;
import E4.i;
import D4.j;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$X$d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment i;

    public SecurityCertificateFragment$X$d$b$a(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = securityCertificateFragment;
    }

    public static void a(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, p item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a.c(fragmentActivity, securityCertificateFragment, item, item2);
    }

    public static final void c(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) securityCertificateFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        k item2 = k.a;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a$a(securityCertificateFragment);
        item2.p((android.content.Context) fragmentActivity, (a) item3);
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Ir;
        item2.h(value);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.i;
        G item3 = new G(fragmentActivity, securityCertificateFragment);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
