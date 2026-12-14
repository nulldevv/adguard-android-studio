package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$g$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final java.util.List i;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment j;
    public final y4.b k;

    public FilterRequestsFragment$g$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, java.util.List list, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment, y4.b item) {
        super(1);
        this.e = constructLEIT;
        this.i = list;
        this.j = filterRequestsFragment;
        this.k = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        java.util.List list = this.i;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.j;
        y4.b item2 = this.k;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$a item3 = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$a(list, filterRequestsFragment, item2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        kotlin.jvm.internal.p.f((Object) constructLEIT, "$searchView");
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b item4 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b.e;
        ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
