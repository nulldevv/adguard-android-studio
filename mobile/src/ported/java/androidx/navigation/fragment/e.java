package androidx.navigation.fragment;

/** R8$$SyntheticClass */
public final class e implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.navigation.NavHostController a;

    public e(androidx.navigation.NavHostController navHostController) {
        this.a = navHostController;
    }

    public final android.os.Bundle saveState() {
        androidx.navigation.NavHostController navHostController = this.a;
        return androidx.navigation.fragment.NavHostFragment$navHostController$2.a(navHostController);
    }
}
