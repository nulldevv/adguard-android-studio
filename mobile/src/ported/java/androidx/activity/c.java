package androidx.activity;

/** R8$$SyntheticClass */
public final class c implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.activity.ComponentActivity a;

    public c(androidx.activity.ComponentActivity componentActivity) {
        this.a = componentActivity;
    }

    public final android.os.Bundle saveState() {
        androidx.activity.ComponentActivity componentActivity = this.a;
        return androidx.activity.ComponentActivity.k(componentActivity);
    }
}
