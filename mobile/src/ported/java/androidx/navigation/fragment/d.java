package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class d implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.navigation.fragment.FragmentNavigator e;
    public final androidx.navigation.NavBackStackEntry i;

    public d(androidx.navigation.fragment.FragmentNavigator fragmentNavigator, androidx.navigation.NavBackStackEntry navBackStackEntry) {
        this.e = fragmentNavigator;
        this.i = navBackStackEntry;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = this.e;
        androidx.navigation.NavBackStackEntry navBackStackEntry = this.i;
        androidx.navigation.fragment.FragmentNavigator$fragmentViewObserver$1.a(fragmentNavigator, navBackStackEntry, lifecycleOwner, event);
    }
}
