package com.adguard.android.ui.fragment.preferences.network.https;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import Z1.F;
import E4.i;
import D4.j;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$X$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a$a e;

    static {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a$a item = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a$a();
        e = item;
    }

    public SecurityCertificateFragment$X$c$a$a() {
        super(1);
    }

    public static void a(p item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a$a.c(item, item2);
    }

    private static final void c(p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Br;
        item2.h(value);
        F item3 = new F();
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
