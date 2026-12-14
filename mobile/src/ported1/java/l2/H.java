package l2;

/** R8$$SyntheticClass */
public final class H implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;
    public final String k;

    public H(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, com.adguard.android.storage.DatePeriod datePeriod, String text, String text2) {
        this.e = domainStatisticsFragment;
        this.i = datePeriod;
        this.j = text;
        this.k = text2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        String text = this.j;
        String text2 = this.k;
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h$a.a(domainStatisticsFragment, datePeriod, text, text2, view);
    }
}
