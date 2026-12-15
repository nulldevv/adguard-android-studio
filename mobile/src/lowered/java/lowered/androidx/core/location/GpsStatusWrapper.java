package lowered.androidx.core.location;

/** GpsStatusWrapper.java (androidx.core.location.GpsStatusWrapper) */
public final class GpsStatusWrapper {
    public static final int BEIDOU_PRN_COUNT = 35;
    public static final int BEIDOU_PRN_OFFSET = 200;
    public static final int GLONASS_PRN_COUNT = 24;
    public static final int GLONASS_PRN_OFFSET = 64;
    public static final int GPS_PRN_COUNT = 32;
    public static final int GPS_PRN_OFFSET = 0;
    public static final int QZSS_SVID_MAX = 200;
    public static final int QZSS_SVID_MIN = 193;
    public static final int SBAS_PRN_MAX = 64;
    public static final int SBAS_PRN_MIN = 33;
    public static final int SBAS_PRN_OFFSET = -87;
    /** Ljava/util/Iterator; */
    public Object mCachedIterator;
    public int mCachedIteratorPosition;
    /** Landroid/location/GpsSatellite; */
    public Object mCachedSatellite;
    public int mCachedSatelliteCount;
    /** Landroid/location/GpsStatus; */
    public Object mWrapped;

    /** <init>(Landroid/location/GpsStatus;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.core.location.GnssStatusCompat) self).$init();
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.location.GpsStatus.class);
        ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped = arg1;
        i0 = -1;
        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount = i0;
        arg1 = ((api.android.location.GpsStatus) arg1).getSatellites();
        arg1 = ((api.java.lang.Iterable) arg1).iterator();
        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIterator = arg1;
        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIteratorPosition = i0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatellite = arg1;
        return;
    }

    /** getConstellationFromPrn(I)I */
    public static int getConstellationFromPrn(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 3; continue; }
                case 1:
                    i0 = 32;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    return arg1;
                case 3:
                    i0 = 33;
                    i1 = 64;
                    if (arg1 < i0) { block = 6; continue; }
                case 4:
                    if (arg1 > i1) { block = 6; continue; }
                case 5:
                    arg1 = 2;
                    return arg1;
                case 6:
                    if (arg1 <= i1) { block = 9; continue; }
                case 7:
                    i0 = 88;
                    if (arg1 > i0) { block = 9; continue; }
                case 8:
                    arg1 = 3;
                    return arg1;
                case 9:
                    i0 = 200;
                    if (arg1 <= i0) { block = 12; continue; }
                case 10:
                    i1 = 235;
                    if (arg1 > i1) { block = 12; continue; }
                case 11:
                    arg1 = 5;
                    return arg1;
                case 12:
                    i1 = 193;
                    if (arg1 < i1) { block = 15; continue; }
                case 13:
                    if (arg1 > i0) { block = 15; continue; }
                case 14:
                    arg1 = 4;
                    return arg1;
                case 15:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
            }
        }
    }

    /** getSatellite(I)Landroid/location/GpsSatellite; */
    public static Object getSatellite(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIteratorPosition;
                        if (arg1 >= i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
                        o1 = ((api.android.location.GpsStatus) o1).getSatellites();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIterator = o1;
                        i1 = -1;
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIteratorPosition = i1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIteratorPosition;
                        if (i1 >= arg1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i1 = i1 + 1;
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIteratorPosition = i1;
                        o1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIterator;
                        i1 = ((api.java.util.Iterator) o1).hasNext();
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        arg1 = 0;
                        oA1 = null;
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatellite = oA1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedIterator;
                        o1 = ((api.java.util.Iterator) o1).next();
                        o1 = bridge.Runtime.cast(o1, api.android.location.GpsSatellite.class);
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatellite = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatellite;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    oA1 = api.androidx.core.util.Preconditions.checkNotNull(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.location.GpsSatellite.class);
                    return oA1;
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) oA1;
            }
        }
    }

    /** getSvidFromPrn(I)I */
    public static int getSvidFromPrn(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.location.GpsStatusWrapper.getConstellationFromPrn(arg1);
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 5;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg1 = arg1 + -200;
                    block = 7; continue;
                case 5:
                    arg1 = arg1 + -64;
                    block = 7; continue;
                case 6:
                    arg1 = arg1 + 87;
                case 7:
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.core.location.GpsStatusWrapper ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.location.GpsStatusWrapper.class);
                    o0 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
                    arg1 = ((api.androidx.core.location.GpsStatusWrapper) arg1).mWrapped;
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getAzimuthDegrees(I)F */
    public static float getAzimuthDegrees(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = Float.floatToRawIntBits(((api.android.location.GpsSatellite) oA1).getAzimuth());
        return Float.intBitsToFloat(arg1);
    }

    /** getBasebandCn0DbHz(I)F */
    public static float getBasebandCn0DbHz(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) oA1).$init();
        throw (Throwable) oA1;
    }

    /** getCarrierFrequencyHz(I)F */
    public static float getCarrierFrequencyHz(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) oA1).$init();
        throw (Throwable) oA1;
    }

    /** getCn0DbHz(I)F */
    public static float getCn0DbHz(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = Float.floatToRawIntBits(((api.android.location.GpsSatellite) oA1).getSnr());
        return Float.intBitsToFloat(arg1);
    }

    /** getConstellationType(I)I */
    public static int getConstellationType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = ((api.android.location.GpsSatellite) oA1).getPrn();
        arg1 = api.androidx.core.location.GpsStatusWrapper.getConstellationFromPrn(arg1);
        return arg1;
    }

    /** getElevationDegrees(I)F */
    public static float getElevationDegrees(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = Float.floatToRawIntBits(((api.android.location.GpsSatellite) oA1).getElevation());
        return Float.intBitsToFloat(arg1);
    }

    /** getSatelliteCount()I */
    public static int getSatelliteCount(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount;
                        i2 = -1;
                        if (i1 != i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
                        o1 = ((api.android.location.GpsStatus) o1).getSatellites();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.android.location.GpsSatellite.class);
                        i2 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount;
                        i2 = i2 + 1;
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount = i2;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount;
                        i1 = i1 + 1;
                        ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.androidx.core.location.GpsStatusWrapper) self).mCachedSatelliteCount;
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }

    /** getSvid(I)I */
    public static int getSvid(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = ((api.android.location.GpsSatellite) oA1).getPrn();
        arg1 = api.androidx.core.location.GpsStatusWrapper.getSvidFromPrn(arg1);
        return arg1;
    }

    /** hasAlmanacData(I)Z */
    public static int hasAlmanacData(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = ((api.android.location.GpsSatellite) oA1).hasAlmanac();
        return arg1;
    }

    /** hasBasebandCn0DbHz(I)Z */
    public static int hasBasebandCn0DbHz(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** hasCarrierFrequencyHz(I)Z */
    public static int hasCarrierFrequencyHz(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** hasEphemerisData(I)Z */
    public static int hasEphemerisData(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = ((api.android.location.GpsSatellite) oA1).hasEphemeris();
        return arg1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.location.GpsStatusWrapper) self).mWrapped;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** usedInFix(I)Z */
    public static int usedInFix(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.location.GpsStatusWrapper) self).getSatellite(arg1);
        arg1 = ((api.android.location.GpsSatellite) oA1).usedInFix();
        return arg1;
    }
}
