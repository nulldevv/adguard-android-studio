package androidx.lifecycle;

/** LegacySavedStateHandleController.kt */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.lifecycle.Lifecycle $lifecycle;
    final androidx.savedstate.SavedStateRegistry $registry;

    public LegacySavedStateHandleController$tryToAddRecreator$1(androidx.lifecycle.Lifecycle lifecycle, androidx.savedstate.SavedStateRegistry savedStateRegistry) {
        this.$lifecycle = lifecycle;
        this.$registry = savedStateRegistry;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_START;
        if (event != event2) {
            return;
        }
        androidx.lifecycle.Lifecycle lifecycle = this.$lifecycle;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        androidx.savedstate.SavedStateRegistry savedStateRegistry = this.$registry;
        Class type = androidx.lifecycle.LegacySavedStateHandleController$OnRecreation.class;
        savedStateRegistry.runOnNextRecreation(type);
    }
}
