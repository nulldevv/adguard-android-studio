package androidx.lifecycle;

/** SavedStateHandleController.kt */
public final class SavedStateHandleController implements androidx.lifecycle.LifecycleEventObserver {
    private final androidx.lifecycle.SavedStateHandle handle;
    private boolean isAttached;
    private final String key;

    public SavedStateHandleController(String key, androidx.lifecycle.SavedStateHandle handle) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) handle, "handle");
        this.key = key;
        this.handle = handle;
    }

    public final void attachToLifecycle(androidx.savedstate.SavedStateRegistry registry, androidx.lifecycle.Lifecycle lifecycle) {
        kotlin.jvm.internal.p.g((Object) registry, "registry");
        kotlin.jvm.internal.p.g((Object) lifecycle, "lifecycle");
        boolean flag = this.isAttached;
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            String text = "Already attached to lifecycleOwner".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        this.isAttached = true;
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) this);
        String text2 = this.key;
        androidx.lifecycle.SavedStateHandle savedStateHandle = this.handle;
        androidx.savedstate.SavedStateRegistry$SavedStateProvider savedStateProvider = savedStateHandle.savedStateProvider();
        registry.registerSavedStateProvider(text2, savedStateProvider);
    }

    public final androidx.lifecycle.SavedStateHandle getHandle() {
        return this.handle;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        if (event != event2) {
            return;
        }
        this.isAttached = false;
        androidx.lifecycle.Lifecycle lifecycle = source.getLifecycle();
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
    }
}
