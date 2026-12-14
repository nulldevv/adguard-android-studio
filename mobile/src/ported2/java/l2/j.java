package l2;

/** R8$$SyntheticClass */
public final class j implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment e;
    public final String i;
    public final String j;

    public j(com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text, String text2) {
        this.e = allDomainsStatisticsFragment;
        this.i = text;
        this.j = text2;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b$a.a(allDomainsStatisticsFragment, text, text2, view);
    }
}
