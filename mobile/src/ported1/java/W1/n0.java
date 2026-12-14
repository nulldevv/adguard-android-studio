package W1;

/** R8$$SyntheticClass */
public final class n0 implements android.view.View.OnClickListener {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI e;
    public final String i;
    public final int j;

    public n0(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI, String text, int value) {
        this.e = constructITIDI;
        this.i = text;
        this.j = value;
    }

    public final void onClick(android.view.View view) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI constructITIDI = this.e;
        String text = this.i;
        int value = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.D(constructITIDI, text, value, view);
    }
}
