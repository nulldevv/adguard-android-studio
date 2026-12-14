package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class a implements androidx.fragment.app.FragmentOnAttachListener {
    public final androidx.navigation.fragment.DialogFragmentNavigator e;

    public a(androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator) {
        this.e = dialogFragmentNavigator;
    }

    public final void onAttachFragment(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        androidx.navigation.fragment.DialogFragmentNavigator dialogFragmentNavigator = this.e;
        androidx.navigation.fragment.DialogFragmentNavigator.a(dialogFragmentNavigator, fragmentManager, fragment);
    }
}
