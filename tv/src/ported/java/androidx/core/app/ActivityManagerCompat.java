package androidx.core.app;

/** ActivityManagerCompat.java */
public final class ActivityManagerCompat {
    private ActivityManagerCompat() {}

    public static boolean isLowRamDevice(android.app.ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
