package com.adguard.android.ui.fragment.https_ca_installation;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** HttpsSaveCAFragment.kt */
public final class HttpsSaveCAFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HttpsSaveCAFragment$g(com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment httpsSaveCAFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = httpsSaveCAFragment;
        this.i = fragmentActivity;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Pc;
        item2.h(value);
        f item3 = ((a) item).o();
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$a item4 = com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$a.e;
        item3.i((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment httpsSaveCAFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b item5 = new com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b(httpsSaveCAFragment, fragmentActivity);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
