package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarCompat$DistinctElementCallback */
public final class SidecarCompat$DistinctElementCallback {
    /** Ljava/util/WeakHashMap; */
    public Object activityWindowLayoutInfo;
    /** Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface; */
    public Object callbackInterface;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;

    /** <init>(Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "callbackInterface";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).callbackInterface = arg1;
        arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).lock = arg1;
        arg1 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).activityWindowLayoutInfo = arg1;
        return;
    }

    /** onWindowLayoutChanged(Landroid/app/Activity;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void onWindowLayoutChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "newLayout";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).activityWindowLayoutInfo;
                        o1 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.WindowLayoutInfo.class);
                        i1 = api.kotlin.jvm.internal.p.a(arg2, o1);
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
                        o1 = ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).activityWindowLayoutInfo;
                        o1 = ((api.java.util.WeakHashMap) o1).put(arg1, arg2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.WindowLayoutInfo.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) self).callbackInterface;
                    ((api.androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface) o0).onWindowLayoutChanged(arg1, arg2);
                    return;
                case 6:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }
}
