package androidx.lifecycle;

/** DefaultLifecycleObserverAdapter.kt */
public final class DefaultLifecycleObserverAdapter implements androidx.lifecycle.LifecycleEventObserver {
    private final androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver;
    private final androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver;

    public DefaultLifecycleObserverAdapter(androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver, androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver) {
        kotlin.jvm.internal.p.f((Object) defaultLifecycleObserver, "defaultLifecycleObserver");
        this.defaultLifecycleObserver = defaultLifecycleObserver;
        this.lifecycleEventObserver = lifecycleEventObserver;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) event, "event");
        int[] array = androidx.lifecycle.DefaultLifecycleObserverAdapter$WhenMappings.$EnumSwitchMapping$0;
        int value = ((Enum) event).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver2 = this.defaultLifecycleObserver;
                defaultLifecycleObserver2.onCreate(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver2 = this.lifecycleEventObserver;
                if (lifecycleEventObserver2 == null) {
                    return;
                }
                lifecycleEventObserver2.onStateChanged(source, event);
                return;
            }
            case 2:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver3 = this.defaultLifecycleObserver;
                defaultLifecycleObserver3.onStart(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver3 = this.lifecycleEventObserver;
                if (lifecycleEventObserver3 == null) {
                    return;
                }
                lifecycleEventObserver3.onStateChanged(source, event);
                return;
            }
            case 3:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver4 = this.defaultLifecycleObserver;
                defaultLifecycleObserver4.onResume(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver4 = this.lifecycleEventObserver;
                if (lifecycleEventObserver4 == null) {
                    return;
                }
                lifecycleEventObserver4.onStateChanged(source, event);
                return;
            }
            case 4:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver5 = this.defaultLifecycleObserver;
                defaultLifecycleObserver5.onPause(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver5 = this.lifecycleEventObserver;
                if (lifecycleEventObserver5 == null) {
                    return;
                }
                lifecycleEventObserver5.onStateChanged(source, event);
                return;
            }
            case 5:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver6 = this.defaultLifecycleObserver;
                defaultLifecycleObserver6.onStop(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver6 = this.lifecycleEventObserver;
                if (lifecycleEventObserver6 == null) {
                    return;
                }
                lifecycleEventObserver6.onStateChanged(source, event);
                return;
            }
            case 6:
            {
                androidx.lifecycle.DefaultLifecycleObserver defaultLifecycleObserver7 = this.defaultLifecycleObserver;
                defaultLifecycleObserver7.onDestroy(source);
                androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver7 = this.lifecycleEventObserver;
                if (lifecycleEventObserver7 == null) {
                    return;
                }
                lifecycleEventObserver7.onStateChanged(source, event);
                return;
            }
            case 7:
            {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ON_ANY must not been send by anybody");
                throw illegalArgumentException;
            }
        }
        androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver8 = this.lifecycleEventObserver;
        if (lifecycleEventObserver8 == null) {
            return;
        }
        lifecycleEventObserver8.onStateChanged(source, event);
    }
}
