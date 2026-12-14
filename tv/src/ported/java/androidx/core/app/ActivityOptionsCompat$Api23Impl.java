package androidx.core.app;

/** ActivityOptionsCompat.java */
class ActivityOptionsCompat$Api23Impl {
    private ActivityOptionsCompat$Api23Impl() {}

    public static android.app.ActivityOptions makeBasic() {
        return android.app.ActivityOptions.makeBasic();
    }

    public static android.app.ActivityOptions makeClipRevealAnimation(android.view.View view, int value, int value2, int value3, int value4) {
        return android.app.ActivityOptions.makeClipRevealAnimation(view, value, value2, value3, value4);
    }

    public static void requestUsageTimeReport(android.app.ActivityOptions activityOptions, android.app.PendingIntent pendingIntent) {
        activityOptions.requestUsageTimeReport(pendingIntent);
    }
}
