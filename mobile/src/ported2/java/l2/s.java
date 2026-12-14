package l2;

/** R8$$SyntheticClass */
public final class s implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment e;
    public final String i;

    public s(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment, String text) {
        this.e = applicationStatisticsFragment;
        this.i = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a.a(applicationStatisticsFragment, text, view);
    }
}
