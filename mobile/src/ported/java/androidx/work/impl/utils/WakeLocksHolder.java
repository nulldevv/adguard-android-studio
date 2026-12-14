package androidx.work.impl.utils;

/** WakeLocks.kt */
final class WakeLocksHolder {
    public static final androidx.work.impl.utils.WakeLocksHolder INSTANCE;
    private static final java.util.WeakHashMap wakeLocks;

    static {
        androidx.work.impl.utils.WakeLocksHolder wakeLocksHolder = new androidx.work.impl.utils.WakeLocksHolder();
        INSTANCE = wakeLocksHolder;
        java.util.WeakHashMap weakHashMap = new java.util.WeakHashMap();
        wakeLocks = weakHashMap;
    }

    private WakeLocksHolder() {}

    public final java.util.WeakHashMap getWakeLocks() {
        return androidx.work.impl.utils.WakeLocksHolder.wakeLocks;
    }
}
