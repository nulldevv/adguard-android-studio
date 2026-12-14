package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;

    public CompanyStatisticsFragment$g$c(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        super(1);
        this.e = networkTypeForUI;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI2 = it.i();
        if (networkTypeForUI != networkTypeForUI2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g item = (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
