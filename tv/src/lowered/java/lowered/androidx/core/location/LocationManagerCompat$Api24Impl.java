package lowered.androidx.core.location;

/** LocationManagerCompat.java (androidx.core.location.LocationManagerCompat$Api24Impl) */
public final class LocationManagerCompat$Api24Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** registerGnssMeasurementsCallback(Landroid/location/LocationManager;Landroid/location/GnssMeasurementsEvent$Callback;)Z */
    public static int registerGnssMeasurementsCallback(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.LocationManager) arg1).registerGnssMeasurementsCallback(arg2);
        return iA0;
    }

    /** registerGnssMeasurementsCallback(Landroid/location/LocationManager;Landroid/location/GnssMeasurementsEvent$Callback;Landroid/os/Handler;)Z */
    public static int registerGnssMeasurementsCallback$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.LocationManager) arg1).registerGnssMeasurementsCallback(arg2, arg3);
        return iA0;
    }

    /** registerGnssStatusCallback(Landroid/location/LocationManager;Landroid/os/Handler;Ljava/util/concurrent/Executor;Landroidx/core/location/GnssStatusCompat$Callback;)Z */
    public static int registerGnssStatusCallback(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    api.androidx.core.util.Preconditions.checkArgument(i2);
                    o2 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssStatusListeners;
                    bridge.Runtime.lock(o2);
                case 4:
                    try {
                        o3 = ((api.androidx.collection.SimpleArrayMap) o2).get(arg4);
                        o3 = bridge.Runtime.cast(o3, api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.class);
                        if (o3 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.$allocate();
                        ((api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport) o3).$init(arg4);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport) o3).unregister();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport) o3).register(arg3);
                        iA0 = ((api.android.location.LocationManager) arg1).registerGnssStatusCallback(o3, arg2);
                        if (iA0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) o2).put(arg4, o3);
                        bridge.Runtime.unlock(o2);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o2);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterGnssMeasurementsCallback(Landroid/location/LocationManager;Landroid/location/GnssMeasurementsEvent$Callback;)V */
    public static void unregisterGnssMeasurementsCallback(Object arg1, Object arg2) throws Throwable {
        ((api.android.location.LocationManager) arg1).unregisterGnssMeasurementsCallback(arg2);
        return;
    }

    /** unregisterGnssStatusCallback(Landroid/location/LocationManager;Ljava/lang/Object;)V */
    public static void unregisterGnssStatusCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.class);
                    ((api.androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport) o0).unregister();
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.android.location.GnssStatus$Callback.class);
                    ((api.android.location.LocationManager) arg1).unregisterGnssStatusCallback(arg2);
                    return;
            }
        }
    }
}
