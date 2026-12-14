package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class h implements androidx.savedstate.SavedStateRegistry$SavedStateProvider {
    public final androidx.lifecycle.SavedStateHandle a;

    public h(androidx.lifecycle.SavedStateHandle savedStateHandle) {
        this.a = savedStateHandle;
    }

    public final android.os.Bundle saveState() {
        androidx.lifecycle.SavedStateHandle savedStateHandle = this.a;
        return androidx.lifecycle.SavedStateHandle.a(savedStateHandle);
    }
}
