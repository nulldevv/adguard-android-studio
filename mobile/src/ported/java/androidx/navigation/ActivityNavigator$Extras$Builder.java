package androidx.navigation;

/** ActivityNavigator.kt */
public final class ActivityNavigator$Extras$Builder {
    private androidx.core.app.ActivityOptionsCompat activityOptions;
    private int flags;

    public ActivityNavigator$Extras$Builder() {}

    public final androidx.navigation.ActivityNavigator$Extras$Builder addFlags(int value) {
        int value2 = this.flags;
        int value3 = (value | value2);
        this.flags = value3;
        return this;
    }

    public final androidx.navigation.ActivityNavigator$Extras build() {
        int value = this.flags;
        androidx.core.app.ActivityOptionsCompat activityOptionsCompat = this.activityOptions;
        return new androidx.navigation.ActivityNavigator$Extras(value, activityOptionsCompat);
    }

    public final androidx.navigation.ActivityNavigator$Extras$Builder setActivityOptions(androidx.core.app.ActivityOptionsCompat activityOptions) {
        kotlin.jvm.internal.p.g((Object) activityOptions, "activityOptions");
        this.activityOptions = activityOptions;
        return this;
    }
}
