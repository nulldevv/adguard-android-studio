package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback */
public final class SidecarCompat$DistinctSidecarElementCallback {
    /** Landroidx/window/sidecar/SidecarInterface$SidecarCallback; */
    public Object callbackInterface;
    /** Landroidx/window/sidecar/SidecarDeviceState; */
    public Object lastDeviceState;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;
    /** Ljava/util/WeakHashMap; */
    public Object mActivityWindowLayoutInfo;
    /** Landroidx/window/layout/SidecarAdapter; */
    public Object sidecarAdapter;

    /** <init>(Landroidx/window/layout/SidecarAdapter;Landroidx/window/sidecar/SidecarInterface$SidecarCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "sidecarAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "callbackInterface";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter = arg1;
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface = arg2;
        arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock = arg1;
        arg1 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).mActivityWindowLayoutInfo = arg1;
        return;
    }

    /** onDeviceStateChanged(Landroidx/window/sidecar/SidecarDeviceState;)V */
    public static void onDeviceStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newDeviceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter;
                        o2 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lastDeviceState;
                        i1 = ((api.androidx.window.layout.SidecarAdapter) o1).isEqualSidecarDeviceState(o2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 4:
                    try {
                        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lastDeviceState = arg1;
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface;
                        ((api.androidx.window.sidecar.SidecarInterface$SidecarCallback) o1).onDeviceStateChanged(arg1);
                        arg1 = api.e7.E.a;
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

    /** onWindowLayoutChanged(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V */
    public static void onWindowLayoutChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "token";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "newLayout";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).mActivityWindowLayoutInfo;
                        o1 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.sidecar.SidecarWindowLayoutInfo.class);
                        o2 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter;
                        i1 = ((api.androidx.window.layout.SidecarAdapter) o2).isEqualSidecarWindowLayoutInfo(o1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).mActivityWindowLayoutInfo;
                        o1 = ((api.java.util.WeakHashMap) o1).put(arg1, arg2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.sidecar.SidecarWindowLayoutInfo.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface;
                    ((api.androidx.window.sidecar.SidecarInterface$SidecarCallback) o0).onWindowLayoutChanged(arg1, arg2);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
