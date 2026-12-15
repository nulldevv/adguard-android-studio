package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl;
import androidx.core.app.ActivityOptionsCompat$Api21Impl;
import androidx.core.app.ActivityOptionsCompat$Api23Impl;
import androidx.core.util.Pair;

public class ActivityOptionsCompat {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    public static ActivityOptionsCompat makeBasic() {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptionsCompat$Api23Impl.makeBasic());
    }

    public static ActivityOptionsCompat makeClipRevealAnimation(View view, int number, int number2, int number3, int number4) {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptionsCompat$Api23Impl.makeClipRevealAnimation(view, number, number2, number3, number4));
    }

    public static ActivityOptionsCompat makeCustomAnimation(Context context, int number, int number2) {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptions.makeCustomAnimation(context, number, number2));
    }

    public static ActivityOptionsCompat makeScaleUpAnimation(View view, int number, int number2, int number3, int number4) {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptions.makeScaleUpAnimation(view, number, number2, number3, number4));
    }

    public static ActivityOptionsCompat makeSceneTransitionAnimation(Activity activity, View view, String text) {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptionsCompat$Api21Impl.makeSceneTransitionAnimation(activity, view, text));
    }

    public static ActivityOptionsCompat makeSceneTransitionAnimation(Activity activity, Pair... value) {
        android.util.Pair[] values;
        if (value != null) {
            android.util.Pair[] values2 = new android.util.Pair[value.length];
            int number = 0;

            while (true) {
                values = values2;
                if (number >= value.length) {
                    break;
                }

                Pair pair = value[number];
                values2[number] = android.util.Pair.create((View)pair.first, (String)pair.second);
                number++;
            }
        } else {
            values = null;
        }

        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptionsCompat$Api21Impl.makeSceneTransitionAnimation(activity, values));
    }

    public static ActivityOptionsCompat makeTaskLaunchBehind() {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptionsCompat$Api21Impl.makeTaskLaunchBehind());
    }

    public static ActivityOptionsCompat makeThumbnailScaleUpAnimation(View view, Bitmap bitmap, int number, int number2) {
        return new ActivityOptionsCompat$ActivityOptionsCompatImpl(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, number, number2));
    }

    public Rect getLaunchBounds() {
        return null;
    }

    public void requestUsageTimeReport(PendingIntent pendingIntent) {
    }

    public ActivityOptionsCompat setLaunchBounds(Rect rect) {
        return this;
    }

    public ActivityOptionsCompat setShareIdentityEnabled(boolean flag) {
        return this;
    }

    public Bundle toBundle() {
        return null;
    }

    public void update(ActivityOptionsCompat activityOptionsCompat) {
    }
}
