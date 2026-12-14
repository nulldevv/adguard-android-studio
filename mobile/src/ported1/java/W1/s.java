package W1;

/** R8$$SyntheticClass */
public final class s implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final String i;

    public s(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, String text) {
        this.e = appDetailsFragment;
        this.i = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment.D(appDetailsFragment, text, view);
    }
}
