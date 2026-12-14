package androidx.core.location;

/** Location.kt */
public final class LocationKt {
    private LocationKt() {}

    public static final double component1(android.location.Location location) {
        return location.getLatitude();
    }

    public static final double component2(android.location.Location location) {
        return location.getLongitude();
    }
}
