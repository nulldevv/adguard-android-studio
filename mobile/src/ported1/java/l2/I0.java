package l2;

/** R8$$SyntheticClass */
public final class I0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;
    public final String k;
    public final String l;

    public I0(com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment, com.adguard.android.storage.DatePeriod datePeriod, String text, String text2, String text3) {
        this.e = subdomainStatisticsFragment;
        this.i = datePeriod;
        this.j = text;
        this.k = text2;
        this.l = text3;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        String text = this.j;
        String text2 = this.k;
        String text3 = this.l;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$a.a(subdomainStatisticsFragment, datePeriod, text, text2, text3, view);
    }
}
