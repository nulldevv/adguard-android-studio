package W1;

/** R8$$SyntheticClass */
public final class t implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final int i;

    public t(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, int value) {
        this.e = appDetailsFragment;
        this.i = value;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        int value = this.i;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment.C(appDetailsFragment, value, view);
    }
}
