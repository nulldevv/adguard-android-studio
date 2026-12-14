package l2;

/** R8$$SyntheticClass */
public final class I implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment e;
    public final String i;

    public I(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, String text) {
        this.e = domainStatisticsFragment;
        this.i = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i$a.a(domainStatisticsFragment, text, view);
    }
}
