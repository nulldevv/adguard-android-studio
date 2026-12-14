package lowered.androidx.core.location;

/** androidx.core.location.GnssStatusCompat */
public abstract class GnssStatusCompat {
    public static final int CONSTELLATION_BEIDOU = 5;
    public static final int CONSTELLATION_GALILEO = 6;
    public static final int CONSTELLATION_GLONASS = 3;
    public static final int CONSTELLATION_GPS = 1;
    public static final int CONSTELLATION_IRNSS = 7;
    public static final int CONSTELLATION_QZSS = 4;
    public static final int CONSTELLATION_SBAS = 2;
    public static int CONSTELLATION_UNKNOWN;

    /** getAzimuthDegrees(I)F */
    public abstract float getAzimuthDegrees(int arg1);

    /** getBasebandCn0DbHz(I)F */
    public abstract float getBasebandCn0DbHz(int arg1);

    /** getCarrierFrequencyHz(I)F */
    public abstract float getCarrierFrequencyHz(int arg1);

    /** getCn0DbHz(I)F */
    public abstract float getCn0DbHz(int arg1);

    /** getConstellationType(I)I */
    public abstract int getConstellationType(int arg1);

    /** getElevationDegrees(I)F */
    public abstract float getElevationDegrees(int arg1);

    /** getSatelliteCount()I */
    public abstract int getSatelliteCount();

    /** getSvid(I)I */
    public abstract int getSvid(int arg1);

    /** hasAlmanacData(I)Z */
    public abstract boolean hasAlmanacData(int arg1);

    /** hasBasebandCn0DbHz(I)Z */
    public abstract boolean hasBasebandCn0DbHz(int arg1);

    /** hasCarrierFrequencyHz(I)Z */
    public abstract boolean hasCarrierFrequencyHz(int arg1);

    /** hasEphemerisData(I)Z */
    public abstract boolean hasEphemerisData(int arg1);

    /** usedInFix(I)Z */
    public abstract boolean usedInFix(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** wrap(Landroid/location/GnssStatus;)Landroidx/core/location/GnssStatusCompat; */
    public static Object wrap(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.location.GnssStatusWrapper.$allocate();
        ((api.androidx.core.location.GnssStatusWrapper) o0).$init(arg1);
        return o0;
    }

    /** wrap(Landroid/location/GpsStatus;)Landroidx/core/location/GnssStatusCompat; */
    public static Object wrap$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.location.GpsStatusWrapper.$allocate();
        ((api.androidx.core.location.GpsStatusWrapper) o0).$init(arg1);
        return o0;
    }
}
