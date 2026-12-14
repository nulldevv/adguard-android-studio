package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class j implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.fragment.app.FragmentActivity a;

    public j(androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final android.os.Bundle saveState() {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.a;
        return androidx.fragment.app.FragmentActivity.o(fragmentActivity);
    }
}
