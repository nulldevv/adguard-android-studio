package androidx.core.view;

/** VelocityTrackerCompat.java */
class VelocityTrackerCompat$Api34Impl {
    private VelocityTrackerCompat$Api34Impl() {}

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int value) {
        return velocityTracker.getAxisVelocity(value);
    }

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int value, int value2) {
        return velocityTracker.getAxisVelocity(value, value2);
    }

    public static boolean isAxisSupported(android.view.VelocityTracker velocityTracker, int value) {
        return velocityTracker.isAxisSupported(value);
    }
}
