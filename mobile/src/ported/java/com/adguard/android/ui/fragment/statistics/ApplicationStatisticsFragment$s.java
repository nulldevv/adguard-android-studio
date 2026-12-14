package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment i;

    public ApplicationStatisticsFragment$s(C5.b item, com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment) {
        super(1);
        this.e = item;
        this.i = applicationStatisticsFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a item3 = new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a(item2, applicationStatisticsFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b item4 = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
