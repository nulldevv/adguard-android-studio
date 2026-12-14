package androidx.core.app;

/** ActivityRecreator.java */
class ActivityRecreator$2 implements Runnable {
    final android.app.Application val$application;
    final androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks val$callbacks;

    public ActivityRecreator$2(android.app.Application application, androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks lifecycleCheckCallbacks) {
        this.val$application = application;
        this.val$callbacks = lifecycleCheckCallbacks;
    }

    public void run() {
        android.app.Application application = this.val$application;
        androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks lifecycleCheckCallbacks = this.val$callbacks;
        application.unregisterActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) lifecycleCheckCallbacks);
    }
}
