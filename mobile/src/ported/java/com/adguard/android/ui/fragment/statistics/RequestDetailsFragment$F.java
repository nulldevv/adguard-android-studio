package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final int i;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment j;
    public final H.w k;
    public final int l;

    public RequestDetailsFragment$F(int value, int value2, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H.w item, int value3) {
        super(1);
        this.e = value;
        this.i = value2;
        this.j = requestDetailsFragment;
        this.k = item;
        this.l = value3;
    }

    public final void a(C4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        i5.d item2 = ((C4.a) item).v();
        int value = this.e;
        item2.h(value);
        C4.f item3 = ((C4.a) item).o();
        int value2 = this.i;
        item3.g(value2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.j;
        H.w item4 = this.k;
        int value3 = this.l;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a item5 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a(requestDetailsFragment, item4, value3);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        C4.b item = (C4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
