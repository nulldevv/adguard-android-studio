package l2;

/** R8$$SyntheticClass */
public final class n implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment e;
    public final String i;
    public final String j;
    public final V2.d$a k;

    public n(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, V2.d$a item) {
        this.e = allSubdomainsStatisticsFragment;
        this.i = text;
        this.j = text2;
        this.k = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        V2.d$a item = this.k;
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c.b(allSubdomainsStatisticsFragment, text, text2, item, view);
    }
}
