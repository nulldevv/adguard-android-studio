package androidx.core.location;

/** LocationRequestCompat.java */
class LocationRequestCompat$Api31Impl {
    private LocationRequestCompat$Api31Impl() {}

    public static android.location.LocationRequest toLocationRequest(androidx.core.location.LocationRequestCompat locationRequestCompat) {
        long value = locationRequestCompat.getIntervalMillis();
        android.location.LocationRequest.Builder builder = new android.location.LocationRequest.Builder(value);
        int value2 = locationRequestCompat.getQuality();
        android.location.LocationRequest.Builder builder2 = builder.setQuality(value2);
        long value3 = locationRequestCompat.getMinUpdateIntervalMillis();
        android.location.LocationRequest.Builder builder3 = builder2.setMinUpdateIntervalMillis(value3);
        long value4 = locationRequestCompat.getDurationMillis();
        android.location.LocationRequest.Builder builder4 = builder3.setDurationMillis(value4);
        int value5 = locationRequestCompat.getMaxUpdates();
        android.location.LocationRequest.Builder builder5 = builder4.setMaxUpdates(value5);
        float value6 = locationRequestCompat.getMinUpdateDistanceMeters();
        android.location.LocationRequest.Builder builder6 = builder5.setMinUpdateDistanceMeters(value6);
        long value7 = locationRequestCompat.getMaxUpdateDelayMillis();
        android.location.LocationRequest.Builder builder7 = builder6.setMaxUpdateDelayMillis(value7);
        return builder7.build();
    }
}
