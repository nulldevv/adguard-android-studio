package androidx.core.app;

/** ActivityRecreator.java */
class ActivityRecreator$1 implements Runnable {
    final androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks val$callbacks;
    final Object val$token;

    public ActivityRecreator$1(androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks lifecycleCheckCallbacks, Object object) {
        this.val$callbacks = lifecycleCheckCallbacks;
        this.val$token = object;
    }

    public void run() {
        androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks lifecycleCheckCallbacks = this.val$callbacks;
        Object object = this.val$token;
        lifecycleCheckCallbacks.currentlyRecreatingToken = object;
    }
}
