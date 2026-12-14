package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment$t i;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment j;

    public StatisticsFragment$E$a(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = networkTypeForUI;
        this.i = item;
        this.j = statisticsFragment;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI[] array = com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        item.e((Object) networkTypeForUI);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$a item2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item2);
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI2 = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item3 = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.j;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$b item4 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$b(networkTypeForUI2, item3, statisticsFragment);
        item.d((kotlin.jvm.functions.Function2) item4);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
