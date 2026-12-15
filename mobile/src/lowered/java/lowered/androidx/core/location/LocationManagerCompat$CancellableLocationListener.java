package lowered.androidx.core.location;

/** LocationManagerCompat.java (androidx.core.location.LocationManagerCompat$CancellableLocationListener) */
public final class LocationManagerCompat$CancellableLocationListener {
    /** Landroidx/core/util/Consumer; */
    public Object mConsumer;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** Landroid/location/LocationManager; */
    public Object mLocationManager;
    /** Landroid/os/Handler; */
    public Object mTimeoutHandler;
    /** Ljava/lang/Runnable; */
    public Object mTimeoutRunnable;
    public boolean mTriggered;

    /** <init>(Landroid/location/LocationManager;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mLocationManager = arg1;
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mExecutor = arg2;
        arg1 = api.android.os.Handler.$allocate();
        arg2 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(arg2);
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutHandler = arg1;
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mConsumer = arg3;
        return;
    }

    /** a(Landroidx/core/location/LocationManagerCompat$CancellableLocationListener;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) arg1).lambda$startTimeout$0();
        return;
    }

    /** b(Landroidx/core/util/Consumer;Landroid/location/Location;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.location.LocationManagerCompat$CancellableLocationListener.lambda$onLocationChanged$1(arg1, arg2);
        return;
    }

    /** cleanup()V */
    public static void cleanup(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mConsumer = o0;
                    o1 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mLocationManager;
                    ((api.android.location.LocationManager) o1).removeUpdates(self);
                    o1 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutRunnable;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutHandler;
                    ((api.android.os.Handler) o2).removeCallbacks(o1);
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutRunnable = o0;
                case 2:
                    return;
            }
        }
    }

    /** lambda$onLocationChanged$1(Landroidx/core/util/Consumer;Landroid/location/Location;)V */
    public static void lambda$onLocationChanged$1(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.util.Consumer) arg1).accept(arg2);
        return;
    }

    /** lambda$startTimeout$0()V */
    public static void lambda$startTimeout$0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutRunnable = o0;
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).onLocationChanged(o0);
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTriggered;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 1;
                        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTriggered = i0;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).cleanup();
                    return;
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) o0;
            }
        }
    }

    /** onLocationChanged(Landroid/location/Location;)V */
    public static void onLocationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTriggered;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 1;
                        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTriggered = i0;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o0 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mConsumer;
                    o1 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mExecutor;
                    o2 = api.androidx.core.location.e.$allocate();
                    ((api.androidx.core.location.e) o2).$init(o0, arg1);
                    ((api.java.util.concurrent.Executor) o1).execute(o2);
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).cleanup();
                    return;
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onProviderDisabled(Ljava/lang/String;)V */
    public static void onProviderDisabled(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).onLocationChanged(arg1);
        return;
    }

    /** onProviderEnabled(Ljava/lang/String;)V */
    public static void onProviderEnabled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V */
    public static void onStatusChanged(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }

    /** startTimeout(J)V */
    public static void startTimeout(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTriggered;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.location.d.$allocate();
                        ((api.androidx.core.location.d) o0).$init(self);
                        ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutRunnable = o0;
                        o1 = ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) self).mTimeoutHandler;
                        ((api.android.os.Handler) o1).postDelayed(o0, arg1);
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) oA1;
            }
        }
    }
}
