package lowered.androidx.core.location;

/** LocationCompat.java (androidx.core.location.LocationCompat$Api26Impl) */
public final class LocationCompat$Api26Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getBearingAccuracyDegrees(Landroid/location/Location;)F */
    public static float getBearingAccuracyDegrees(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearingAccuracyDegrees());
        return Float.intBitsToFloat(iA0);
    }

    /** getSpeedAccuracyMetersPerSecond(Landroid/location/Location;)F */
    public static float getSpeedAccuracyMetersPerSecond(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeedAccuracyMetersPerSecond());
        return Float.intBitsToFloat(iA0);
    }

    /** getVerticalAccuracyMeters(Landroid/location/Location;)F */
    public static float getVerticalAccuracyMeters(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getVerticalAccuracyMeters());
        return Float.intBitsToFloat(iA0);
    }

    /** hasBearingAccuracy(Landroid/location/Location;)Z */
    public static int hasBearingAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.Location) arg1).hasBearingAccuracy();
        return iA0;
    }

    /** hasSpeedAccuracy(Landroid/location/Location;)Z */
    public static int hasSpeedAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.Location) arg1).hasSpeedAccuracy();
        return iA0;
    }

    /** hasVerticalAccuracy(Landroid/location/Location;)Z */
    public static int hasVerticalAccuracy(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.location.Location) arg1).hasVerticalAccuracy();
        return iA0;
    }

    /** removeBearingAccuracy(Landroid/location/Location;)V */
    public static void removeBearingAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        i0 = ((api.java.lang.reflect.Field) o0).getByte(arg1);
                        i1 = api.androidx.core.location.LocationCompat.getHasBearingAccuracyMask();
                        i1 = ~i1;
                        i0 = i0 & i1;
                        i0 = (byte) i0;
                        o1 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        ((api.java.lang.reflect.Field) o1).setByte(arg1, i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalAccessError.$allocate();
                    ((api.java.lang.IllegalAccessError) o0).$init();
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.NoSuchFieldError.$allocate();
                    ((api.java.lang.NoSuchFieldError) o0).$init();
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** removeSpeedAccuracy(Landroid/location/Location;)V */
    public static void removeSpeedAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        i0 = ((api.java.lang.reflect.Field) o0).getByte(arg1);
                        i1 = api.androidx.core.location.LocationCompat.getHasSpeedAccuracyMask();
                        i1 = ~i1;
                        i0 = i0 & i1;
                        i0 = (byte) i0;
                        o1 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        ((api.java.lang.reflect.Field) o1).setByte(arg1, i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalAccessError.$allocate();
                    ((api.java.lang.IllegalAccessError) o0).$init();
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.NoSuchFieldError.$allocate();
                    ((api.java.lang.NoSuchFieldError) o0).$init();
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** removeVerticalAccuracy(Landroid/location/Location;)V */
    public static void removeVerticalAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        i0 = ((api.java.lang.reflect.Field) o0).getByte(arg1);
                        i1 = api.androidx.core.location.LocationCompat.getHasVerticalAccuracyMask();
                        i1 = ~i1;
                        i0 = i0 & i1;
                        i0 = (byte) i0;
                        o1 = api.androidx.core.location.LocationCompat.getFieldsMaskField();
                        ((api.java.lang.reflect.Field) o1).setByte(arg1, i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    o0 = api.java.lang.IllegalAccessError.$allocate();
                    ((api.java.lang.IllegalAccessError) o0).$init();
                    ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setBearingAccuracyDegrees(Landroid/location/Location;F)V */
    public static void setBearingAccuracyDegrees(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.location.Location) arg1).setBearingAccuracyDegrees(Float.intBitsToFloat(bits1));
        return;
    }

    /** setSpeedAccuracyMetersPerSecond(Landroid/location/Location;F)V */
    public static void setSpeedAccuracyMetersPerSecond(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.location.Location) arg1).setSpeedAccuracyMetersPerSecond(Float.intBitsToFloat(bits1));
        return;
    }

    /** setVerticalAccuracyMeters(Landroid/location/Location;F)V */
    public static void setVerticalAccuracyMeters(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.android.location.Location) arg1).setVerticalAccuracyMeters(Float.intBitsToFloat(bits1));
        return;
    }
}
