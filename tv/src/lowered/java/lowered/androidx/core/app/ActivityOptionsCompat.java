package lowered.androidx.core.app;

/** androidx.core.app.ActivityOptionsCompat */
public final class ActivityOptionsCompat {
    public static final String EXTRA_USAGE_TIME_REPORT = "android.activity.usage_time";
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES = "android.usage_time_packages";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** makeBasic()Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeBasic() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        o1 = api.androidx.core.app.ActivityOptionsCompat$Api23Impl.makeBasic();
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(o1);
        return o0;
    }

    /** makeClipRevealAnimation(Landroid/view/View;IIII)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeClipRevealAnimation(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        arg1 = api.androidx.core.app.ActivityOptionsCompat$Api23Impl.makeClipRevealAnimation(arg1, arg2, arg3, arg4, arg5);
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(arg1);
        return o0;
    }

    /** makeCustomAnimation(Landroid/content/Context;II)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeCustomAnimation(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        arg1 = api.android.app.ActivityOptions.makeCustomAnimation(arg1, arg2, arg3);
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(arg1);
        return o0;
    }

    /** makeScaleUpAnimation(Landroid/view/View;IIII)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeScaleUpAnimation(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        arg1 = api.android.app.ActivityOptions.makeScaleUpAnimation(arg1, arg2, arg3, arg4, arg5);
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(arg1);
        return o0;
    }

    /** makeSceneTransitionAnimation(Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeSceneTransitionAnimation(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        arg1 = api.androidx.core.app.ActivityOptionsCompat$Api21Impl.makeSceneTransitionAnimation(arg1, arg2, arg3);
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(arg1);
        return o0;
    }

    /** makeSceneTransitionAnimation(Landroid/app/Activity;[Landroidx/core/util/Pair;)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeSceneTransitionAnimation$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o0 = new api.android.util.Pair[i0];
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 5; continue; }
                case 3:
                    o2 = ((Object[]) arg2)[i1];
                    o3 = ((api.androidx.core.util.Pair) o2).first;
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o2 = ((api.androidx.core.util.Pair) o2).second;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.android.util.Pair.create(o3, o2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    arg2 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
                    arg1 = api.androidx.core.app.ActivityOptionsCompat$Api21Impl.makeSceneTransitionAnimation(arg1, o0);
                    ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** makeTaskLaunchBehind()Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeTaskLaunchBehind() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        o1 = api.androidx.core.app.ActivityOptionsCompat$Api21Impl.makeTaskLaunchBehind();
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(o1);
        return o0;
    }

    /** makeThumbnailScaleUpAnimation(Landroid/view/View;Landroid/graphics/Bitmap;II)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object makeThumbnailScaleUpAnimation(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.$allocate();
        arg1 = api.android.app.ActivityOptions.makeThumbnailScaleUpAnimation(arg1, arg2, arg3, arg4);
        ((api.androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) o0).$init(arg1);
        return o0;
    }

    /** getLaunchBounds()Landroid/graphics/Rect; */
    public static Object getLaunchBounds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** requestUsageTimeReport(Landroid/app/PendingIntent;)V */
    public static void requestUsageTimeReport(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setLaunchBounds(Landroid/graphics/Rect;)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object setLaunchBounds(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** setShareIdentityEnabled(Z)Landroidx/core/app/ActivityOptionsCompat; */
    public static Object setShareIdentityEnabled(Object self, int arg1) throws Throwable {
        return self;
    }

    /** toBundle()Landroid/os/Bundle; */
    public static Object toBundle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** update(Landroidx/core/app/ActivityOptionsCompat;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        return;
    }
}
