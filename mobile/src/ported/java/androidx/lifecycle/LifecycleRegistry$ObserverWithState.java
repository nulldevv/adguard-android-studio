package androidx.lifecycle;

/** LifecycleRegistry.kt */
public final class LifecycleRegistry$ObserverWithState {
    private androidx.lifecycle.LifecycleEventObserver lifecycleObserver;
    private androidx.lifecycle.Lifecycle$State state;

    public LifecycleRegistry$ObserverWithState(androidx.lifecycle.LifecycleObserver lifecycleObserver, androidx.lifecycle.Lifecycle$State initialState) {
        kotlin.jvm.internal.p.g((Object) initialState, "initialState");
        kotlin.jvm.internal.p.d((Object) lifecycleObserver);
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = androidx.lifecycle.Lifecycling.lifecycleEventObserver((Object) lifecycleObserver);
        this.lifecycleObserver = lifecycleEventObserver;
        this.state = initialState;
    }

    public final void dispatchEvent(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$State state = event.getTargetState();
        androidx.lifecycle.LifecycleRegistry$Companion companion = androidx.lifecycle.LifecycleRegistry.Companion;
        androidx.lifecycle.Lifecycle$State state2 = this.state;
        androidx.lifecycle.Lifecycle$State state3 = companion.min$lifecycle_runtime_release(state2, state);
        this.state = state3;
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = this.lifecycleObserver;
        kotlin.jvm.internal.p.d((Object) lifecycleOwner);
        lifecycleEventObserver.onStateChanged(lifecycleOwner, event);
        this.state = state;
    }

    public final androidx.lifecycle.LifecycleEventObserver getLifecycleObserver() {
        return this.lifecycleObserver;
    }

    public final androidx.lifecycle.Lifecycle$State getState() {
        return this.state;
    }

    public final void setLifecycleObserver(androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver) {
        kotlin.jvm.internal.p.g((Object) lifecycleEventObserver, "<set-?>");
        this.lifecycleObserver = lifecycleEventObserver;
    }

    public final void setState(androidx.lifecycle.Lifecycle$State state) {
        kotlin.jvm.internal.p.g((Object) state, "<set-?>");
        this.state = state;
    }
}
