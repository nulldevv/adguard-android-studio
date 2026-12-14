package com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt */
public final class AllDomainsStatisticsFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment e;
    public final C5.b i;

    public AllDomainsStatisticsFragment$e(com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, C5.b item) {
        super(1);
        this.e = allDomainsStatisticsFragment;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.i;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.e;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a item3 = new com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a(item2, allDomainsStatisticsFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment.F(allDomainsStatisticsFragment2);
        if (constructLEIT != null) {
            com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b item4 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b.e;
            ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item4);
            com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c item5 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c.e;
            ((N4.a) item).p((kotlin.jvm.functions.Function1) item5);
            return;
        }
        kotlin.jvm.internal.p.x("searchView");
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b item6 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b.e;
        ((N4.a) item).z((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c item7 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c.e;
        ((N4.a) item).p((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
