package androidx.core.location;

/** GnssStatusWrapper.java */
class GnssStatusWrapper extends androidx.core.location.GnssStatusCompat {
    private final android.location.GnssStatus mWrapped;

    public GnssStatusWrapper(Object object) {
        super();
        android.location.GnssStatus gnssStatus = (android.location.GnssStatus) object;
        Object object2 = androidx.core.util.Preconditions.checkNotNull((Object) gnssStatus);
        android.location.GnssStatus gnssStatus2 = (android.location.GnssStatus) object2;
        this.mWrapped = gnssStatus2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.location.GnssStatusWrapper;
            if (flag) {
                androidx.core.location.GnssStatusWrapper gnssStatusWrapper = (androidx.core.location.GnssStatusWrapper) object;
                android.location.GnssStatus gnssStatus = this.mWrapped;
                android.location.GnssStatus gnssStatus2 = gnssStatusWrapper.mWrapped;
                return gnssStatus.equals((Object) gnssStatus2);
            }
            return false;
        }
        return true;
    }

    public float getAzimuthDegrees(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getAzimuthDegrees(value);
    }

    public float getBasebandCn0DbHz(int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 30) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            throw unsupportedOperationException;
        }
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return androidx.core.location.GnssStatusWrapper$Api30Impl.getBasebandCn0DbHz(gnssStatus, value);
    }

    public float getCarrierFrequencyHz(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return androidx.core.location.GnssStatusWrapper$Api26Impl.getCarrierFrequencyHz(gnssStatus, value);
    }

    public float getCn0DbHz(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getCn0DbHz(value);
    }

    public int getConstellationType(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getConstellationType(value);
    }

    public float getElevationDegrees(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getElevationDegrees(value);
    }

    public int getSatelliteCount() {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getSatelliteCount();
    }

    public int getSvid(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.getSvid(value);
    }

    public boolean hasAlmanacData(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.hasAlmanacData(value);
    }

    public boolean hasBasebandCn0DbHz(int value) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 30) {
            return false;
        }
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return androidx.core.location.GnssStatusWrapper$Api30Impl.hasBasebandCn0DbHz(gnssStatus, value);
    }

    public boolean hasCarrierFrequencyHz(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return androidx.core.location.GnssStatusWrapper$Api26Impl.hasCarrierFrequencyHz(gnssStatus, value);
    }

    public boolean hasEphemerisData(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.hasEphemerisData(value);
    }

    public int hashCode() {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.hashCode();
    }

    public boolean usedInFix(int value) {
        android.location.GnssStatus gnssStatus = this.mWrapped;
        return gnssStatus.usedInFix(value);
    }
}
