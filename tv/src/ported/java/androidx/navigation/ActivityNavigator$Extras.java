package androidx.navigation;

/** ActivityNavigator.kt */
public final class ActivityNavigator$Extras implements androidx.navigation.Navigator$Extras {
    private final androidx.core.app.ActivityOptionsCompat activityOptions;
    private final int flags;

    public ActivityNavigator$Extras(int value, androidx.core.app.ActivityOptionsCompat activityOptionsCompat) {
        this.flags = value;
        this.activityOptions = activityOptionsCompat;
    }

    public final androidx.core.app.ActivityOptionsCompat getActivityOptions() {
        return this.activityOptions;
    }

    public final int getFlags() {
        return this.flags;
    }
}
