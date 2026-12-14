package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.c e;
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment i;

    public RecentActivityFragment$j(C5.c item, com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment) {
        super(1);
        this.e = item;
        this.i = recentActivityFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.c item2 = this.e;
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.i;
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a item3 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a(item2, recentActivityFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
