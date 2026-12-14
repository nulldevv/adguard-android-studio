package lowered.androidx.lifecycle;

/** androidx.lifecycle.ProcessLifecycleOwner$attach$1 */
public final class ProcessLifecycleOwner$attach$1 {
    /** Landroidx/lifecycle/ProcessLifecycleOwner; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/ProcessLifecycleOwner;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) self).this$0 = arg1;
        ((api.androidx.lifecycle.EmptyActivityLifecycleCallbacks) self).$init();
        return;
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "activity";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    iA2 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 29;
                    if (iA2 >= i0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.lifecycle.ReportFragment.Companion;
                    arg1 = ((api.androidx.lifecycle.ReportFragment$Companion) arg2).get(arg1);
                    arg2 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) self).this$0;
                    arg2 = api.androidx.lifecycle.ProcessLifecycleOwner.access$getInitializationListener$p(arg2);
                    ((api.androidx.lifecycle.ReportFragment) arg1).setProcessListener(arg2);
                case 2:
                    return;
            }
        }
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) self).this$0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).activityPaused$lifecycle_process_release();
        return;
    }

    /** onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityPreCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg2 = api.androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1.$allocate();
        o0 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) self).this$0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1) arg2).$init(o0);
        api.androidx.lifecycle.ProcessLifecycleOwner$Api29Impl.registerActivityLifecycleCallbacks(arg1, arg2);
        return;
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.androidx.lifecycle.ProcessLifecycleOwner$attach$1) self).this$0;
        ((api.androidx.lifecycle.ProcessLifecycleOwner) arg1).activityStopped$lifecycle_process_release();
        return;
    }
}
