package androidx.lifecycle;

/** ServiceLifecycleDispatcher.kt */
public class ServiceLifecycleDispatcher {
    private final android.os.Handler handler;
    private androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable lastDispatchRunnable;
    private final androidx.lifecycle.LifecycleRegistry registry;

    public ServiceLifecycleDispatcher(androidx.lifecycle.LifecycleOwner provider) {
        kotlin.jvm.internal.p.f((Object) provider, "provider");
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry = new androidx.lifecycle.LifecycleRegistry(provider);
        this.registry = lifecycleRegistry;
        android.os.Handler handler = new android.os.Handler();
        this.handler = handler;
    }

    private final void postDispatchRunnable(androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable dispatchRunnable = this.lastDispatchRunnable;
        if (dispatchRunnable == null) {
            androidx.lifecycle.LifecycleRegistry lifecycleRegistry = this.registry;
            androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable dispatchRunnable2 = new androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable(lifecycleRegistry, event);
            this.lastDispatchRunnable = dispatchRunnable2;
            android.os.Handler handler2 = this.handler;
            kotlin.jvm.internal.p.c((Object) dispatchRunnable2);
            handler2.postAtFrontOfQueue((Runnable) dispatchRunnable2);
            return;
        }
        dispatchRunnable.run();
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry2 = this.registry;
        androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable dispatchRunnable3 = new androidx.lifecycle.ServiceLifecycleDispatcher$DispatchRunnable(lifecycleRegistry2, event);
        this.lastDispatchRunnable = dispatchRunnable3;
        android.os.Handler handler3 = this.handler;
        kotlin.jvm.internal.p.c((Object) dispatchRunnable3);
        handler3.postAtFrontOfQueue((Runnable) dispatchRunnable3);
    }

    public androidx.lifecycle.Lifecycle getLifecycle() {
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry = this.registry;
        return lifecycleRegistry;
    }

    public void onServicePreSuperOnBind() {
        androidx.lifecycle.Lifecycle$Event event = androidx.lifecycle.Lifecycle$Event.ON_START;
        this.postDispatchRunnable(event);
    }

    public void onServicePreSuperOnCreate() {
        androidx.lifecycle.Lifecycle$Event event = androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        this.postDispatchRunnable(event);
    }

    public void onServicePreSuperOnDestroy() {
        androidx.lifecycle.Lifecycle$Event event = androidx.lifecycle.Lifecycle$Event.ON_STOP;
        this.postDispatchRunnable(event);
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        this.postDispatchRunnable(event2);
    }

    public void onServicePreSuperOnStart() {
        androidx.lifecycle.Lifecycle$Event event = androidx.lifecycle.Lifecycle$Event.ON_START;
        this.postDispatchRunnable(event);
    }
}
