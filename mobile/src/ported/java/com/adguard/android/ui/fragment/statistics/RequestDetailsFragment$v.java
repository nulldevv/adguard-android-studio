package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$v extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final G.h$r i;

    public RequestDetailsFragment$v(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, G.h$r item) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        G.h$r item = this.i;
        com.adguard.filter.NativeFilterRule nativeFilterRule = item.a();
        String text = nativeFilterRule.ruleText;
        kotlin.jvm.internal.p.f((Object) text, "ruleText");
        T2.k item2 = T2.k.Block;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
        T2.g item3 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v$a item4 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v$a((Object) item3);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.U(requestDetailsFragment, text, item2, (kotlin.jvm.functions.Function1) item4, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
