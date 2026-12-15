package lowered.androidx.core.location;

/** LocationManagerCompat.java (androidx.core.location.LocationManagerCompat$Api30Impl) */
public final class LocationManagerCompat$Api30Impl {
    /** Ljava/lang/Class; */
    public static Object sLocationRequestClass;
    /** Ljava/lang/reflect/Method; */
    public static Object sRequestLocationUpdatesExecutorMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCurrentLocation(Landroid/location/LocationManager;Ljava/lang/String;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void getCurrentLocation(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        api.java.util.Objects.requireNonNull(arg5);
        o0 = api.androidx.core.location.c.$allocate();
        ((api.androidx.core.location.c) o0).$init(arg5);
        ((api.android.location.LocationManager) arg1).getCurrentLocation(arg2, arg3, arg4, o0);
        return;
    }

    /** registerGnssStatusCallback(Landroid/location/LocationManager;Landroid/os/Handler;Ljava/util/concurrent/Executor;Landroidx/core/location/GnssStatusCompat$Callback;)Z */
    public static int registerGnssStatusCallback(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssStatusListeners;
                    bridge.Runtime.lock(arg2);
                case 1:
                    try {
                        o0 = ((api.androidx.collection.SimpleArrayMap) arg2).get(arg4);
                        o0 = bridge.Runtime.cast(o0, api.androidx.core.location.LocationManagerCompat$GnssStatusTransport.class);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$GnssStatusTransport.$allocate();
                        ((api.androidx.core.location.LocationManagerCompat$GnssStatusTransport) o0).$init(arg4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA0 = ((api.android.location.LocationManager) arg1).registerGnssStatusCallback$2(arg3, o0);
                        if (iA0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) arg2).put(arg4, o0);
                        bridge.Runtime.unlock(arg2);
                        iA0 = 1;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(arg2);
                        iA0 = 0;
                        arg1 = null;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** tryRequestLocationUpdates(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/location/LocationRequestCompat;Ljava/util/concurrent/Executor;Landroidx/core/location/LocationListenerCompat;)Z */
    public static int tryRequestLocationUpdates(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 8; continue; }
                case 1:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api30Impl.sLocationRequestClass;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o0 = "android.location.LocationRequest";
                        o0 = api.java.lang.Class.forName(o0);
                        api.androidx.core.location.LocationManagerCompat$Api30Impl.sLocationRequestClass = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api30Impl.sRequestLocationUpdatesExecutorMethod;
                        i1 = 1;
                        if (o0 != null) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o0 = api.android.location.LocationManager.class;
                        o2 = "requestLocationUpdates";
                        o3 = api.androidx.core.location.LocationManagerCompat$Api30Impl.sLocationRequestClass;
                        o4 = api.java.util.concurrent.Executor.class;
                        o5 = api.android.location.LocationListener.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o3);
                        api.androidx.core.location.LocationManagerCompat$Api30Impl.sRequestLocationUpdatesExecutorMethod = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        arg2 = ((api.androidx.core.location.LocationRequestCompat) arg3).toLocationRequest(arg2);
                        if (arg2 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg3 = api.androidx.core.location.LocationManagerCompat$Api30Impl.sRequestLocationUpdatesExecutorMethod;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4, (api.java.lang.Object) arg5};
                        ((api.java.lang.reflect.Method) arg3).invoke(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return i1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }
}
