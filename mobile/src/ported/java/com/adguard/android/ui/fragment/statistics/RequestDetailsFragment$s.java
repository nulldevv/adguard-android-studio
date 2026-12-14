package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final com.adguard.filter.NativeFilterRule i;

    public RequestDetailsFragment$s(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, com.adguard.filter.NativeFilterRule nativeFilterRule) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = nativeFilterRule;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.i;
        String text = nativeFilterRule.ruleText;
        kotlin.jvm.internal.p.f((Object) text, "ruleText");
        T2.k item = T2.k.Block;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
        T2.g item2 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s$a item3 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s$a((Object) item2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.S(requestDetailsFragment, text, item, (kotlin.jvm.functions.Function1) item3, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
