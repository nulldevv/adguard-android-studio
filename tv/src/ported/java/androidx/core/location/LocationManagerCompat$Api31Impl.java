package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$Api31Impl {
    private LocationManagerCompat$Api31Impl() {}

    public static boolean hasProvider(android.location.LocationManager locationManager, String text) {
        return locationManager.hasProvider(text);
    }

    public static boolean registerGnssMeasurementsCallback(android.location.LocationManager locationManager, java.util.concurrent.Executor executor, android.location.GnssMeasurementsEvent.Callback callback) {
        return locationManager.registerGnssMeasurementsCallback(executor, callback);
    }

    public static void requestLocationUpdates(android.location.LocationManager locationManager, String text, android.location.LocationRequest locationRequest, java.util.concurrent.Executor executor, android.location.LocationListener locationListener) {
        locationManager.requestLocationUpdates(text, locationRequest, executor, locationListener);
    }
}
