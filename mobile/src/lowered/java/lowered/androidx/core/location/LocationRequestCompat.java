package lowered.androidx.core.location;

/** LocationRequestCompat.java (androidx.core.location.LocationRequestCompat) */
public final class LocationRequestCompat {
    public static final long IMPLICIT_MIN_UPDATE_INTERVAL = -1L;
    public static final long PASSIVE_INTERVAL = 9223372036854775807L;
    public static final int QUALITY_BALANCED_POWER_ACCURACY = 102;
    public static final int QUALITY_HIGH_ACCURACY = 100;
    public static final int QUALITY_LOW_POWER = 104;
    public long mDurationMillis;
    public long mIntervalMillis;
    public long mMaxUpdateDelayMillis;
    public int mMaxUpdates;
    public float mMinUpdateDistanceMeters;
    public long mMinUpdateIntervalMillis;
    public int mQuality;

    /** <init>(JIJIJFJ)V */
    public static void initialize(Object self, long arg1, int arg2, long arg3, int arg4, long arg5, float arg6, long arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis = arg1;
        ((api.androidx.core.location.LocationRequestCompat) self).mQuality = arg2;
        ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis = arg5;
        ((api.androidx.core.location.LocationRequestCompat) self).mDurationMillis = arg3;
        ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdates = arg4;
        ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateDistanceMeters = Float.intBitsToFloat(bits6);
        ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdateDelayMillis = arg7;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.core.location.LocationRequestCompat ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.location.LocationRequestCompat.class);
                    i1 = ((api.androidx.core.location.LocationRequestCompat) self).mQuality;
                    i3 = ((api.androidx.core.location.LocationRequestCompat) arg1).mQuality;
                    if (i1 != i3) { block = 12; continue; }
                case 5:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                    l5 = ((api.androidx.core.location.LocationRequestCompat) arg1).mIntervalMillis;
                    i1 = Long.compare(l3, l5);
                    if (i1 != 0) { block = 12; continue; }
                case 6:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis;
                    l5 = ((api.androidx.core.location.LocationRequestCompat) arg1).mMinUpdateIntervalMillis;
                    i1 = Long.compare(l3, l5);
                    if (i1 != 0) { block = 12; continue; }
                case 7:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mDurationMillis;
                    l5 = ((api.androidx.core.location.LocationRequestCompat) arg1).mDurationMillis;
                    i1 = Long.compare(l3, l5);
                    if (i1 != 0) { block = 12; continue; }
                case 8:
                    i1 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdates;
                    i3 = ((api.androidx.core.location.LocationRequestCompat) arg1).mMaxUpdates;
                    if (i1 != i3) { block = 12; continue; }
                case 9:
                    i1 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) arg1).mMinUpdateDistanceMeters);
                    i3 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateDistanceMeters);
                    i1 = api.java.lang.Float.compare(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdateDelayMillis;
                    l5 = ((api.androidx.core.location.LocationRequestCompat) arg1).mMaxUpdateDelayMillis;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i2;
                case 13:
                    return i0;
            }
        }
    }

    /** getDurationMillis()J */
    public static long getDurationMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.core.location.LocationRequestCompat) self).mDurationMillis;
        return l0;
    }

    /** getIntervalMillis()J */
    public static long getIntervalMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
        return l0;
    }

    /** getMaxUpdateDelayMillis()J */
    public static long getMaxUpdateDelayMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdateDelayMillis;
        return l0;
    }

    /** getMaxUpdates()I */
    public static int getMaxUpdates(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdates;
        return i0;
    }

    /** getMinUpdateDistanceMeters()F */
    public static float getMinUpdateDistanceMeters(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateDistanceMeters);
        return Float.intBitsToFloat(i0);
    }

    /** getMinUpdateIntervalMillis()J */
    public static long getMinUpdateIntervalMillis(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis;
                    l2 = -1L;
                    i2 = Long.compare(l0, l2);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                case 2:
                    return l0;
            }
        }
    }

    /** getQuality()I */
    public static int getQuality(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.location.LocationRequestCompat) self).mQuality;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        i0 = ((api.androidx.core.location.LocationRequestCompat) self).mQuality;
        i0 = i0 * 31;
        l1 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
        i3 = 32;
        l4 = l1 >>> i3;
        l1 = l1 ^ l4;
        i1 = (int) l1;
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis;
        l3 = l1 >>> i3;
        l1 = l1 ^ l3;
        i1 = (int) l1;
        i0 = i0 + i1;
        return i0;
    }

    /** toLocationRequest()Landroid/location/LocationRequest; */
    public static Object toLocationRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.location.LocationRequestCompat$Api31Impl.toLocationRequest(self);
        return o0;
    }

    /** toLocationRequest(Ljava/lang/String;)Landroid/location/LocationRequest; */
    public static Object toLocationRequest$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.location.LocationRequestCompat) self).toLocationRequest();
                    return arg1;
                case 2:
                    arg1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.toLocationRequest(self, arg1);
                    arg1 = api.androidx.core.location.v.a(arg1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Request[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                    l3 = 9223372036854775807L;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    o1 = "@";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                    api.androidx.core.util.TimeUtils.formatDuration(l1, o0);
                    i1 = ((api.androidx.core.location.LocationRequestCompat) self).mQuality;
                    i2 = 100;
                    if (i1 == i2) { block = 7; continue; }
                case 2:
                    i2 = 102;
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 104;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o1 = " LOW_POWER";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 6:
                    o1 = " BALANCED";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 7:
                    o1 = " HIGH_ACCURACY";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 8:
                    o1 = "PASSIVE";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 9:
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mDurationMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ", duration=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mDurationMillis;
                    api.androidx.core.util.TimeUtils.formatDuration(l1, o0);
                case 11:
                    i1 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdates;
                    i2 = 0x7fffffff;
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    o1 = ", maxUpdates=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdates;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                case 13:
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis;
                    l3 = -1L;
                    i3 = Long.compare(l1, l3);
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 >= 0) { block = 16; continue; }
                case 15:
                    o1 = ", minUpdateInterval=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateIntervalMillis;
                    api.androidx.core.util.TimeUtils.formatDuration(l1, o0);
                case 16:
                    i1 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateDistanceMeters);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l3 = 0L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                    if (i1 <= 0) { block = 18; continue; }
                case 17:
                    o1 = ", minUpdateDistance=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) self).mMinUpdateDistanceMeters);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                case 18:
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdateDelayMillis;
                    l3 = 2L;
                    l1 = l1 / l3;
                    l3 = ((api.androidx.core.location.LocationRequestCompat) self).mIntervalMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 <= 0) { block = 20; continue; }
                case 19:
                    o1 = ", maxUpdateDelay=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.androidx.core.location.LocationRequestCompat) self).mMaxUpdateDelayMillis;
                    api.androidx.core.util.TimeUtils.formatDuration(l1, o0);
                case 20:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
