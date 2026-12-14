package androidx.navigation;

/** ActivityNavigatorExtras.kt */
public final class ActivityNavigatorExtrasKt {
    private ActivityNavigatorExtrasKt() {}

    public static final androidx.navigation.ActivityNavigator$Extras ActivityNavigatorExtras(androidx.core.app.ActivityOptionsCompat activityOptionsCompat, int value) {
        androidx.navigation.ActivityNavigator$Extras$Builder builder = new androidx.navigation.ActivityNavigator$Extras$Builder();
        if (activityOptionsCompat == null) {
            builder.addFlags(value);
            return builder.build();
        }
        builder.setActivityOptions(activityOptionsCompat);
        builder.addFlags(value);
        return builder.build();
    }

    public static androidx.navigation.ActivityNavigator$Extras ActivityNavigatorExtras$default(androidx.core.app.ActivityOptionsCompat activityOptionsCompat, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                return androidx.navigation.ActivityNavigatorExtrasKt.ActivityNavigatorExtras(activityOptionsCompat, value);
            }
            return androidx.navigation.ActivityNavigatorExtrasKt.ActivityNavigatorExtras(activityOptionsCompat, 0);
        }
        int value5 = (value2 & 2);
        if (value5 == 0) {
            return androidx.navigation.ActivityNavigatorExtrasKt.ActivityNavigatorExtras((androidx.core.app.ActivityOptionsCompat) null, value);
        }
        return androidx.navigation.ActivityNavigatorExtrasKt.ActivityNavigatorExtras((androidx.core.app.ActivityOptionsCompat) null, 0);
    }
}
