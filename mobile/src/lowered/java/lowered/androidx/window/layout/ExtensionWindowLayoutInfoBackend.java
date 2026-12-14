package lowered.androidx.window.layout;

/** androidx.window.layout.ExtensionWindowLayoutInfoBackend */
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
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "component";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component = arg1;
        arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity = arg1;
        return;
    }

    /** registerLayoutChangeCallback(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void registerLayoutChangeCallback(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "executor";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = "callback";
                    api.kotlin.jvm.internal.p.g(arg3, arg2);
                    arg2 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock;
                    ((api.java.util.concurrent.locks.Lock) arg2).lock();
                case 1:
                    try {
                        o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners;
                        o0 = ((api.java.util.Map) o0).get(arg1);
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
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).addListener(arg3);
                        o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        ((api.java.util.Map) o0).put(arg3, arg1);
                        o0 = api.e7.E.a;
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
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).$init(arg1);
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).activityToListeners;
                        ((api.java.util.Map) o1).put(arg1, o0);
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        ((api.java.util.Map) o1).put(arg3, arg1);
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o0).addListener(arg3);
                        arg3 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component;
                        ((api.androidx.window.extensions.layout.WindowLayoutComponent) arg3).addWindowLayoutInfoListener(arg1, o0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) arg2).unlock();
                    return;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) arg2).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterLayoutChangeCallback(Landroidx/core/util/Consumer;)V */
    public static void unregisterLayoutChangeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).extensionWindowBackendLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).listenerToActivity;
                        o1 = ((api.java.util.Map) o1).get(arg1);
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
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o1).removeListener(arg1);
                        iA1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) o1).isEmpty();
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) self).component;
                        ((api.androidx.window.extensions.layout.WindowLayoutComponent) arg1).removeWindowLayoutInfoListener(o1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 12:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }
}
