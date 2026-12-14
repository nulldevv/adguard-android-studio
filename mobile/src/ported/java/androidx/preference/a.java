package androidx.preference;

/** R8$$SyntheticClass */
public final class a implements androidx.fragment.app.FragmentManager$OnBackStackChangedListener {
    public final androidx.preference.PreferenceHeaderFragmentCompat a;

    public a(androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat) {
        this.a = preferenceHeaderFragmentCompat;
    }

    public final void onBackStackChanged() {
        androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat = this.a;
        androidx.preference.PreferenceHeaderFragmentCompat.g(preferenceHeaderFragmentCompat);
    }
}
