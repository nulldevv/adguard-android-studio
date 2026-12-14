package androidx.lifecycle;

/** LifecycleController.kt */
public final class LifecycleController {
    private final androidx.lifecycle.DispatchQueue dispatchQueue;
    private final androidx.lifecycle.Lifecycle lifecycle;
    private final androidx.lifecycle.Lifecycle$State minState;
    private final androidx.lifecycle.LifecycleEventObserver observer;

    public LifecycleController(androidx.lifecycle.Lifecycle lifecycle, androidx.lifecycle.Lifecycle$State minState, androidx.lifecycle.DispatchQueue dispatchQueue, X7.n0 parentJob) {
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) minState, "minState");
        kotlin.jvm.internal.p.f((Object) dispatchQueue, "dispatchQueue");
        kotlin.jvm.internal.p.f((Object) parentJob, "parentJob");
        this.lifecycle = lifecycle;
        this.minState = minState;
        this.dispatchQueue = dispatchQueue;
        androidx.lifecycle.d item = new androidx.lifecycle.d(this, parentJob);
        this.observer = item;
        androidx.lifecycle.Lifecycle$State state = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        if (state != state2) {
            lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) item);
            return;
        }
        X7.n0$a.a(parentJob, (java.util.concurrent.CancellationException) null, 1, (Object) null);
        this.finish();
    }

    public static void a(androidx.lifecycle.LifecycleController lifecycleController, X7.n0 item, androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.LifecycleController.observer$lambda$0(lifecycleController, item, lifecycleOwner, event);
    }

    private final void handleDestroy(X7.n0 item) {
        X7.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
        this.finish();
    }

    private static final void observer$lambda$0(androidx.lifecycle.LifecycleController lifecycleController, X7.n0 item, androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) lifecycleController, "this$0");
        kotlin.jvm.internal.p.f((Object) item, "$parentJob");
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) event, "<anonymous parameter 1>");
        androidx.lifecycle.Lifecycle lifecycle = source.getLifecycle();
        androidx.lifecycle.Lifecycle$State state = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        if (state != state2) {
            androidx.lifecycle.Lifecycle lifecycle2 = source.getLifecycle();
            androidx.lifecycle.Lifecycle$State state3 = lifecycle2.getCurrentState();
            androidx.lifecycle.Lifecycle$State state4 = lifecycleController.minState;
            int value = ((Enum) state3).compareTo((Enum) state4);
            if (value >= 0) {
                androidx.lifecycle.DispatchQueue dispatchQueue = lifecycleController.dispatchQueue;
                dispatchQueue.resume();
                return;
            }
            androidx.lifecycle.DispatchQueue dispatchQueue2 = lifecycleController.dispatchQueue;
            dispatchQueue2.pause();
            return;
        }
        X7.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
        lifecycleController.finish();
    }

    public final void finish() {
        androidx.lifecycle.Lifecycle lifecycle2 = this.lifecycle;
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = this.observer;
        lifecycle2.removeObserver((androidx.lifecycle.LifecycleObserver) lifecycleEventObserver);
        androidx.lifecycle.DispatchQueue dispatchQueue2 = this.dispatchQueue;
        dispatchQueue2.finish();
    }
}
