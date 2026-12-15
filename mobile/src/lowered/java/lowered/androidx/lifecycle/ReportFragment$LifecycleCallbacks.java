package lowered.androidx.lifecycle;

/** ReportFragment.kt (androidx.lifecycle.ReportFragment$LifecycleCallbacks) */
public final class ReportFragment$LifecycleCallbacks {
    /** Landroidx/lifecycle/ReportFragment$LifecycleCallbacks$Companion; */
    public static Object Companion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion) o0).$init(o1);
        api.androidx.lifecycle.ReportFragment$LifecycleCallbacks.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** registerIn(Landroid/app/Activity;)V */
    public static void registerIn(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ReportFragment$LifecycleCallbacks.Companion;
        ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion) o0).registerIn(arg1);
        return;
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object activity, Object bundle) throws Throwable {
        bundle = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, bundle);
        return;
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        return;
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        return;
    }

    /** onActivityPostCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityPostCreated(Object self, Object activity, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        savedInstanceState = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, savedInstanceState);
        savedInstanceState = api.androidx.lifecycle.ReportFragment.Companion;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        ((api.androidx.lifecycle.ReportFragment$Companion) savedInstanceState).dispatch(activity, o0);
        return;
    }

    /** onActivityPostResumed(Landroid/app/Activity;)V */
    public static void onActivityPostResumed(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(activity, o1);
        return;
    }

    /** onActivityPostStarted(Landroid/app/Activity;)V */
    public static void onActivityPostStarted(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(activity, o1);
        return;
    }

    /** onActivityPreDestroyed(Landroid/app/Activity;)V */
    public static void onActivityPreDestroyed(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(activity, o1);
        return;
    }

    /** onActivityPrePaused(Landroid/app/Activity;)V */
    public static void onActivityPrePaused(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(activity, o1);
        return;
    }

    /** onActivityPreStopped(Landroid/app/Activity;)V */
    public static void onActivityPreStopped(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(activity, o1);
        return;
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        return;
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object activity, Object bundle) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        activity = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, activity);
        return;
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        return;
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        return;
    }
}
