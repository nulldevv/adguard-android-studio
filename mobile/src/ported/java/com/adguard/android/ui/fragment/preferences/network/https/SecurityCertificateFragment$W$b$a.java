package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import Z1.C;
import D4.j;
import D4.e;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$W$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;

    public SecurityCertificateFragment$W$b$a(kotlin.jvm.internal.D item) {
        super(1);
        this.e = item;
    }

    public static void a(kotlin.jvm.internal.D item, b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$b$a.c(item, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.D item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$redirectToSettings");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.e = true;
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Ir;
        item2.h(value);
        kotlin.jvm.internal.D item3 = this.e;
        C item4 = new C(item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
