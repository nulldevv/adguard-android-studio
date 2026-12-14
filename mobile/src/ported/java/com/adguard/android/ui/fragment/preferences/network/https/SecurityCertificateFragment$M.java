package com.adguard.android.ui.fragment.preferences.network.https;
import e7.E;
import e.l;
import J.i$c$b;
import J.i$c$a;
import J.i$c;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$M extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;

    public SecurityCertificateFragment$M(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(1);
        this.e = securityCertificateFragment;
    }

    public final void a(i$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof i$c$b;
        if (!flag) {
            i$c$a item = i$c$a.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) it, (Object) item);
            if (!flag2) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
            int value = l.tr;
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.o0(securityCertificateFragment, value);
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
        int value2 = l.ur;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.o0(securityCertificateFragment2, value2);
    }

    public Object invoke(Object object) {
        i$c item = (i$c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
