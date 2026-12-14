package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import Z1.A;
import D4.j;
import D4.e;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$V$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b$a e;

    static {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b$a item = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b$a();
        e = item;
    }

    public SecurityCertificateFragment$V$b$a() {
        super(1);
    }

    public static void a(b item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b$a.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.yr;
        item2.h(value);
        A item3 = new A();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
