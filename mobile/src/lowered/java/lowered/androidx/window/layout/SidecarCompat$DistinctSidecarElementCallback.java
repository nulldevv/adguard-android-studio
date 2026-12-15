package lowered.androidx.window.layout;

/** SidecarCompat.kt (androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) */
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
    public static void initialize(Object self, Object sidecarAdapter, Object callbackInterface) throws Throwable {
        Object o0 = null;
        o0 = "sidecarAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(sidecarAdapter, o0);
        o0 = "callbackInterface";
        api.kotlin.jvm.internal.Intrinsics.g(callbackInterface, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter = sidecarAdapter;
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface = callbackInterface;
        sidecarAdapter = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) sidecarAdapter).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock = sidecarAdapter;
        sidecarAdapter = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) sidecarAdapter).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).mActivityWindowLayoutInfo = sidecarAdapter;
        return;
    }

    /** onDeviceStateChanged(Landroidx/window/sidecar/SidecarDeviceState;)V */
    public static void onDeviceStateChanged(Object self, Object newDeviceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newDeviceState";
                    api.kotlin.jvm.internal.Intrinsics.g(newDeviceState, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter;
                        o2 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lastDeviceState;
                        i1 = ((api.androidx.window.layout.SidecarAdapter) o1).isEqualSidecarDeviceState(o2, newDeviceState);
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
                        ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lastDeviceState = newDeviceState;
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface;
                        ((api.androidx.window.sidecar.SidecarInterface$SidecarCallback) o1).onDeviceStateChanged(newDeviceState);
                        newDeviceState = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 6:
                    newDeviceState = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) newDeviceState;
            }
        }
    }

    /** onWindowLayoutChanged(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V */
    public static void onWindowLayoutChanged(Object self, Object token, Object newLayout) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "token";
                    api.kotlin.jvm.internal.Intrinsics.g(token, o0);
                    o0 = "newLayout";
                    api.kotlin.jvm.internal.Intrinsics.g(newLayout, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).mActivityWindowLayoutInfo;
                        o1 = ((api.java.util.WeakHashMap) o1).get(token);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.sidecar.SidecarWindowLayoutInfo.class);
                        o2 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).sidecarAdapter;
                        i1 = ((api.androidx.window.layout.SidecarAdapter) o2).isEqualSidecarWindowLayoutInfo(o1, newLayout);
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
                        o1 = ((api.java.util.WeakHashMap) o1).put(token, newLayout);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.sidecar.SidecarWindowLayoutInfo.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) self).callbackInterface;
                    ((api.androidx.window.sidecar.SidecarInterface$SidecarCallback) o0).onWindowLayoutChanged(token, newLayout);
                    return;
                case 6:
                    token = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) token;
            }
        }
    }
}
