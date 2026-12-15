package lowered.androidx.core.location;

/** LocationManagerCompat.java (androidx.core.location.LocationManagerCompat$Api19Impl) */
public final class LocationManagerCompat$Api19Impl {
    /** Ljava/lang/Class; */
    public static Object sLocationRequestClass;
    /** Ljava/lang/reflect/Method; */
    public static Object sRequestLocationUpdatesLooperMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** tryRequestLocationUpdates(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/location/LocationRequestCompat;Landroidx/core/location/LocationListenerCompat;Landroid/os/Looper;)Z */
    public static int tryRequestLocationUpdates(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    try {
                        o0 = "android.location.LocationRequest";
                        o0 = api.java.lang.Class.forName(o0);
                        api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod;
                        i1 = 1;
                        if (o0 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = api.android.location.LocationManager.class;
                        o2 = "requestLocationUpdates";
                        o3 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass;
                        o4 = api.android.location.LocationListener.class;
                        o5 = api.android.os.Looper.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o3);
                        api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.androidx.core.location.LocationRequestCompat) arg3).toLocationRequest(arg2);
                        if (arg2 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg3 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4, (api.java.lang.Object) arg5};
                        ((api.java.lang.reflect.Method) arg3).invoke(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return i1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** tryRequestLocationUpdates(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/location/LocationRequestCompat;Landroidx/core/location/LocationManagerCompat$LocationListenerTransport;)Z */
    public static int tryRequestLocationUpdates$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 1:
                    try {
                        o0 = "android.location.LocationRequest";
                        o0 = api.java.lang.Class.forName(o0);
                        api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod;
                        i1 = 1;
                        if (o0 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o0 = api.android.location.LocationManager.class;
                        o2 = "requestLocationUpdates";
                        o3 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sLocationRequestClass;
                        o4 = api.android.location.LocationListener.class;
                        o5 = api.android.os.Looper.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o3);
                        api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.androidx.core.location.LocationRequestCompat) arg3).toLocationRequest(arg2);
                        if (arg2 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        arg3 = api.androidx.core.location.LocationManagerCompat.sLocationListeners;
                        bridge.Runtime.lock(arg3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.sRequestLocationUpdatesLooperMethod;
                        o2 = api.android.os.Looper.getMainLooper();
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4, (api.java.lang.Object) o2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        api.androidx.core.location.LocationManagerCompat.registerLocationListenerTransport(arg1, arg4);
                        bridge.Runtime.unlock(arg3);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }
}
