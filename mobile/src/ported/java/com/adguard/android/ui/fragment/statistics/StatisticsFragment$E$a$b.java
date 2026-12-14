package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$E$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment$t i;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment j;

    public StatisticsFragment$E$a$b(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(2);
        this.e = networkTypeForUI;
        this.i = item;
        this.j = statisticsFragment;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkType, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) networkType, "networkType");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        if (networkType != networkTypeForUI) {
            com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item = this.i;
            int[] array = com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$b$a.a;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.j;
                V2.m item2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment);
                item2.y(networkType);
                ((y4.d) dialog).dismiss();
                return;
            }
            if (value2 == 2) {
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment2 = this.j;
                V2.m item3 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment2);
                item3.w(networkType);
                ((y4.d) dialog).dismiss();
                return;
            }
            if (value2 == 3) {
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment3 = this.j;
                V2.m item4 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment3);
                item4.x(networkType);
                ((y4.d) dialog).dismiss();
                return;
            }
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) object;
        y4.b item = (y4.b) object2;
        this.a(networkTypeForUI, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
