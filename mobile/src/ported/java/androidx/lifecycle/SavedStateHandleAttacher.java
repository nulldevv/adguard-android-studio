package androidx.lifecycle;

/** SavedStateHandleSupport.kt */
public final class SavedStateHandleAttacher implements androidx.lifecycle.LifecycleEventObserver {
    private final androidx.lifecycle.SavedStateHandlesProvider provider;

    public SavedStateHandleAttacher(androidx.lifecycle.SavedStateHandlesProvider provider) {
        kotlin.jvm.internal.p.g((Object) provider, "provider");
        this.provider = provider;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        if (event != event2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Next event must be ON_CREATE, it was ");
            stringBuilder.append((Object) event);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text2);
            throw illegalStateException;
        }
        androidx.lifecycle.Lifecycle lifecycle = source.getLifecycle();
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        androidx.lifecycle.SavedStateHandlesProvider savedStateHandlesProvider = this.provider;
        savedStateHandlesProvider.performRestore();
    }
}
