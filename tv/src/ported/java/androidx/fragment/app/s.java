package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class s implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.fragment.app.FragmentManager a;

    public s(androidx.fragment.app.FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public final android.os.Bundle saveState() {
        androidx.fragment.app.FragmentManager fragmentManager = this.a;
        return androidx.fragment.app.FragmentManager.b(fragmentManager);
    }
}
