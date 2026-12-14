package l2;

/** R8$$SyntheticClass */
public final class r implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;

    public r(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment, com.adguard.android.storage.DatePeriod datePeriod, String text) {
        this.e = applicationStatisticsFragment;
        this.i = datePeriod;
        this.j = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a.a(applicationStatisticsFragment, datePeriod, text, view);
    }
}
