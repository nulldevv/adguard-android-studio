package androidx.work.impl.constraints.trackers;

/** ConstraintTracker.kt */
public final class ConstraintTrackerKt {
    private static final String TAG;

    private ConstraintTrackerKt() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("ConstraintTracker");
        kotlin.jvm.internal.p.e((Object) text, "tagWithPrefix(\"ConstraintTracker\")");
        TAG = text;
    }

    public static final String access$getTAG$p() {
        return androidx.work.impl.constraints.trackers.ConstraintTrackerKt.TAG;
    }
}
