package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$F$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final H.w i;
    public final int j;

    public RequestDetailsFragment$F$a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H.w item, int value) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = item;
        this.j = value;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        H.w item2 = this.i;
        int value = this.j;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a$a item3 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a$a(requestDetailsFragment, item2, value);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
