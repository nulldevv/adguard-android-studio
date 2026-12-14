package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class c implements androidx.fragment.app.FragmentOnAttachListener {
    public final androidx.navigation.NavigatorState e;
    public final androidx.navigation.fragment.FragmentNavigator i;

    public c(androidx.navigation.NavigatorState navigatorState, androidx.navigation.fragment.FragmentNavigator fragmentNavigator) {
        this.e = navigatorState;
        this.i = fragmentNavigator;
    }

    public final void onAttachFragment(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        androidx.navigation.NavigatorState navigatorState = this.e;
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = this.i;
        androidx.navigation.fragment.FragmentNavigator.a(navigatorState, fragmentNavigator, fragmentManager, fragment);
    }
}
