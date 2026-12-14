package androidx.core.location;

/** LocationCompat.java */
class LocationCompat$Api29Impl {
    private LocationCompat$Api29Impl() {}

    public static void removeBearingAccuracy(android.location.Location location) {
        boolean flag = location.hasBearingAccuracy();
        if (flag) {
            double value = location.getElapsedRealtimeUncertaintyNanos();
            androidx.core.location.LocationCompat$Api28Impl.removeBearingAccuracy(location);
            location.setElapsedRealtimeUncertaintyNanos(value);
            return;
        }
    }

    public static void removeSpeedAccuracy(android.location.Location location) {
        boolean flag = location.hasSpeedAccuracy();
        if (flag) {
            double value = location.getElapsedRealtimeUncertaintyNanos();
            androidx.core.location.LocationCompat$Api28Impl.removeSpeedAccuracy(location);
            location.setElapsedRealtimeUncertaintyNanos(value);
            return;
        }
    }

    public static void removeVerticalAccuracy(android.location.Location location) {
        boolean flag = location.hasVerticalAccuracy();
        if (flag) {
            double value = location.getElapsedRealtimeUncertaintyNanos();
            androidx.core.location.LocationCompat$Api28Impl.removeVerticalAccuracy(location);
            location.setElapsedRealtimeUncertaintyNanos(value);
            return;
        }
    }
}
