package androidx.core.location;

/** LocationCompat.java */
class LocationCompat$Api34Impl {
    private LocationCompat$Api34Impl() {}

    public static float getMslAltitudeAccuracyMeters(android.location.Location location) {
        return location.getMslAltitudeAccuracyMeters();
    }

    public static double getMslAltitudeMeters(android.location.Location location) {
        return location.getMslAltitudeMeters();
    }

    public static boolean hasMslAltitude(android.location.Location location) {
        return location.hasMslAltitude();
    }

    public static boolean hasMslAltitudeAccuracy(android.location.Location location) {
        return location.hasMslAltitudeAccuracy();
    }

    public static void removeMslAltitude(android.location.Location location) {
        location.removeMslAltitude();
    }

    public static void removeMslAltitudeAccuracy(android.location.Location location) {
        location.removeMslAltitudeAccuracy();
    }

    public static void setMslAltitudeAccuracyMeters(android.location.Location location, float value) {
        location.setMslAltitudeAccuracyMeters(value);
    }

    public static void setMslAltitudeMeters(android.location.Location location, double value) {
        location.setMslAltitudeMeters(value);
    }
}
