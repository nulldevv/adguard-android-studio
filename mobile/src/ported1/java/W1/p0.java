package W1;

/** R8$$SyntheticClass */
public final class p0 implements android.view.View.OnClickListener {
    public final androidx.fragment.app.FragmentActivity e;
    public final String i;
    public final t7.a j;
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment k;

    public p0(androidx.fragment.app.FragmentActivity fragmentActivity, String text, t7.a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment) {
        this.e = fragmentActivity;
        this.i = text;
        this.j = item;
        this.k = extensionDetailsFragment;
    }

    public final void onClick(android.view.View view) {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        String text = this.i;
        t7.a item = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.k;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.E(fragmentActivity, text, item, extensionDetailsFragment, view);
    }
}
