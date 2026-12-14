package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$c;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import Z1.B;
import C4.f;
import C4.b;
import C4.a;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$W extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment i;

    public SecurityCertificateFragment$W(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = securityCertificateFragment;
    }

    public static void a(kotlin.jvm.internal.D item, androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, y4.b item2) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W.c(item, fragmentActivity, securityCertificateFragment, item2);
    }

    public static final void c(kotlin.jvm.internal.D item, androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$redirectToSettings");
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) securityCertificateFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (flag) {
            k item2 = k.a;
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$c item3 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$c(securityCertificateFragment);
            item2.p((android.content.Context) fragmentActivity, (t7.a) item3);
            return;
        }
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        d item3 = ((a) item).v();
        int value = l.Kr;
        item3.h(value);
        f item4 = ((a) item).o();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$a item5 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$a.e;
        item4.j((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$b item6 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$b(item2);
        item.A((kotlin.jvm.functions.Function1) item6);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.i;
        B item7 = new B(item2, fragmentActivity, securityCertificateFragment);
        ((a) item).w((d$c) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
