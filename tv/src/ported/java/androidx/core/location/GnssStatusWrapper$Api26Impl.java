package androidx.core.location;

/** GnssStatusWrapper.java */
class GnssStatusWrapper$Api26Impl {
    private GnssStatusWrapper$Api26Impl() {}

    public static float getCarrierFrequencyHz(android.location.GnssStatus gnssStatus, int value) {
        return gnssStatus.getCarrierFrequencyHz(value);
    }

    public static boolean hasCarrierFrequencyHz(android.location.GnssStatus gnssStatus, int value) {
        return gnssStatus.hasCarrierFrequencyHz(value);
    }
}
