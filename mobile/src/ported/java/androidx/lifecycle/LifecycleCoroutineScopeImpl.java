package androidx.lifecycle;

/** Lifecycle.kt */
public final class LifecycleCoroutineScopeImpl extends androidx.lifecycle.LifecycleCoroutineScope implements androidx.lifecycle.LifecycleEventObserver {
    private final j7.g coroutineContext;
    private final androidx.lifecycle.Lifecycle lifecycle;

    public LifecycleCoroutineScopeImpl(androidx.lifecycle.Lifecycle lifecycle, j7.g coroutineContext) {
        super();
        kotlin.jvm.internal.p.g((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.g((Object) coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        androidx.lifecycle.Lifecycle lifecycle2 = this.getLifecycle$lifecycle_common();
        androidx.lifecycle.Lifecycle$State state = lifecycle2.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        if (state != state2) {
            return;
        }
        j7.g item = this.getCoroutineContext();
        P8.r0.d(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }

    public j7.g getCoroutineContext() {
        return this.coroutineContext;
    }

    public androidx.lifecycle.Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle lifecycle = this.getLifecycle$lifecycle_common();
        androidx.lifecycle.Lifecycle$State state = lifecycle.getCurrentState();
        androidx.lifecycle.Lifecycle$State state2 = androidx.lifecycle.Lifecycle$State.DESTROYED;
        int value = ((Enum) state).compareTo((Enum) state2);
        if (value > 0) {
            return;
        }
        androidx.lifecycle.Lifecycle lifecycle2 = this.getLifecycle$lifecycle_common();
        lifecycle2.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        j7.g item = this.getCoroutineContext();
        P8.r0.d(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }

    public final void register() {
        P8.x0 item = P8.T.c();
        P8.x0 item2 = item.N();
        androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1 item3 = new androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1(this, (j7.d) null);
        P8.g.b((P8.G) this, (j7.g) item2, (P8.I) null, (kotlin.jvm.functions.Function2) item3, 2, (Object) null);
    }
}
