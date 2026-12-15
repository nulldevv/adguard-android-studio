package lowered.androidx.lifecycle;

/** ReportFragment.kt (androidx.lifecycle.ReportFragment$Companion) */
public final class ReportFragment$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ReportFragment$Companion) self).$init();
        return;
    }

    /** get$annotations(Landroid/app/Activity;)V */
    public static void get$annotations(Object arg1) throws Throwable {
        return;
    }

    /** dispatch$lifecycle_runtime_release(Landroid/app/Activity;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void dispatch(Object self, Object activity, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o0);
                    i0 = (activity instanceof api.androidx.lifecycle.LifecycleRegistryOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    activity = bridge.Runtime.cast(activity, api.androidx.lifecycle.LifecycleRegistryOwner.class);
                    activity = ((api.androidx.lifecycle.LifecycleRegistryOwner) activity).getLifecycle();
                    ((api.androidx.lifecycle.LifecycleRegistry) activity).handleLifecycleEvent(event);
                    return;
                case 2:
                    i0 = (activity instanceof api.androidx.lifecycle.LifecycleOwner ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    activity = bridge.Runtime.cast(activity, api.androidx.lifecycle.LifecycleOwner.class);
                    activity = ((api.androidx.lifecycle.LifecycleOwner) activity).getLifecycle();
                    i0 = (activity instanceof api.androidx.lifecycle.LifecycleRegistry ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    activity = bridge.Runtime.cast(activity, api.androidx.lifecycle.LifecycleRegistry.class);
                    ((api.androidx.lifecycle.LifecycleRegistry) activity).handleLifecycleEvent(event);
                case 5:
                    return;
            }
        }
    }

    /** get(Landroid/app/Activity;)Landroidx/lifecycle/ReportFragment; */
    public static Object getReportFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.app.Activity) arg1).getFragmentManager();
        o0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
        arg1 = ((api.android.app.FragmentManager) arg1).findFragmentByTag(o0);
        o0 = "null cannot be cast to non-null type androidx.lifecycle.ReportFragment";
        api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ReportFragment.class);
        return arg1;
    }

    /** injectIfNeededIn(Landroid/app/Activity;)V */
    public static void injectIfNeededIn(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ReportFragment$LifecycleCallbacks.Companion;
                    ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion) o0).registerIn(activity);
                case 2:
                    activity = ((api.android.app.Activity) activity).getFragmentManager();
                    o0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
                    o1 = ((api.android.app.FragmentManager) activity).findFragmentByTag(o0);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.app.FragmentManager) activity).beginTransaction();
                    o2 = api.androidx.lifecycle.ReportFragment.$allocate();
                    ((api.androidx.lifecycle.ReportFragment) o2).$init();
                    o0 = ((api.android.app.FragmentTransaction) o1).add(o2, o0);
                    ((api.android.app.FragmentTransaction) o0).commit();
                    ((api.android.app.FragmentManager) activity).executePendingTransactions();
                case 4:
                    return;
            }
        }
    }
}
