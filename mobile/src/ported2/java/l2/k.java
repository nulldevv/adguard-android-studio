package l2;

/** R8$$SyntheticClass */
public final class k implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment e;
    public final String i;
    public final V2.c$a j;

    public k(com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text, V2.c$a item) {
        this.e = allDomainsStatisticsFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.e;
        String text = this.i;
        V2.c$a item = this.j;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$c.b(allDomainsStatisticsFragment, text, item, view);
    }
}
