package com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment e;
    public final C5.b i;

    public AllCompaniesStatisticsFragment$e(com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, C5.b item) {
        super(1);
        this.e = allCompaniesStatisticsFragment;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.i;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.e;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$a item3 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$a(item2, allCompaniesStatisticsFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment.F(allCompaniesStatisticsFragment2);
        if (constructLEIT != null) {
            com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment3 = this.e;
            com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b item4 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b(allCompaniesStatisticsFragment3);
            ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item4);
            com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$c item5 = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$c.e;
            ((N4.a) item).p((kotlin.jvm.functions.Function1) item5);
            return;
        }
        kotlin.jvm.internal.p.x("searchView");
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment4 = this.e;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b item6 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$b(allCompaniesStatisticsFragment4);
        ((N4.a) item).z((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, (kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$c item7 = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e$c.e;
        ((N4.a) item).p((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
