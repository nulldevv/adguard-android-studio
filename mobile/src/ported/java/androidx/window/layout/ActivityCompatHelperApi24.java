package androidx.window.layout;

/** ActivityCompatHelper.kt */
public final class ActivityCompatHelperApi24 {
    public static final androidx.window.layout.ActivityCompatHelperApi24 INSTANCE;

    static {
        androidx.window.layout.ActivityCompatHelperApi24 activityCompatHelperApi24 = new androidx.window.layout.ActivityCompatHelperApi24();
        INSTANCE = activityCompatHelperApi24;
    }

    private ActivityCompatHelperApi24() {}

    public final boolean isInMultiWindowMode(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        return activity.isInMultiWindowMode();
    }
}
