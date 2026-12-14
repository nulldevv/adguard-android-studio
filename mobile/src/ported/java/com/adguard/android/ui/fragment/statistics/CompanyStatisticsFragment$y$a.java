package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$y$a(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(1);
        this.e = networkTypeForUI;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI[] array = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        item.e((Object) networkTypeForUI);
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a item2 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item2);
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI2 = this.e;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$b item3 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$b(networkTypeForUI2, companyStatisticsFragment, text);
        item.d((kotlin.jvm.functions.Function2) item3);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
