package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final com.adguard.filter.NativeFilterRule i;
    public final T2.k j;

    public RequestDetailsFragment$y(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, com.adguard.filter.NativeFilterRule nativeFilterRule, T2.k item) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = nativeFilterRule;
        this.j = item;
    }

    public final void a(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule = this.i;
        String text = nativeFilterRule.ruleText;
        kotlin.jvm.internal.p.f((Object) text, "ruleText");
        T2.k item = this.j;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
        T2.g item2 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y$a item3 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y$a((Object) item2);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.U(requestDetailsFragment, text, item, (kotlin.jvm.functions.Function1) item3, view);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
