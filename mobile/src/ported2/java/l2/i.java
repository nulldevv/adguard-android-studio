package l2;

/** R8$$SyntheticClass */
public final class i implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment e;
    public final V2.b$b i;
    public final String j;

    public i(com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, V2.b$b item, String text) {
        this.e = allCompaniesStatisticsFragment;
        this.i = item;
        this.j = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.e;
        V2.b$b item = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$c.a(allCompaniesStatisticsFragment, item, text, view);
    }
}
