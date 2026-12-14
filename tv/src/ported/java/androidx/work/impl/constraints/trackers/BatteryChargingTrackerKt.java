package androidx.work.impl.constraints.trackers;

/** BatteryChargingTracker.kt */
public final class BatteryChargingTrackerKt {
    private static final String TAG;

    private BatteryChargingTrackerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("BatteryChrgTracker");
        kotlin.jvm.internal.p.e((Object) text, "tagWithPrefix(\"BatteryChrgTracker\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.constraints.trackers.BatteryChargingTrackerKt.TAG;
    }
}
