package androidx.savedstate;

/** R8$$SyntheticClass */
public final class a implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.savedstate.SavedStateRegistry e;

    public a(androidx.savedstate.SavedStateRegistry savedStateRegistry) {
        this.e = savedStateRegistry;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.savedstate.SavedStateRegistry savedStateRegistry = this.e;
        androidx.savedstate.SavedStateRegistry.a(savedStateRegistry, lifecycleOwner, event);
    }
}
