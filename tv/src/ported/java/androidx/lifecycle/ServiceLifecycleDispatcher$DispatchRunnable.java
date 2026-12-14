package androidx.lifecycle;

/** ServiceLifecycleDispatcher.kt */
public final class ServiceLifecycleDispatcher$DispatchRunnable implements Runnable {
    private final androidx.lifecycle.Lifecycle$Event event;
    private final androidx.lifecycle.LifecycleRegistry registry;
    private boolean wasExecuted;

    public ServiceLifecycleDispatcher$DispatchRunnable(androidx.lifecycle.LifecycleRegistry registry, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) registry, "registry");
        kotlin.jvm.internal.p.f((Object) event, "event");
        this.registry = registry;
        this.event = event;
    }

    public final androidx.lifecycle.Lifecycle$Event getEvent() {
        return this.event;
    }

    public void run() {
        boolean flag = this.wasExecuted;
        if (flag) {
            return;
        }
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry = this.registry;
        androidx.lifecycle.Lifecycle$Event event2 = this.event;
        lifecycleRegistry.handleLifecycleEvent(event2);
        this.wasExecuted = true;
    }
}
