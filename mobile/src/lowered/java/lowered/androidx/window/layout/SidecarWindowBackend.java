package lowered.androidx.window.layout;

/** SidecarWindowBackend.kt (androidx.window.layout.SidecarWindowBackend) */
public final class SidecarWindowBackend {
    /** Landroidx/window/layout/SidecarWindowBackend$Companion; */
    public static Object Companion;
    public static final boolean DEBUG = false;
    public static final String TAG = "WindowServer";
    /** Landroidx/window/layout/SidecarWindowBackend; */
    public static volatile Object globalInstance;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object globalLock;
    /** Landroidx/window/layout/ExtensionInterfaceCompat; */
    public Object windowExtension;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object windowLayoutChangeCallbacks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.layout.SidecarWindowBackend$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.layout.SidecarWindowBackend$Companion) o0).$init(o1);
        api.androidx.window.layout.SidecarWindowBackend.Companion = o0;
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        api.androidx.window.layout.SidecarWindowBackend.globalLock = o0;
        return;
    }

    /** <init>(Landroidx/window/layout/ExtensionInterfaceCompat;)V */
    public static void initialize(Object self, Object windowExtension) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.window.layout.SidecarWindowBackend) self).windowExtension = windowExtension;
                    windowExtension = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) windowExtension).$init();
                    ((api.androidx.window.layout.SidecarWindowBackend) self).windowLayoutChangeCallbacks = windowExtension;
                    windowExtension = ((api.androidx.window.layout.SidecarWindowBackend) self).windowExtension;
                    if (windowExtension != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.window.layout.SidecarWindowBackend$ExtensionListenerImpl.$allocate();
                    ((api.androidx.window.layout.SidecarWindowBackend$ExtensionListenerImpl) o0).$init(self);
                    ((api.androidx.window.layout.ExtensionInterfaceCompat) windowExtension).setExtensionCallback(o0);
                case 3:
                    return;
            }
        }
    }

    /** access$getGlobalInstance$cp()Landroidx/window/layout/SidecarWindowBackend; */
    public static Object access$getGlobalInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SidecarWindowBackend.globalInstance;
        return o0;
    }

    /** access$getGlobalLock$cp()Ljava/util/concurrent/locks/ReentrantLock; */
    public static Object access$getGlobalLock$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SidecarWindowBackend.globalLock;
        return o0;
    }

    /** access$setGlobalInstance$cp(Landroidx/window/layout/SidecarWindowBackend;)V */
    public static void access$setGlobalInstance$cp(Object arg1) throws Throwable {
        api.androidx.window.layout.SidecarWindowBackend.globalInstance = arg1;
        return;
    }

    /** callbackRemovedForActivity(Landroid/app/Activity;)V */
    public static void callbackRemovedForActivity(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend) self).windowLayoutChangeCallbacks;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                    o1 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o1).getActivity();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, activity);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend) self).windowExtension;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.androidx.window.layout.ExtensionInterfaceCompat) o0).onWindowLayoutChangeListenerRemoved(activity);
                case 10:
                    return;
            }
        }
    }

    /** getWindowLayoutChangeCallbacks$annotations()V */
    public static void getWindowLayoutChangeCallbacks$annotations() throws Throwable {
        return;
    }

    /** isActivityRegistered(Landroid/app/Activity;)Z */
    public static int isActivityRegistered(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend) self).windowLayoutChangeCallbacks;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                    o1 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o1).getActivity();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, activity);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** getWindowExtension()Landroidx/window/layout/ExtensionInterfaceCompat; */
    public static Object getWindowExtension(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend) self).windowExtension;
        return o0;
    }

    /** getWindowLayoutChangeCallbacks()Ljava/util/concurrent/CopyOnWriteArrayList; */
    public static Object getWindowLayoutChangeCallbacks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend) self).windowLayoutChangeCallbacks;
        return o0;
    }

    /** registerLayoutChangeCallback(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void registerLayoutChangeCallback(Object self, Object activity, Object executor, Object callback) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
                    o0 = api.androidx.window.layout.SidecarWindowBackend.globalLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowExtension();
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        activity = api.androidx.window.layout.WindowLayoutInfo.$allocate();
                        executor = api.f7.q.m();
                        ((api.androidx.window.layout.WindowLayoutInfo) activity).$init(executor);
                        ((api.androidx.core.util.Consumer) callback).accept(activity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 4:
                    activity = caughtError;
                    block = 19; continue;
                case 5:
                    try {
                        i2 = ((api.androidx.window.layout.SidecarWindowBackend) self).isActivityRegistered(activity);
                        o3 = api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.$allocate();
                        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o3).$init(activity, executor, callback);
                        executor = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowLayoutChangeCallbacks();
                        ((api.java.util.concurrent.CopyOnWriteArrayList) executor).add(o3);
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.window.layout.ExtensionInterfaceCompat) o1).onWindowLayoutChangeListenerAdded(activity);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        executor = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowLayoutChangeCallbacks();
                        executor = ((api.java.lang.Iterable) executor).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        iA3 = ((api.java.util.Iterator) executor).hasNext();
                        i1 = 0;
                        o1 = null;
                        if (iA3 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        callback = ((api.java.util.Iterator) executor).next();
                        o2 = callback;
                        o2 = bridge.Runtime.cast(o2, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                        o2 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o2).getActivity();
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(activity, o2);
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        callback = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        callback = bridge.Runtime.cast(callback, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                        if (callback != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) callback).getLastInfo();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        if (o1 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o3).accept(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        activity = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 19:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) activity;
            }
        }
    }

    /** setWindowExtension(Landroidx/window/layout/ExtensionInterfaceCompat;)V */
    public static void setWindowExtension(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.layout.SidecarWindowBackend) self).windowExtension = arg1;
        return;
    }

    /** unregisterLayoutChangeCallback(Landroidx/core/util/Consumer;)V */
    public static void unregisterLayoutChangeCallback(Object self, Object callback) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
                    o0 = api.androidx.window.layout.SidecarWindowBackend.globalLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowExtension();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        o2 = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowLayoutChangeCallbacks();
                        o2 = ((api.java.util.concurrent.CopyOnWriteArrayList) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                        o4 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o3).getCallback();
                        if (o4 != callback) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o4 = "callbackWrapper";
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                        ((api.java.util.List) o1).add(o3);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        callback = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        callback = ((api.androidx.window.layout.SidecarWindowBackend) self).getWindowLayoutChangeCallbacks();
                        ((api.java.util.concurrent.CopyOnWriteArrayList) callback).removeAll(o1);
                        callback = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i1 = ((api.java.util.Iterator) callback).hasNext();
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.java.util.Iterator) callback).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                        o1 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o1).getActivity();
                        ((api.androidx.window.layout.SidecarWindowBackend) self).callbackRemovedForActivity(o1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        callback = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) callback;
            }
        }
    }
}
