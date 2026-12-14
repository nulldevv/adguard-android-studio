package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$y$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$y$a$b(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(2);
        this.e = networkTypeForUI;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkType, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) networkType, "networkType");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.e;
        if (networkType != networkTypeForUI) {
            com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
            V2.f item = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.E(companyStatisticsFragment);
            String text = this.j;
            item.o(networkType, text);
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
