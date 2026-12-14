package l2;

/** R8$$SyntheticClass */
public final class K implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment e;
    public final String i;
    public final String j;

    public K(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, String text, String text2) {
        this.e = domainStatisticsFragment;
        this.i = text;
        this.j = text2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a.a(domainStatisticsFragment, text, text2, view);
    }
}
