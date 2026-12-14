package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import C4.k;
import C4.f;
import C4.a;

/** StatisticsFragment.kt */
public final class StatisticsFragment$E extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment$t i;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment j;

    public StatisticsFragment$E(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = networkTypeForUI;
        this.i = item;
        this.j = statisticsFragment;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.GA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.HA;
        item3.g(value2);
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item4 = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.j;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a item5 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a(networkTypeForUI, item4, statisticsFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
