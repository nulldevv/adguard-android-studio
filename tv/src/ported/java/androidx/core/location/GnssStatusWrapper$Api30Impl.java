package androidx.core.location;

/** GnssStatusWrapper.java */
class GnssStatusWrapper$Api30Impl {
    private GnssStatusWrapper$Api30Impl() {}

    public static float getBasebandCn0DbHz(android.location.GnssStatus gnssStatus, int value) {
        return gnssStatus.getBasebandCn0DbHz(value);
    }

    public static boolean hasBasebandCn0DbHz(android.location.GnssStatus gnssStatus, int value) {
        return gnssStatus.hasBasebandCn0DbHz(value);
    }
}
