package G1;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.tv.TvAboutFragment e;
    public final com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b i;

    public d(com.adguard.android.ui.fragment.tv.TvAboutFragment tvAboutFragment, com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b item) {
        this.e = tvAboutFragment;
        this.i = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.tv.TvAboutFragment tvAboutFragment = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b item = this.i;
        com.adguard.android.ui.fragment.tv.TvAboutFragment.n(tvAboutFragment, item, view);
    }
}
