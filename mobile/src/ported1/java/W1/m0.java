package W1;

/** R8$$SyntheticClass */
public final class m0 implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment e;
    public final String i;
    public final I2.u$a j;

    public m0(com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, String text, I2.u$a item) {
        this.e = extensionDetailsFragment;
        this.i = text;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.e;
        String text = this.i;
        I2.u$a item = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.B(extensionDetailsFragment, text, item, view);
    }
}
