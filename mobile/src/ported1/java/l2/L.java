package l2;

/** R8$$SyntheticClass */
public final class L implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment e;
    public final String i;
    public final String j;
    public final String k;

    public L(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, String text, String text2, String text3) {
        this.e = domainStatisticsFragment;
        this.i = text;
        this.j = text2;
        this.k = text3;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        String text3 = this.k;
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$a.a(domainStatisticsFragment, text, text2, text3, view);
    }
}
