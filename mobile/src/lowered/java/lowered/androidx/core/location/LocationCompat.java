package lowered.androidx.core.location;

/** LocationCompat.java (androidx.core.location.LocationCompat) */
public final class LocationCompat {
    public static final String EXTRA_BEARING_ACCURACY = "bearingAccuracy";
    public static final String EXTRA_IS_MOCK = "mockLocation";
    public static final String EXTRA_MSL_ALTITUDE = "androidx.core.location.extra.MSL_ALTITUDE";
    public static final String EXTRA_MSL_ALTITUDE_ACCURACY = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
    public static final String EXTRA_SPEED_ACCURACY = "speedAccuracy";
    public static final String EXTRA_VERTICAL_ACCURACY = "verticalAccuracy";
    /** Ljava/lang/reflect/Field; */
    public static Object sFieldsMaskField;
    /** Ljava/lang/Integer; */
    public static Object sHasBearingAccuracyMask;
    /** Ljava/lang/Integer; */
    public static Object sHasSpeedAccuracyMask;
    /** Ljava/lang/Integer; */
    public static Object sHasVerticalAccuracyMask;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetIsFromMockProviderMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** containsExtra(Landroid/location/Location;Ljava/lang/String;)Z */
    public static int containsExtra(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.location.Location) arg1).getExtras();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** getBearingAccuracyDegrees(Landroid/location/Location;)F */
    public static float getBearingAccuracyDegrees(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.location.LocationCompat$Api26Impl.getBearingAccuracyDegrees(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getElapsedRealtimeMillis(Landroid/location/Location;)J */
    public static long getElapsedRealtimeMillis(Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
        l1 = ((api.android.location.Location) arg1).getElapsedRealtimeNanos();
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        return l0;
    }

    /** getElapsedRealtimeNanos(Landroid/location/Location;)J */
    public static long getElapsedRealtimeNanos(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.location.Location) arg1).getElapsedRealtimeNanos();
        return l0;
    }

    /** getFieldsMaskField()Ljava/lang/reflect/Field; */
    public static Object getFieldsMaskField() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationCompat.sFieldsMaskField;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.location.Location.class;
                    o1 = "mFieldsMask";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    api.androidx.core.location.LocationCompat.sFieldsMaskField = o0;
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                case 2:
                    o0 = api.androidx.core.location.LocationCompat.sFieldsMaskField;
                    return o0;
            }
        }
    }

    /** getHasBearingAccuracyMask()I */
    public static int getHasBearingAccuracyMask() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationCompat.sHasBearingAccuracyMask;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.location.Location.class;
                    o1 = "HAS_BEARING_ACCURACY_MASK";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.java.lang.reflect.Field) o0).getInt(o1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    api.androidx.core.location.LocationCompat.sHasBearingAccuracyMask = o0;
                case 2:
                    o0 = api.androidx.core.location.LocationCompat.sHasBearingAccuracyMask;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    return i0;
            }
        }
    }

    /** getHasSpeedAccuracyMask()I */
    public static int getHasSpeedAccuracyMask() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationCompat.sHasSpeedAccuracyMask;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.location.Location.class;
                    o1 = "HAS_SPEED_ACCURACY_MASK";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.java.lang.reflect.Field) o0).getInt(o1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    api.androidx.core.location.LocationCompat.sHasSpeedAccuracyMask = o0;
                case 2:
                    o0 = api.androidx.core.location.LocationCompat.sHasSpeedAccuracyMask;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    return i0;
            }
        }
    }

    /** getHasVerticalAccuracyMask()I */
    public static int getHasVerticalAccuracyMask() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationCompat.sHasVerticalAccuracyMask;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.location.Location.class;
                    o1 = "HAS_VERTICAL_ACCURACY_MASK";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.java.lang.reflect.Field) o0).getInt(o1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    api.androidx.core.location.LocationCompat.sHasVerticalAccuracyMask = o0;
                case 2:
                    o0 = api.androidx.core.location.LocationCompat.sHasVerticalAccuracyMask;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    return i0;
            }
        }
    }

    /** getMslAltitudeAccuracyMeters(Landroid/location/Location;)F */
    public static float getMslAltitudeAccuracyMeters(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = Float.floatToRawIntBits(api.androidx.core.location.LocationCompat$Api34Impl.getMslAltitudeAccuracyMeters(arg1));
                    return Float.intBitsToFloat(iA0);
                case 2:
                    arg1 = api.androidx.core.location.LocationCompat.getOrCreateExtras(arg1);
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
                    iA0 = Float.floatToRawIntBits(((api.android.os.Bundle) arg1).getFloat(o0));
                    return Float.intBitsToFloat(iA0);
            }
        }
    }

    /** getMslAltitudeMeters(Landroid/location/Location;)D */
    public static double getMslAltitudeMeters(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits(api.androidx.core.location.LocationCompat$Api34Impl.getMslAltitudeMeters(arg1));
                    return Double.longBitsToDouble(l0);
                case 2:
                    arg1 = api.androidx.core.location.LocationCompat.getOrCreateExtras(arg1);
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE";
                    l0 = Double.doubleToRawLongBits(((api.android.os.BaseBundle) arg1).getDouble(o0));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getOrCreateExtras(Landroid/location/Location;)Landroid/os/Bundle; */
    public static Object getOrCreateExtras(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.location.Location) arg1).getExtras();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.android.location.Location) arg1).setExtras(o0);
                    o0 = ((api.android.location.Location) arg1).getExtras();
                case 2:
                    return o0;
            }
        }
    }

    /** getSetIsFromMockProviderMethod()Ljava/lang/reflect/Method; */
    public static Object getSetIsFromMockProviderMethod() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.TYPE;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                    o1 = api.android.location.Location.class;
                    o2 = "setIsFromMockProvider";
                    o0 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o0);
                    api.androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod = o0;
                    i1 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                case 2:
                    o0 = api.androidx.core.location.LocationCompat.sSetIsFromMockProviderMethod;
                    return o0;
            }
        }
    }

    /** getSpeedAccuracyMetersPerSecond(Landroid/location/Location;)F */
    public static float getSpeedAccuracyMetersPerSecond(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.location.LocationCompat$Api26Impl.getSpeedAccuracyMetersPerSecond(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getVerticalAccuracyMeters(Landroid/location/Location;)F */
    public static float getVerticalAccuracyMeters(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.location.LocationCompat$Api26Impl.getVerticalAccuracyMeters(arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** hasBearingAccuracy(Landroid/location/Location;)Z */
    public static int hasBearingAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.location.LocationCompat$Api26Impl.hasBearingAccuracy(arg1);
        return iA0;
    }

    /** hasMslAltitude(Landroid/location/Location;)Z */
    public static int hasMslAltitude(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationCompat$Api34Impl.hasMslAltitude(arg1);
                    return iA0;
                case 2:
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE";
                    iA0 = api.androidx.core.location.LocationCompat.containsExtra(arg1, o0);
                    return iA0;
            }
        }
    }

    /** hasMslAltitudeAccuracy(Landroid/location/Location;)Z */
    public static int hasMslAltitudeAccuracy(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.location.LocationCompat$Api34Impl.hasMslAltitudeAccuracy(arg1);
                    return iA0;
                case 2:
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
                    iA0 = api.androidx.core.location.LocationCompat.containsExtra(arg1, o0);
                    return iA0;
            }
        }
    }

    /** hasSpeedAccuracy(Landroid/location/Location;)Z */
    public static int hasSpeedAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.location.LocationCompat$Api26Impl.hasSpeedAccuracy(arg1);
        return iA0;
    }

    /** hasVerticalAccuracy(Landroid/location/Location;)Z */
    public static int hasVerticalAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.location.LocationCompat$Api26Impl.hasVerticalAccuracy(arg1);
        return iA0;
    }

    /** isMock(Landroid/location/Location;)Z */
    public static int isMock(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.Location) arg1).isFromMockProvider();
        return iA0;
    }

    /** removeBearingAccuracy(Landroid/location/Location;)V */
    public static void removeBearingAccuracy(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api33Impl.removeBearingAccuracy(arg1);
                    block = 5; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    api.androidx.core.location.LocationCompat$Api29Impl.removeBearingAccuracy(arg1);
                    block = 5; continue;
                case 4:
                    api.androidx.core.location.LocationCompat$Api28Impl.removeBearingAccuracy(arg1);
                case 5:
                    return;
            }
        }
    }

    /** removeExtra(Landroid/location/Location;Ljava/lang/String;)V */
    public static void removeExtra(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.location.Location) arg1).getExtras();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.android.os.Bundle) o0).remove(arg2);
                    iA1 = ((api.android.os.BaseBundle) o0).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg2 = null;
                    ((api.android.location.Location) arg1).setExtras(arg2);
                case 3:
                    return;
            }
        }
    }

    /** removeMslAltitude(Landroid/location/Location;)V */
    public static void removeMslAltitude(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api34Impl.removeMslAltitude(arg1);
                    block = 3; continue;
                case 2:
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE";
                    api.androidx.core.location.LocationCompat.removeExtra(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** removeMslAltitudeAccuracy(Landroid/location/Location;)V */
    public static void removeMslAltitudeAccuracy(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api34Impl.removeMslAltitudeAccuracy(arg1);
                    block = 3; continue;
                case 2:
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
                    api.androidx.core.location.LocationCompat.removeExtra(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** removeSpeedAccuracy(Landroid/location/Location;)V */
    public static void removeSpeedAccuracy(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api33Impl.removeSpeedAccuracy(arg1);
                    block = 5; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    api.androidx.core.location.LocationCompat$Api29Impl.removeSpeedAccuracy(arg1);
                    block = 5; continue;
                case 4:
                    api.androidx.core.location.LocationCompat$Api28Impl.removeSpeedAccuracy(arg1);
                case 5:
                    return;
            }
        }
    }

    /** removeVerticalAccuracy(Landroid/location/Location;)V */
    public static void removeVerticalAccuracy(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api33Impl.removeVerticalAccuracy(arg1);
                    block = 5; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    api.androidx.core.location.LocationCompat$Api29Impl.removeVerticalAccuracy(arg1);
                    block = 5; continue;
                case 4:
                    api.androidx.core.location.LocationCompat$Api28Impl.removeVerticalAccuracy(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setBearingAccuracyDegrees(Landroid/location/Location;F)V */
    public static void setBearingAccuracyDegrees(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.location.LocationCompat$Api26Impl.setBearingAccuracyDegrees(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setMock(Landroid/location/Location;Z)V */
    public static void setMock(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationCompat.getSetIsFromMockProviderMethod();
                        oA1 = api.java.lang.Boolean.valueOf(arg2);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, oA1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA1).$init$2(arg1);
                    throw (Throwable) oA1;
                case 6:
                    oA1 = api.java.lang.IllegalAccessError.$allocate();
                    ((api.java.lang.IllegalAccessError) oA1).$init();
                    ((api.java.lang.Throwable) oA1).initCause(arg1);
                    throw (Throwable) oA1;
                case 7:
                    oA1 = api.java.lang.NoSuchMethodError.$allocate();
                    ((api.java.lang.NoSuchMethodError) oA1).$init();
                    ((api.java.lang.Throwable) oA1).initCause(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setMslAltitudeAccuracyMeters(Landroid/location/Location;F)V */
    public static void setMslAltitudeAccuracyMeters(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api34Impl.setMslAltitudeAccuracyMeters(arg1, Float.intBitsToFloat(bits1));
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.location.LocationCompat.getOrCreateExtras(arg1);
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
                    ((api.android.os.Bundle) arg1).putFloat(o0, Float.intBitsToFloat(bits1));
                case 3:
                    return;
            }
        }
    }

    /** setMslAltitudeMeters(Landroid/location/Location;D)V */
    public static void setMslAltitudeMeters(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.location.LocationCompat$Api34Impl.setMslAltitudeMeters(arg1, Double.longBitsToDouble(bits1));
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.location.LocationCompat.getOrCreateExtras(arg1);
                    o0 = "androidx.core.location.extra.MSL_ALTITUDE";
                    ((api.android.os.BaseBundle) arg1).putDouble(o0, Double.longBitsToDouble(bits1));
                case 3:
                    return;
            }
        }
    }

    /** setSpeedAccuracyMetersPerSecond(Landroid/location/Location;F)V */
    public static void setSpeedAccuracyMetersPerSecond(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.location.LocationCompat$Api26Impl.setSpeedAccuracyMetersPerSecond(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setVerticalAccuracyMeters(Landroid/location/Location;F)V */
    public static void setVerticalAccuracyMeters(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.androidx.core.location.LocationCompat$Api26Impl.setVerticalAccuracyMeters(arg1, Float.intBitsToFloat(bits1));
        return;
    }
}
