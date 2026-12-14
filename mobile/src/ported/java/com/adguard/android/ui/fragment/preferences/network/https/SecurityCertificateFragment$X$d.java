package com.adguard.android.ui.fragment.preferences.network.https;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$X$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment i;

    public SecurityCertificateFragment$X$d(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = securityCertificateFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Kr;
        item2.h(value);
        f item3 = item.h();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$a item4 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$a.e;
        item3.j((kotlin.jvm.functions.Function1) item4);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b item5 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b(fragmentActivity, securityCertificateFragment);
        item.d((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
