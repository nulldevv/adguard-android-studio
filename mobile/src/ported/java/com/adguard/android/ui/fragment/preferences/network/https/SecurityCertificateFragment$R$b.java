package com.adguard.android.ui.fragment.preferences.network.https;
import t7.a;
import e7.E;
import e.b;
import S2.i$d;
import L4.c;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$R$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i$d e;
    public final android.view.View i;
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment j;

    public SecurityCertificateFragment$R$b(i$d item, android.view.View view, com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment) {
        super(1);
        this.e = item;
        this.i = view;
        this.j = securityCertificateFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        i$d item2 = this.e;
        boolean flag = item2.a();
        item.h(flag);
        android.view.View view = this.i;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.j;
        i$d item3 = this.e;
        android.view.View view2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b$a(securityCertificateFragment, item3, view2);
        item.f((a) item4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
