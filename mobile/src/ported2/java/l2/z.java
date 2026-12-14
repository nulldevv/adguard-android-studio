package l2;

/** R8$$SyntheticClass */
public final class z implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment e;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI i;
    public final String j;

    public z(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, String text) {
        this.e = companyStatisticsFragment;
        this.i = networkTypeForUI;
        this.j = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a.a(companyStatisticsFragment, networkTypeForUI, text, view);
    }
}
