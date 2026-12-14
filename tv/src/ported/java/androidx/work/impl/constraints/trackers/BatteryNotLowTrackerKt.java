package androidx.work.impl.constraints.trackers;

/** BatteryNotLowTracker.kt */
public final class BatteryNotLowTrackerKt {
    public static final float BATTERY_LOW_THRESHOLD = 0.15f;
    private static final String TAG;

    private BatteryNotLowTrackerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("BatteryNotLowTracker");
        kotlin.jvm.internal.p.e((Object) text, "tagWithPrefix(\"BatteryNotLowTracker\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.constraints.trackers.BatteryNotLowTrackerKt.TAG;
    }
}
