package lowered.androidx.lifecycle;

/** ReportFragment.kt (androidx.lifecycle.ReportFragment) */
public final class ReportFragment {
    /** Landroidx/lifecycle/ReportFragment$Companion; */
    public static Object Companion;
    public static final String REPORT_FRAGMENT_TAG = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";
    /** Landroidx/lifecycle/ReportFragment$ActivityInitializationListener; */
    public Object processListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.ReportFragment$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).$init(o1);
        api.androidx.lifecycle.ReportFragment.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.Fragment) self).$init();
        return;
    }

    /** dispatch(Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void dispatch(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ReportFragment.Companion;
                    o1 = ((api.android.app.Fragment) self).getActivity();
                    o2 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(o1, event);
                case 2:
                    return;
            }
        }
    }

    /** dispatch$lifecycle_runtime_release(Landroid/app/Activity;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void dispatch$lifecycle_runtime_release(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).dispatch(arg1, arg2);
        return;
    }

    /** dispatchCreate(Landroidx/lifecycle/ReportFragment$ActivityInitializationListener;)V */
    public static void dispatchCreate(Object self, Object listener) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (listener == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.ReportFragment$ActivityInitializationListener) listener).onCreate();
                case 2:
                    return;
            }
        }
    }

    /** dispatchResume(Landroidx/lifecycle/ReportFragment$ActivityInitializationListener;)V */
    public static void dispatchResume(Object self, Object listener) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (listener == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.ReportFragment$ActivityInitializationListener) listener).onResume();
                case 2:
                    return;
            }
        }
    }

    /** dispatchStart(Landroidx/lifecycle/ReportFragment$ActivityInitializationListener;)V */
    public static void dispatchStart(Object self, Object listener) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (listener == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.ReportFragment$ActivityInitializationListener) listener).onStart();
                case 2:
                    return;
            }
        }
    }

    /** get(Landroid/app/Activity;)Landroidx/lifecycle/ReportFragment; */
    public static Object get(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        arg1 = ((api.androidx.lifecycle.ReportFragment$Companion) o0).getReportFragment(arg1);
        return arg1;
    }

    /** injectIfNeededIn(Landroid/app/Activity;)V */
    public static void injectIfNeededIn(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ReportFragment.Companion;
        ((api.androidx.lifecycle.ReportFragment$Companion) o0).injectIfNeededIn(arg1);
        return;
    }

    /** onActivityCreated(Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object savedInstanceState) throws Throwable {
        ((api.android.app.Fragment) self).$parent$onActivityCreated(savedInstanceState);
        savedInstanceState = ((api.androidx.lifecycle.ReportFragment) self).processListener;
        ((api.androidx.lifecycle.ReportFragment) self).dispatchCreate(savedInstanceState);
        savedInstanceState = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(savedInstanceState);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.app.Fragment) self).$parent$onDestroy();
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.ReportFragment) self).processListener = o0;
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Fragment) self).$parent$onPause();
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(o0);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Fragment) self).$parent$onResume();
        o0 = ((api.androidx.lifecycle.ReportFragment) self).processListener;
        ((api.androidx.lifecycle.ReportFragment) self).dispatchResume(o0);
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(o0);
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Fragment) self).$parent$onStart();
        o0 = ((api.androidx.lifecycle.ReportFragment) self).processListener;
        ((api.androidx.lifecycle.ReportFragment) self).dispatchStart(o0);
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(o0);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Fragment) self).$parent$onStop();
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        ((api.androidx.lifecycle.ReportFragment) self).dispatch(o0);
        return;
    }

    /** setProcessListener(Landroidx/lifecycle/ReportFragment$ActivityInitializationListener;)V */
    public static void setProcessListener(Object self, Object processListener) throws Throwable {
        ((api.androidx.lifecycle.ReportFragment) self).processListener = processListener;
        return;
    }
}
