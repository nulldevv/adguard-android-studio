package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class f implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.navigation.fragment.NavHostFragment a;

    public f(androidx.navigation.fragment.NavHostFragment navHostFragment) {
        this.a = navHostFragment;
    }

    public final android.os.Bundle saveState() {
        androidx.navigation.fragment.NavHostFragment navHostFragment = this.a;
        return androidx.navigation.fragment.NavHostFragment$navHostController$2.b(navHostFragment);
    }
}
