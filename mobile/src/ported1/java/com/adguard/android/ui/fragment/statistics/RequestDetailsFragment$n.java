package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final String i;
    public final T2.k j;

    public RequestDetailsFragment$n(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, String text, T2.k item) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = text;
        this.j = item;
    }

    public final void a(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        String text = this.i;
        T2.k item = this.j;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
        T2.g item2 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n$a item3 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n$a((Object) item2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.S(requestDetailsFragment, text, item, (kotlin.jvm.functions.Function1) item3, view);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
