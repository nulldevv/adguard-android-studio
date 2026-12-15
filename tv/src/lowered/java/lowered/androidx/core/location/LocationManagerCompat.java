package lowered.androidx.core.location;

/** LocationManagerCompat.java (androidx.core.location.LocationManagerCompat) */
public final class LocationManagerCompat {
    public static final long GET_CURRENT_LOCATION_TIMEOUT_MS = 30000L;
    public static final long MAX_CURRENT_LOCATION_AGE_MS = 10000L;
    public static final long PRE_N_LOOPER_TIMEOUT_S = 5L;
    /** Ljava/lang/reflect/Field; */
    public static Object sContextField;
    /** Ljava/lang/reflect/Method; */
    public static Object sGnssRequestBuilderBuildMethod;
    /** Ljava/lang/Class; */
    public static Object sGnssRequestBuilderClass;
    /** Ljava/util/WeakHashMap; */
    public static Object sLocationListeners;
    /** Ljava/lang/reflect/Method; */
    public static Object sRegisterGnssMeasurementsCallbackMethod;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) o0).$init();
        api.androidx.core.location.LocationManagerCompat.sLocationListeners = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/core/util/Consumer;Landroid/location/Location;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.location.LocationManagerCompat.lambda$getCurrentLocation$0(arg1, arg2);
        return;
    }

    /** getCurrentLocation(Landroid/location/LocationManager;Ljava/lang/String;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void getCurrentLocation(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationManagerCompat$Api30Impl.getCurrentLocation(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    ((api.android.os.CancellationSignal) arg3).throwIfCanceled();
                case 4:
                    o0 = ((api.android.location.LocationManager) arg1).getLastKnownLocation(arg2);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    l1 = api.android.os.SystemClock.elapsedRealtime();
                    l3 = api.androidx.core.location.LocationCompat.getElapsedRealtimeMillis(o0);
                    l1 = l1 - l3;
                    l3 = 10000L;
                    i1 = Long.compare(l1, l3);
                    if (i1 >= 0) { block = 7; continue; }
                case 6:
                    arg1 = api.androidx.core.location.a.$allocate();
                    ((api.androidx.core.location.a) arg1).$init(arg5, o0);
                    ((api.java.util.concurrent.Executor) arg4).execute(arg1);
                    return;
                case 7:
                    o0 = api.androidx.core.location.LocationManagerCompat$CancellableLocationListener.$allocate();
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) o0).$init(arg1, arg4, arg5);
                    i5 = 0;
                    o5 = null;
                    o7 = api.android.os.Looper.getMainLooper();
                    l3 = 0L;
                    o1 = arg1;
                    o2 = arg2;
                    o6 = o0;
                    ((api.android.location.LocationManager) o1).requestLocationUpdates(o2, l3, Float.intBitsToFloat(i5), o6, o7);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    arg1 = api.androidx.core.location.b.$allocate();
                    ((api.androidx.core.location.b) arg1).$init(o0);
                    ((api.android.os.CancellationSignal) arg3).setOnCancelListener(arg1);
                case 9:
                    lA0 = 30000L;
                    ((api.androidx.core.location.LocationManagerCompat$CancellableLocationListener) o0).startTimeout(lA0);
                    return;
            }
        }
    }

    /** getCurrentLocation(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void getCurrentLocation$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.core.os.CancellationSignal) arg3).getCancellationSignalObject();
                    arg3 = bridge.Runtime.cast(arg3, api.android.os.CancellationSignal.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    api.androidx.core.location.LocationManagerCompat.getCurrentLocation(arg1, arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** getGnssHardwareModelName(Landroid/location/LocationManager;)Ljava/lang/String; */
    public static Object getGnssHardwareModelName(Object arg1) throws Throwable {
        arg1 = api.androidx.core.location.LocationManagerCompat$Api28Impl.getGnssHardwareModelName(arg1);
        return arg1;
    }

    /** getGnssYearOfHardware(Landroid/location/LocationManager;)I */
    public static int getGnssYearOfHardware(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.location.LocationManagerCompat$Api28Impl.getGnssYearOfHardware(arg1);
        return iA0;
    }

    /** hasProvider(Landroid/location/LocationManager;Ljava/lang/String;)Z */
    public static int hasProvider(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationManagerCompat$Api31Impl.hasProvider(arg1, arg2);
                    return iA0;
                case 2:
                    o0 = ((api.android.location.LocationManager) arg1).getAllProviders();
                    i0 = ((api.java.util.List) o0).contains(arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    try {
                        arg1 = ((api.android.location.LocationManager) arg1).getProvider(arg2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i0;
                case 9:
                    return i1;
                case 10:
                    return i0;
            }
        }
    }

    /** isLocationEnabled(Landroid/location/LocationManager;)Z */
    public static int isLocationEnabled(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.location.LocationManagerCompat$Api28Impl.isLocationEnabled(arg1);
        return iA0;
    }

    /** lambda$getCurrentLocation$0(Landroidx/core/util/Consumer;Landroid/location/Location;)V */
    public static void lambda$getCurrentLocation$0(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.util.Consumer) arg1).accept(arg2);
        return;
    }

    /** lambda$registerGnssStatusCallback$1(Landroid/location/LocationManager;Landroidx/core/location/LocationManagerCompat$GpsStatusTransport;)Ljava/lang/Boolean; */
    public static Object lambda$registerGnssStatusCallback$1(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.LocationManager) arg1).addGpsStatusListener(arg2);
        arg1 = api.java.lang.Boolean.valueOf(iA0);
        return arg1;
    }

    /** registerGnssMeasurementsCallback(Landroid/location/LocationManager;Landroid/location/GnssMeasurementsEvent$Callback;Landroid/os/Handler;)Z */
    public static int registerGnssMeasurementsCallback(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationManagerCompat$Api24Impl.registerGnssMeasurementsCallback(arg1, arg2, arg3);
                    return iA0;
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.core.os.ExecutorCompat.create(arg3);
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssMeasurementsCallbackOnR(arg1, arg3, arg2);
                    return iA0;
                case 4:
                    o0 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssMeasurementListeners;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        api.androidx.core.location.LocationManagerCompat.unregisterGnssMeasurementsCallback(arg1, arg2);
                        iA0 = api.androidx.core.location.LocationManagerCompat$Api24Impl.registerGnssMeasurementsCallback(arg1, arg2, arg3);
                        if (iA0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) o0).put(arg2, arg2);
                        bridge.Runtime.unlock(o0);
                        iA0 = 1;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA0 = 0;
                        arg1 = null;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerGnssMeasurementsCallback(Landroid/location/LocationManager;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent$Callback;)Z */
    public static int registerGnssMeasurementsCallback$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationManagerCompat$Api31Impl.registerGnssMeasurementsCallback(arg1, arg2, arg3);
                    return iA0;
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssMeasurementsCallbackOnR(arg1, arg2, arg3);
                    return iA0;
                case 4:
                    o0 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssMeasurementListeners;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport.$allocate();
                        ((api.androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport) o1).$init(arg3, arg2);
                        api.androidx.core.location.LocationManagerCompat.unregisterGnssMeasurementsCallback(arg1, arg3);
                        iA0 = api.androidx.core.location.LocationManagerCompat$Api24Impl.registerGnssMeasurementsCallback(arg1, o1);
                        if (iA0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) o0).put(arg3, o1);
                        bridge.Runtime.unlock(o0);
                        iA0 = 1;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA0 = 0;
                        arg1 = null;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerGnssMeasurementsCallbackOnR(Landroid/location/LocationManager;Ljava/util/concurrent/Executor;Landroid/location/GnssMeasurementsEvent$Callback;)Z */
    public static int registerGnssMeasurementsCallbackOnR(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 != i1) { block = 13; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass;
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        o1 = "android.location.GnssRequest$Builder";
                        o1 = api.java.lang.Class.forName(o1);
                        api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass = o1;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod;
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass;
                        o4 = "build";
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o4, o3);
                        api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod;
                        if (o1 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.location.LocationManager.class;
                        o4 = "registerGnssMeasurementsCallback";
                        o5 = "android.location.GnssRequest";
                        o5 = api.java.lang.Class.forName(o5);
                        o6 = api.java.util.concurrent.Executor.class;
                        o7 = api.android.location.GnssMeasurementsEvent$Callback.class;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o4, o5);
                        api.androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o1 = api.androidx.core.location.LocationManagerCompat.sRegisterGnssMeasurementsCallbackMethod;
                        o4 = api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderBuildMethod;
                        o5 = api.androidx.core.location.LocationManagerCompat.sGnssRequestBuilderClass;
                        o5 = ((api.java.lang.Class) o5).getDeclaredConstructor(o3);
                        o5 = ((api.java.lang.reflect.Constructor) o5).newInstance(o3);
                        o3 = ((api.java.lang.reflect.Method) o4).invoke(o5, o3);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, arg2);
                        if (arg1 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    i0 = i2;
                case 12:
                    return i0;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerGnssStatusCallback(Landroid/location/LocationManager;Landroid/os/Handler;Ljava/util/concurrent/Executor;Landroidx/core/location/GnssStatusCompat$Callback;)Z */
    public static int registerGnssStatusCallback(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationManagerCompat$Api30Impl.registerGnssStatusCallback(arg1, arg2, arg3, arg4);
                    return iA0;
                case 2:
                    iA0 = api.androidx.core.location.LocationManagerCompat$Api24Impl.registerGnssStatusCallback(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** registerGnssStatusCallback(Landroid/location/LocationManager;Landroidx/core/location/GnssStatusCompat$Callback;Landroid/os/Handler;)Z */
    public static int registerGnssStatusCallback$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.core.os.ExecutorCompat.create(arg3);
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(arg1, arg3, arg2);
                    return iA0;
                case 2:
                    o0 = api.androidx.core.location.LocationManagerCompat$InlineHandlerExecutor.$allocate();
                    ((api.androidx.core.location.LocationManagerCompat$InlineHandlerExecutor) o0).$init(arg3);
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(arg1, o0, arg2);
                    return iA0;
            }
        }
    }

    /** registerGnssStatusCallback(Landroid/location/LocationManager;Ljava/util/concurrent/Executor;Landroidx/core/location/GnssStatusCompat$Callback;)Z */
    public static int registerGnssStatusCallback$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(arg1, o0, arg2, arg3);
                    return iA0;
                case 2:
                    o0 = api.android.os.Looper.myLooper();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.os.Looper.getMainLooper();
                case 4:
                    o1 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) o1).$init(o0);
                    iA0 = api.androidx.core.location.LocationManagerCompat.registerGnssStatusCallback(arg1, o1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** registerLocationListenerTransport(Landroid/location/LocationManager;Landroidx/core/location/LocationManagerCompat$LocationListenerTransport;)V */
    public static void registerLocationListenerTransport(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationManagerCompat.sLocationListeners;
                    o1 = ((api.androidx.core.location.LocationManagerCompat$LocationListenerTransport) arg2).getKey();
                    o2 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o2).$init(arg2);
                    arg2 = ((api.java.util.WeakHashMap) o0).put(o1, o2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.ref.WeakReference.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.ref.Reference) arg2).get();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.core.location.LocationManagerCompat$LocationListenerTransport.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.core.location.LocationManagerCompat$LocationListenerTransport) arg2).unregister();
                    ((api.android.location.LocationManager) arg1).removeUpdates(arg2);
                case 5:
                    return;
            }
        }
    }

    /** removeUpdates(Landroid/location/LocationManager;Landroidx/core/location/LocationListenerCompat;)V */
    public static void removeUpdates(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationManagerCompat.sLocationListeners;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.java.util.WeakHashMap) o0).values();
                        o1 = ((api.java.util.Collection) o1).iterator();
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.ref.WeakReference.class);
                        o3 = ((api.java.lang.ref.Reference) o3).get();
                        o3 = bridge.Runtime.cast(o3, api.androidx.core.location.LocationManagerCompat$LocationListenerTransport.class);
                        if (o3 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.androidx.core.location.LocationManagerCompat$LocationListenerTransport) o3).getKey();
                        o5 = ((api.androidx.core.location.LocationManagerCompat$LocationListenerKey) o4).mListener;
                        if (o5 != arg2) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        if (o2 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.java.util.ArrayList) o2).add(o4);
                        ((api.androidx.core.location.LocationManagerCompat$LocationListenerTransport) o3).unregister();
                        ((api.android.location.LocationManager) arg1).removeUpdates(o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        if (o2 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.java.util.ArrayList) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.core.location.LocationManagerCompat$LocationListenerKey.class);
                        o3 = api.androidx.core.location.LocationManagerCompat.sLocationListeners;
                        ((api.java.util.WeakHashMap) o3).remove(o2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    ((api.android.location.LocationManager) arg1).removeUpdates(arg2);
                    return;
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }

    /** requestLocationUpdates(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/location/LocationRequestCompat;Landroidx/core/location/LocationListenerCompat;Landroid/os/Looper;)V */
    public static void requestLocationUpdates(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.core.location.LocationRequestCompat) arg3).toLocationRequest();
                    o0 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) o0).$init(arg5);
                    arg5 = api.androidx.core.os.ExecutorCompat.create(o0);
                    api.androidx.core.location.LocationManagerCompat$Api31Impl.requestLocationUpdates(arg1, arg2, arg3, arg5, arg4);
                    return;
                case 2:
                    i0 = api.androidx.core.location.LocationManagerCompat$Api19Impl.tryRequestLocationUpdates(arg1, arg2, arg3, arg4, arg5);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) arg3).getIntervalMillis();
                    i5 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) arg3).getMinUpdateDistanceMeters());
                    o1 = arg1;
                    o2 = arg2;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.android.location.LocationManager) o1).requestLocationUpdates(o2, l3, Float.intBitsToFloat(i5), o6, o7);
                    return;
            }
        }
    }

    /** requestLocationUpdates(Landroid/location/LocationManager;Ljava/lang/String;Landroidx/core/location/LocationRequestCompat;Ljava/util/concurrent/Executor;Landroidx/core/location/LocationListenerCompat;)V */
    public static void requestLocationUpdates$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, iA3 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.core.location.LocationRequestCompat) arg3).toLocationRequest();
                    api.androidx.core.location.LocationManagerCompat$Api31Impl.requestLocationUpdates(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 2:
                    i1 = 30;
                    if (i0 < i1) { block = 5; continue; }
                case 3:
                    i0 = api.androidx.core.location.LocationManagerCompat$Api30Impl.tryRequestLocationUpdates(arg1, arg2, arg3, arg4, arg5);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.androidx.core.location.LocationManagerCompat$LocationListenerTransport.$allocate();
                    o1 = api.androidx.core.location.LocationManagerCompat$LocationListenerKey.$allocate();
                    ((api.androidx.core.location.LocationManagerCompat$LocationListenerKey) o1).$init(arg2, arg5);
                    ((api.androidx.core.location.LocationManagerCompat$LocationListenerTransport) o0).$init(o1, arg4);
                    iA3 = api.androidx.core.location.LocationManagerCompat$Api19Impl.tryRequestLocationUpdates(arg1, arg2, arg3, o0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg4 = api.androidx.core.location.LocationManagerCompat.sLocationListeners;
                    bridge.Runtime.lock(arg4);
                case 8:
                    try {
                        l3 = ((api.androidx.core.location.LocationRequestCompat) arg3).getIntervalMillis();
                        i5 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) arg3).getMinUpdateDistanceMeters());
                        o7 = api.android.os.Looper.getMainLooper();
                        o1 = arg1;
                        o2 = arg2;
                        o6 = o0;
                        ((api.android.location.LocationManager) o1).requestLocationUpdates(o2, l3, Float.intBitsToFloat(i5), o6, o7);
                        api.androidx.core.location.LocationManagerCompat.registerLocationListenerTransport(arg1, o0);
                        bridge.Runtime.unlock(arg4);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterGnssMeasurementsCallback(Landroid/location/LocationManager;Landroid/location/GnssMeasurementsEvent$Callback;)V */
    public static void unregisterGnssMeasurementsCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationManagerCompat$Api24Impl.unregisterGnssMeasurementsCallback(arg1, arg2);
                    block = 9; continue;
                case 2:
                    o0 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssMeasurementListeners;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        arg2 = ((api.androidx.collection.SimpleArrayMap) o0).remove(arg2);
                        arg2 = bridge.Runtime.cast(arg2, api.android.location.GnssMeasurementsEvent$Callback.class);
                        if (arg2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i1 = (arg2 instanceof api.androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport ? 1 : 0);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = arg2;
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport.class);
                        ((api.androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport) o1).unregister();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        api.androidx.core.location.LocationManagerCompat$Api24Impl.unregisterGnssMeasurementsCallback(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterGnssStatusCallback(Landroid/location/LocationManager;Landroidx/core/location/GnssStatusCompat$Callback;)V */
    public static void unregisterGnssStatusCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationManagerCompat$GnssListenersHolder.sGnssStatusListeners;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg2 = ((api.androidx.collection.SimpleArrayMap) o0).remove(arg2);
                        if (arg2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.androidx.core.location.LocationManagerCompat$Api24Impl.unregisterGnssStatusCallback(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }
}
