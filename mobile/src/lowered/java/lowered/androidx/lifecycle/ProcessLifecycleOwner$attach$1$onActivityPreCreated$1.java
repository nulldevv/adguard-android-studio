package lowered.androidx.lifecycle;

/** androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1 */
public final class ProcessLifecycleOwner$attach$1$onActivityPreCreated$1 {
    /** Landroidx/lifecycle/ProcessLifecycleOwner; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/ProcessLifecycleOwner;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1) self).this$0 = arg1;
        ((api.androidx.lifecycle.EmptyActivityLifecycleCallbacks) self).$init();
        return;
    }

    /** onActivityPostResumed(Landroid/app/Activity;)V */
    public static void onActivityPostResumed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1) self).this$0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).activityResumed$lifecycle_process_release();
        return;
    }

    /** onActivityPostStarted(Landroid/app/Activity;)V */
    public static void onActivityPostStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1) self).this$0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).activityStarted$lifecycle_process_release();
        return;
    }
}
