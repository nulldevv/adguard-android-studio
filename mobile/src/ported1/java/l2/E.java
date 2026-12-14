package l2;

/** R8$$SyntheticClass */
public final class E implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;
    public final String j;

    public E(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text) {
        this.e = companyStatisticsFragment;
        this.i = groupedStatisticsSortedBy;
        this.j = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p$a.a(companyStatisticsFragment, groupedStatisticsSortedBy, text, view);
    }
}
