package androidx.activity.result;

/** ActivityResult.kt */
public final class ActivityResultKt {
    private ActivityResultKt() {}

    public static final int component1(androidx.activity.result.ActivityResult activityResult) {
        return activityResult.getResultCode();
    }

    public static final android.content.Intent component2(androidx.activity.result.ActivityResult activityResult) {
        return activityResult.getData();
    }
}
