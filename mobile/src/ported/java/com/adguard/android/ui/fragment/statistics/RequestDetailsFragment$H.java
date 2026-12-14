package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.b;
import C4.a;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$H extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final H0.a i;

    public RequestDetailsFragment$H(android.content.Context context, H0.a item) {
        super(1);
        this.e = context;
        this.i = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Dx;
        item2.h(value);
        int value2 = g.H;
        android.content.Context context = this.e;
        H0.a item3 = this.i;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$a item4 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$a(context, item3);
        item.C(value2, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$b item5 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$b.e;
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
