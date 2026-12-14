package lowered.androidx.lifecycle;

/** androidx.lifecycle.ReportFragment$Companion */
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
    public static void dispatch$lifecycle_runtime_release(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.androidx.lifecycle.LifecycleRegistryOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleRegistryOwner.class);
                    arg1 = ((api.androidx.lifecycle.LifecycleRegistryOwner) arg1).getLifecycle();
                    ((api.androidx.lifecycle.LifecycleRegistry) arg1).handleLifecycleEvent(arg2);
                    return;
                case 2:
                    i0 = (arg1 instanceof api.androidx.lifecycle.LifecycleOwner ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleOwner.class);
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    i0 = (arg1 instanceof api.androidx.lifecycle.LifecycleRegistry ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleRegistry.class);
                    ((api.androidx.lifecycle.LifecycleRegistry) arg1).handleLifecycleEvent(arg2);
                case 5:
                    return;
            }
        }
    }

    /** get(Landroid/app/Activity;)Landroidx/lifecycle/ReportFragment; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.android.app.Activity) arg1).getFragmentManager();
        o0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
        arg1 = ((api.android.app.FragmentManager) arg1).findFragmentByTag(o0);
        o0 = "null cannot be cast to non-null type androidx.lifecycle.ReportFragment";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ReportFragment.class);
        return arg1;
    }

    /** injectIfNeededIn(Landroid/app/Activity;)V */
    public static void injectIfNeededIn(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ReportFragment$LifecycleCallbacks.Companion;
                    ((api.androidx.lifecycle.ReportFragment$LifecycleCallbacks$Companion) o0).registerIn(arg1);
                case 2:
                    arg1 = ((api.android.app.Activity) arg1).getFragmentManager();
                    o0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
                    o1 = ((api.android.app.FragmentManager) arg1).findFragmentByTag(o0);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.app.FragmentManager) arg1).beginTransaction();
                    o2 = api.androidx.lifecycle.ReportFragment.$allocate();
                    ((api.androidx.lifecycle.ReportFragment) o2).$init();
                    o0 = ((api.android.app.FragmentTransaction) o1).add(o2, o0);
                    ((api.android.app.FragmentTransaction) o0).commit();
                    ((api.android.app.FragmentManager) arg1).executePendingTransactions();
                case 4:
                    return;
            }
        }
    }
}
