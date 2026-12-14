package androidx.lifecycle;

/** LifecycleService.kt */
public class LifecycleService extends android.app.Service implements androidx.lifecycle.LifecycleOwner {
    private final androidx.lifecycle.ServiceLifecycleDispatcher dispatcher;

    public LifecycleService() {
        super();
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = new androidx.lifecycle.ServiceLifecycleDispatcher((androidx.lifecycle.LifecycleOwner) this);
        this.dispatcher = serviceLifecycleDispatcher;
    }

    public androidx.lifecycle.Lifecycle getLifecycle() {
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        return serviceLifecycleDispatcher.getLifecycle();
    }

    public android.os.IBinder onBind(android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.onServicePreSuperOnBind();
        return null;
    }

    public void onCreate() {
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.onServicePreSuperOnCreate();
        super.onCreate();
    }

    public void onDestroy() {
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.onServicePreSuperOnDestroy();
        super.onDestroy();
    }

    public void onStart(android.content.Intent intent, int value) {
        androidx.lifecycle.ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.onServicePreSuperOnStart();
        super.onStart(intent, value);
    }

    public int onStartCommand(android.content.Intent intent, int value, int value2) {
        return super.onStartCommand(intent, value, value2);
    }
}
