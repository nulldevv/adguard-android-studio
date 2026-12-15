package lowered.androidx.window.layout;

/** ExtensionWindowLayoutInfoBackend.kt (androidx.window.layout.ExtensionWindowLayoutInfoBackend) */
public final class ExtensionWindowLayoutInfoBackend {
    /** Ljava/util/Map; */
    public Object activityToListeners;
    /** Landroidx/window/extensions/layout/WindowLayoutComponent; */
    public Object component;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object extensionWindowBackendLock;
    /** Ljava/util/Map; */
    public Object listenerToActivity;

    /** <init>(Landroidx/window/extensions/layout/WindowLayoutComponent;)V */
    public static void initialize(Object self, Object component) throws Throwable {
        Object o0 = null;
        o0 = "component";
        api.kotlin.jvm.internal.Intrinsics.g(component, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component = component;
        component = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) component).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock = component;
        component = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) component).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners = component;
        component = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) component).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity = component;
        return;
    }

    /** registerLayoutChangeCallback(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void registerLayoutChangeCallback(Object self, Object activity, Object executor, Object callback) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
                    executor = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, executor);
                    executor = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock;
                    ((api.java.util.concurrent.locks.Lock) executor).lock();
                case 1:
                    try {
                        o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners;
                        o0 = ((api.java.util.Map) o0).get(activity);
                        o0 = bridge.Runtime.cast(o0, api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer.class);
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).addListener(callback);
                        o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        ((api.java.util.Map) o0).put(callback, activity);
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (o0 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer.$allocate();
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).$init(activity);
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners;
                        ((api.java.util.Map) o1).put(activity, o0);
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        ((api.java.util.Map) o1).put(callback, activity);
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).addListener(callback);
                        callback = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component;
                        ((api.androidx.window.extensions.layout.WindowLayoutComponent) callback).addWindowLayoutInfoListener(activity, o0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        activity = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        activity = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) executor).unlock();
                    return;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) executor).unlock();
                    throw (Throwable) activity;
            }
        }
    }

    /** unregisterLayoutChangeCallback(Landroidx/core/util/Consumer;)V */
    public static void unregisterLayoutChangeCallback(Object self, Object callback) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
                    o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        o1 = ((api.java.util.Map) o1).get(callback);
                        o1 = bridge.Runtime.cast(o1, api.android.app.Activity.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 4:
                    try {
                        o2 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners;
                        o1 = ((api.java.util.Map) o2).get(o1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 7:
                    try {
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o1).removeListener(callback);
                        iA1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o1).isEmpty();
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        callback = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component;
                        ((api.androidx.window.extensions.layout.WindowLayoutComponent) callback).removeWindowLayoutInfoListener(o1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        callback = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        callback = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 12:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) callback;
            }
        }
    }
}
