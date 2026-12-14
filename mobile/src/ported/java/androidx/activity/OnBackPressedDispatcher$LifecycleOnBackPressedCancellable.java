package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements androidx.lifecycle.LifecycleEventObserver, androidx.activity.Cancellable {
    private androidx.activity.Cancellable currentCancellable;
    private final androidx.lifecycle.Lifecycle lifecycle;
    private final androidx.activity.OnBackPressedCallback onBackPressedCallback;
    final androidx.activity.OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.Lifecycle lifecycle, androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "onBackPressedCallback");
        this.this$0 = onBackPressedDispatcher;
        this.lifecycle = lifecycle;
        this.onBackPressedCallback = onBackPressedCallback;
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) this);
    }

    public void cancel() {
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        lifecycle2.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        androidx.activity.OnBackPressedCallback onBackPressedCallback2 = this.onBackPressedCallback;
        onBackPressedCallback2.removeCancellable((androidx.activity.Cancellable) this);
        androidx.activity.Cancellable cancellable = this.currentCancellable;
        if (cancellable == null) {
            this.currentCancellable = null;
            return;
        }
        cancellable.cancel();
        this.currentCancellable = null;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_START;
        if (event != event2) {
            androidx.lifecycle.Lifecycle$Event event3 = androidx.lifecycle.Lifecycle$Event.ON_STOP;
            if (event != event3) {
                androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                if (event != event4) {
                    return;
                }
                this.cancel();
                return;
            }
            androidx.activity.Cancellable cancellable = this.currentCancellable;
            if (cancellable == null) {
                return;
            }
            cancellable.cancel();
            return;
        }
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
        androidx.activity.OnBackPressedCallback onBackPressedCallback2 = this.onBackPressedCallback;
        androidx.activity.Cancellable cancellable2 = onBackPressedDispatcher.addCancellableCallback$activity_release(onBackPressedCallback2);
        this.currentCancellable = cancellable2;
    }
}
