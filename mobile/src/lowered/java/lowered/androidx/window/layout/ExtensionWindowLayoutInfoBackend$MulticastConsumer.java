package lowered.androidx.window.layout;

/** androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer */
public final class ExtensionWindowLayoutInfoBackend$MulticastConsumer {
    /** Landroid/app/Activity; */
    public Object activity;
    /** Landroidx/window/layout/WindowLayoutInfo; */
    public Object lastKnownValue;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object multicastConsumerLock;
    /** Ljava/util/Set; */
    public Object registeredListeners;

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).activity = arg1;
        arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).multicastConsumerLock = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).registeredListeners = arg1;
        return;
    }

    /** accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).multicastConsumerLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter.INSTANCE;
                        o2 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).activity;
                        arg1 = ((api.androidx.window.layout.ExtensionsWindowLayoutInfoAdapter) o1).translate$window_release(o2, arg1);
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).lastKnownValue = arg1;
                        arg1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).registeredListeners;
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                        o2 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).lastKnownValue;
                        ((api.androidx.core.util.Consumer) o1).accept(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 7:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** accept(Ljava/lang/Object;)V */
    public static void accept$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.window.extensions.layout.WindowLayoutInfo.class);
        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).accept(arg1);
        return;
    }

    /** addListener(Landroidx/core/util/Consumer;)V */
    public static void addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).multicastConsumerLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).lastKnownValue;
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.core.util.Consumer) arg1).accept(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).registeredListeners;
                        ((api.java.util.Set) o1).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 6:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).registeredListeners;
        i0 = ((api.java.util.Set) o0).isEmpty();
        return i0;
    }

    /** removeListener(Landroidx/core/util/Consumer;)V */
    public static void removeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).multicastConsumerLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend$MulticastConsumer) self).registeredListeners;
                        ((api.java.util.Set) o1).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }
}
