package lowered.androidx.core.app;

/** ActivityOptionsCompat.java (androidx.core.app.ActivityOptionsCompat$Api21Impl) */
public final class ActivityOptionsCompat$Api21Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** makeSceneTransitionAnimation(Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;)Landroid/app/ActivityOptions; */
    public static Object makeSceneTransitionAnimation(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.android.app.ActivityOptions.makeSceneTransitionAnimation(arg1, arg2, arg3);
        return arg1;
    }

    /** makeSceneTransitionAnimation(Landroid/app/Activity;[Landroid/util/Pair;)Landroid/app/ActivityOptions; */
    public static Object makeSceneTransitionAnimation$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.app.ActivityOptions.makeSceneTransitionAnimation(arg1, arg2);
        return arg1;
    }

    /** makeTaskLaunchBehind()Landroid/app/ActivityOptions; */
    public static Object makeTaskLaunchBehind() throws Throwable {
        Object o0 = null;
        o0 = api.android.app.ActivityOptions.makeTaskLaunchBehind();
        return o0;
    }
}
