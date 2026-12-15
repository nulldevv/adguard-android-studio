package androidx.core.location;

import android.location.GnssStatus;
import android.location.GpsStatus;

public abstract class GnssStatusCompat {
    public static final int CONSTELLATION_BEIDOU = 5;
    public static final int CONSTELLATION_GALILEO = 6;
    public static final int CONSTELLATION_GLONASS = 3;
    public static final int CONSTELLATION_GPS = 1;
    public static final int CONSTELLATION_IRNSS = 7;
    public static final int CONSTELLATION_QZSS = 4;
    public static final int CONSTELLATION_SBAS = 2;
    public static final int CONSTELLATION_UNKNOWN = 0;

    public static GnssStatusCompat wrap(GnssStatus gnssStatus) {
        return new GnssStatusWrapper(gnssStatus);
    }

    public static GnssStatusCompat wrap(GpsStatus gpsStatus) {
        return new GpsStatusWrapper(gpsStatus);
    }

    public abstract float getAzimuthDegrees(int number);

    public abstract float getBasebandCn0DbHz(int number);

    public abstract float getCarrierFrequencyHz(int number);

    public abstract float getCn0DbHz(int number);

    public abstract int getConstellationType(int number);

    public abstract float getElevationDegrees(int number);

    public abstract int getSatelliteCount();

    public abstract int getSvid(int number);

    public abstract boolean hasAlmanacData(int number);

    public abstract boolean hasBasebandCn0DbHz(int number);

    public abstract boolean hasCarrierFrequencyHz(int number);

    public abstract boolean hasEphemerisData(int number);

    public abstract boolean usedInFix(int number);
}
