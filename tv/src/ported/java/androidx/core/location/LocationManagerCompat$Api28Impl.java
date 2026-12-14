package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$Api28Impl {
    private LocationManagerCompat$Api28Impl() {}

    public static String getGnssHardwareModelName(android.location.LocationManager locationManager) {
        return locationManager.getGnssHardwareModelName();
    }

    public static int getGnssYearOfHardware(android.location.LocationManager locationManager) {
        return locationManager.getGnssYearOfHardware();
    }

    public static boolean isLocationEnabled(android.location.LocationManager locationManager) {
        return locationManager.isLocationEnabled();
    }
}
