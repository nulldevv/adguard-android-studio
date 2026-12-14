package androidx.core.app;

/** ActivityOptionsCompat.java */
class ActivityOptionsCompat$ActivityOptionsCompatImpl extends androidx.core.app.ActivityOptionsCompat {
    private final android.app.ActivityOptions mActivityOptions;

    public ActivityOptionsCompat$ActivityOptionsCompatImpl(android.app.ActivityOptions activityOptions) {
        super();
        this.mActivityOptions = activityOptions;
    }

    public android.graphics.Rect getLaunchBounds() {
        android.app.ActivityOptions activityOptions = this.mActivityOptions;
        return androidx.core.app.ActivityOptionsCompat$Api24Impl.getLaunchBounds(activityOptions);
    }

    public void requestUsageTimeReport(android.app.PendingIntent pendingIntent) {
        android.app.ActivityOptions activityOptions = this.mActivityOptions;
        androidx.core.app.ActivityOptionsCompat$Api23Impl.requestUsageTimeReport(activityOptions, pendingIntent);
    }

    public androidx.core.app.ActivityOptionsCompat setLaunchBounds(android.graphics.Rect rect) {
        android.app.ActivityOptions activityOptions = this.mActivityOptions;
        android.app.ActivityOptions activityOptions2 = androidx.core.app.ActivityOptionsCompat$Api24Impl.setLaunchBounds(activityOptions, rect);
        androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl activityOptionsCompatImpl = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(activityOptions2);
        return activityOptionsCompatImpl;
    }

    public androidx.core.app.ActivityOptionsCompat setShareIdentityEnabled(boolean flag) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value >= 34) {
            android.app.ActivityOptions activityOptions = this.mActivityOptions;
            android.app.ActivityOptions activityOptions2 = androidx.core.app.ActivityOptionsCompat$Api34Impl.setShareIdentityEnabled(activityOptions, flag);
            androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl activityOptionsCompatImpl = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(activityOptions2);
            return activityOptionsCompatImpl;
        }
        return this;
    }

    public android.os.Bundle toBundle() {
        android.app.ActivityOptions activityOptions = this.mActivityOptions;
        return activityOptions.toBundle();
    }

    public void update(androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        boolean flag = activityOptionsCompat instanceof androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl;
        if (!flag) {
            return;
        }
        androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl activityOptionsCompatImpl = (androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) activityOptionsCompat;
        android.app.ActivityOptions activityOptions = this.mActivityOptions;
        android.app.ActivityOptions activityOptions2 = activityOptionsCompatImpl.mActivityOptions;
        activityOptions.update(activityOptions2);
    }
}
