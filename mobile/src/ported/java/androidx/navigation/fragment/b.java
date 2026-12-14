package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class b implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.navigation.fragment.FragmentNavigator e;

    public b(androidx.navigation.fragment.FragmentNavigator fragmentNavigator) {
        this.e = fragmentNavigator;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.navigation.fragment.FragmentNavigator fragmentNavigator = this.e;
        androidx.navigation.fragment.FragmentNavigator.b(fragmentNavigator, lifecycleOwner, event);
    }
}
