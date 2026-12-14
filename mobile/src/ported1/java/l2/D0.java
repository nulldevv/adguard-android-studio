package l2;

/** R8$$SyntheticClass */
public final class D0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;

    public D0(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.e = statisticsFragment;
        this.i = groupedStatisticsSortedBy;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$q$a.a(statisticsFragment, groupedStatisticsSortedBy, view);
    }
}
