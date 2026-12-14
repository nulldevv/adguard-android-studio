package l2;

/** R8$$SyntheticClass */
public final class F0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment$t i;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI j;

    public F0(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        this.e = statisticsFragment;
        this.i = item;
        this.j = networkTypeForUI;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item = this.i;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = this.j;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$a.a(statisticsFragment, item, networkTypeForUI, view);
    }
}
