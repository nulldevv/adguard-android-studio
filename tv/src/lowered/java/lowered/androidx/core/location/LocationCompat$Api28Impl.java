package lowered.androidx.core.location;

/** androidx.core.location.LocationCompat$Api28Impl */
public final class LocationCompat$Api28Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** removeBearingAccuracy(Landroid/location/Location;)V */
    public static void removeBearingAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o15 = null;
        int i1 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = ((api.android.location.Location) arg1).hasBearingAccuracy();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.location.Location) arg1).getProvider();
                    l2 = ((api.android.location.Location) arg1).getTime();
                    l4 = ((api.android.location.Location) arg1).getElapsedRealtimeNanos();
                    l6 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l8 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    i10 = ((api.android.location.Location) arg1).hasAltitude();
                    l11 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getAltitude());
                    i13 = ((api.android.location.Location) arg1).hasSpeed();
                    i14 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeed());
                    i15 = ((api.android.location.Location) arg1).hasBearing();
                    i16 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearing());
                    i17 = ((api.android.location.Location) arg1).hasAccuracy();
                    i18 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getAccuracy());
                    i19 = ((api.android.location.Location) arg1).hasVerticalAccuracy();
                    i20 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getVerticalAccuracyMeters());
                    i21 = ((api.android.location.Location) arg1).hasSpeedAccuracy();
                    i22 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeedAccuracyMetersPerSecond());
                    i23 = i15;
                    o15 = ((api.android.location.Location) arg1).getExtras();
                    ((api.android.location.Location) arg1).reset();
                    ((api.android.location.Location) o0).setProvider(o1);
                    ((api.android.location.Location) o0).setTime(l2);
                    ((api.android.location.Location) o0).setElapsedRealtimeNanos(l4);
                    ((api.android.location.Location) o0).setLatitude(Double.longBitsToDouble(l6));
                    ((api.android.location.Location) o0).setLongitude(Double.longBitsToDouble(l8));
                    if (i10 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.location.Location) o0).setAltitude(Double.longBitsToDouble(l11));
                case 4:
                    if (i13 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.location.Location) o0).setSpeed(Float.intBitsToFloat(i14));
                case 6:
                    if (i16 == 0) { block = 8; continue; }
                case 7:
                    i1 = i18;
                    ((api.android.location.Location) o0).setBearing(Float.intBitsToFloat(i1));
                case 8:
                    if (i17 == 0) { block = 10; continue; }
                case 9:
                    i1 = i20;
                    ((api.android.location.Location) o0).setAccuracy(Float.intBitsToFloat(i1));
                case 10:
                    if (i19 == 0) { block = 12; continue; }
                case 11:
                    i1 = i22;
                    ((api.android.location.Location) o0).setVerticalAccuracyMeters(Float.intBitsToFloat(i1));
                case 12:
                    if (i21 == 0) { block = 14; continue; }
                case 13:
                    i1 = i23;
                    ((api.android.location.Location) o0).setBearingAccuracyDegrees(Float.intBitsToFloat(i1));
                case 14:
                    if (o15 == null) { block = 16; continue; }
                case 15:
                    ((api.android.location.Location) o0).setExtras(o15);
                case 16:
                    return;
            }
        }
    }

    /** removeSpeedAccuracy(Landroid/location/Location;)V */
    public static void removeSpeedAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o15 = null;
        int i1 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = ((api.android.location.Location) arg1).hasSpeedAccuracy();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.location.Location) arg1).getProvider();
                    l2 = ((api.android.location.Location) arg1).getTime();
                    l4 = ((api.android.location.Location) arg1).getElapsedRealtimeNanos();
                    l6 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l8 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    i10 = ((api.android.location.Location) arg1).hasAltitude();
                    l11 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getAltitude());
                    i13 = ((api.android.location.Location) arg1).hasSpeed();
                    i14 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeed());
                    i15 = ((api.android.location.Location) arg1).hasBearing();
                    i16 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearing());
                    i17 = ((api.android.location.Location) arg1).hasAccuracy();
                    i18 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getAccuracy());
                    i19 = ((api.android.location.Location) arg1).hasVerticalAccuracy();
                    i20 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getVerticalAccuracyMeters());
                    i21 = ((api.android.location.Location) arg1).hasBearingAccuracy();
                    i22 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearingAccuracyDegrees());
                    i23 = i15;
                    o15 = ((api.android.location.Location) arg1).getExtras();
                    ((api.android.location.Location) arg1).reset();
                    ((api.android.location.Location) o0).setProvider(o1);
                    ((api.android.location.Location) o0).setTime(l2);
                    ((api.android.location.Location) o0).setElapsedRealtimeNanos(l4);
                    ((api.android.location.Location) o0).setLatitude(Double.longBitsToDouble(l6));
                    ((api.android.location.Location) o0).setLongitude(Double.longBitsToDouble(l8));
                    if (i10 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.location.Location) o0).setAltitude(Double.longBitsToDouble(l11));
                case 4:
                    if (i13 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.location.Location) o0).setSpeed(Float.intBitsToFloat(i14));
                case 6:
                    if (i16 == 0) { block = 8; continue; }
                case 7:
                    i1 = i18;
                    ((api.android.location.Location) o0).setBearing(Float.intBitsToFloat(i1));
                case 8:
                    if (i17 == 0) { block = 10; continue; }
                case 9:
                    i1 = i20;
                    ((api.android.location.Location) o0).setAccuracy(Float.intBitsToFloat(i1));
                case 10:
                    if (i19 == 0) { block = 12; continue; }
                case 11:
                    i1 = i22;
                    ((api.android.location.Location) o0).setVerticalAccuracyMeters(Float.intBitsToFloat(i1));
                case 12:
                    if (i21 == 0) { block = 14; continue; }
                case 13:
                    i1 = i23;
                    ((api.android.location.Location) o0).setBearingAccuracyDegrees(Float.intBitsToFloat(i1));
                case 14:
                    if (o15 == null) { block = 16; continue; }
                case 15:
                    ((api.android.location.Location) o0).setExtras(o15);
                case 16:
                    return;
            }
        }
    }

    /** removeVerticalAccuracy(Landroid/location/Location;)V */
    public static void removeVerticalAccuracy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o15 = null;
        int i1 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = ((api.android.location.Location) arg1).hasVerticalAccuracy();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.location.Location) arg1).getProvider();
                    l2 = ((api.android.location.Location) arg1).getTime();
                    l4 = ((api.android.location.Location) arg1).getElapsedRealtimeNanos();
                    l6 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l8 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    i10 = ((api.android.location.Location) arg1).hasAltitude();
                    l11 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getAltitude());
                    i13 = ((api.android.location.Location) arg1).hasSpeed();
                    i14 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeed());
                    i15 = ((api.android.location.Location) arg1).hasBearing();
                    i16 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearing());
                    i17 = ((api.android.location.Location) arg1).hasAccuracy();
                    i18 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getAccuracy());
                    i19 = ((api.android.location.Location) arg1).hasSpeedAccuracy();
                    i20 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getSpeedAccuracyMetersPerSecond());
                    i21 = ((api.android.location.Location) arg1).hasBearingAccuracy();
                    i22 = i15;
                    i15 = Float.floatToRawIntBits(((api.android.location.Location) arg1).getBearingAccuracyDegrees());
                    i23 = i15;
                    o15 = ((api.android.location.Location) arg1).getExtras();
                    ((api.android.location.Location) arg1).reset();
                    ((api.android.location.Location) o0).setProvider(o1);
                    ((api.android.location.Location) o0).setTime(l2);
                    ((api.android.location.Location) o0).setElapsedRealtimeNanos(l4);
                    ((api.android.location.Location) o0).setLatitude(Double.longBitsToDouble(l6));
                    ((api.android.location.Location) o0).setLongitude(Double.longBitsToDouble(l8));
                    if (i10 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.location.Location) o0).setAltitude(Double.longBitsToDouble(l11));
                case 4:
                    if (i13 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.location.Location) o0).setSpeed(Float.intBitsToFloat(i14));
                case 6:
                    if (i16 == 0) { block = 8; continue; }
                case 7:
                    i1 = i18;
                    ((api.android.location.Location) o0).setBearing(Float.intBitsToFloat(i1));
                case 8:
                    if (i17 == 0) { block = 10; continue; }
                case 9:
                    i1 = i20;
                    ((api.android.location.Location) o0).setAccuracy(Float.intBitsToFloat(i1));
                case 10:
                    if (i19 == 0) { block = 12; continue; }
                case 11:
                    i1 = i22;
                    ((api.android.location.Location) o0).setSpeedAccuracyMetersPerSecond(Float.intBitsToFloat(i1));
                case 12:
                    if (i21 == 0) { block = 14; continue; }
                case 13:
                    i1 = i23;
                    ((api.android.location.Location) o0).setBearingAccuracyDegrees(Float.intBitsToFloat(i1));
                case 14:
                    if (o15 == null) { block = 16; continue; }
                case 15:
                    ((api.android.location.Location) o0).setExtras(o15);
                case 16:
                    return;
            }
        }
    }
}
