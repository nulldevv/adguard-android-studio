package androidx.activity.result;

/** ActivityResultLauncher.kt */
public final class ActivityResultLauncherKt {
    private ActivityResultLauncherKt() {}

    public static final void launch(androidx.activity.result.ActivityResultLauncher activityResultLauncher, androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        activityResultLauncher.launch((Object) null, activityOptionsCompat);
    }

    public static void launch$default(androidx.activity.result.ActivityResultLauncher activityResultLauncher, androidx.core.app.ActivityOptionsCompat activityOptionsCompat, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            androidx.activity.result.ActivityResultLauncherKt.launch(activityResultLauncher, activityOptionsCompat);
            return;
        }
        androidx.activity.result.ActivityResultLauncherKt.launch(activityResultLauncher, (androidx.core.app.ActivityOptionsCompat) null);
    }

    public static final void launchUnit(androidx.activity.result.ActivityResultLauncher activityResultLauncher, androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        m6.E item = m6.E.a;
        activityResultLauncher.launch((Object) item, activityOptionsCompat);
    }

    public static void launchUnit$default(androidx.activity.result.ActivityResultLauncher activityResultLauncher, androidx.core.app.ActivityOptionsCompat activityOptionsCompat, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            androidx.activity.result.ActivityResultLauncherKt.launchUnit(activityResultLauncher, activityOptionsCompat);
            return;
        }
        androidx.activity.result.ActivityResultLauncherKt.launchUnit(activityResultLauncher, (androidx.core.app.ActivityOptionsCompat) null);
    }
}
