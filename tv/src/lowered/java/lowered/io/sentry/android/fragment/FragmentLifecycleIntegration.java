package lowered.io.sentry.android.fragment;

/** FragmentLifecycleIntegration.kt (io.sentry.android.fragment.FragmentLifecycleIntegration) */
public final class FragmentLifecycleIntegration {
    /** Landroid/app/Application; */
    public Object application;
    /** Ljava/util/Set; */
    public Object filterFragmentLifecycleBreadcrumbs;
    public boolean enableAutoFragmentLifecycleTracing;
    /** Lio/sentry/O; */
    public Object hub;
    /** Lio/sentry/q2; */
    public Object options;

    /** <init>(Landroid/app/Application;)V */
    public static void initialize(Object self, Object application) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "application";
        api.kotlin.jvm.internal.Intrinsics.f(application, o0);
        o0 = api.io.sentry.android.fragment.FragmentLifecycleState.Companion;
        o0 = ((api.io.sentry.android.fragment.FragmentLifecycleState$a) o0).a();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).$init(application, o0, i1);
        return;
    }

    /** <init>(Landroid/app/Application;Ljava/util/Set;Z)V */
    public static void initialize$2(Object self, Object application, Object filterFragmentLifecycleBreadcrumbs, int enableAutoFragmentLifecycleTracing) throws Throwable {
        Object o0 = null;
        o0 = "application";
        api.kotlin.jvm.internal.Intrinsics.f(application, o0);
        o0 = "filterFragmentLifecycleBreadcrumbs";
        api.kotlin.jvm.internal.Intrinsics.f(filterFragmentLifecycleBreadcrumbs, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).application = application;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).filterFragmentLifecycleBreadcrumbs = filterFragmentLifecycleBreadcrumbs;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).enableAutoFragmentLifecycleTracing = enableAutoFragmentLifecycleTracing;
        return;
    }

    /** <init>(Landroid/app/Application;ZZ)V */
    public static void initialize$3(Object self, Object application, int enableFragmentLifecycleBreadcrumbs, int enableAutoFragmentLifecycleTracing) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "application";
                    api.kotlin.jvm.internal.Intrinsics.f(application, o0);
                    o0 = api.io.sentry.android.fragment.FragmentLifecycleState.Companion;
                    o0 = ((api.io.sentry.android.fragment.FragmentLifecycleState$a) o0).a();
                    if (enableFragmentLifecycleBreadcrumbs == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.n6.V.d();
                case 5:
                    ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).$init(application, o0, enableAutoFragmentLifecycleTracing);
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).application;
                    ((api.android.app.Application) o0).unregisterActivityLifecycleCallbacks(self);
                    o0 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).options;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "FragmentLifecycleIntegration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 4:
                    return;
            }
        }
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object activity, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    savedInstanceState = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, savedInstanceState);
                    iA2 = (activity instanceof api.androidx.fragment.app.FragmentActivity ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    activity = bridge.Runtime.cast(activity, api.androidx.fragment.app.FragmentActivity.class);
                    block = 3; continue;
                case 2:
                    activity = o0;
                case 3:
                    if (activity == null) { block = 9; continue; }
                case 4:
                    activity = ((api.androidx.fragment.app.FragmentActivity) activity).getSupportFragmentManager();
                    if (activity == null) { block = 9; continue; }
                case 5:
                    savedInstanceState = api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks.$allocate();
                    o1 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).hub;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = "hub";
                    api.kotlin.jvm.internal.Intrinsics.w(o1);
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    o1 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).filterFragmentLifecycleBreadcrumbs;
                    i2 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).enableAutoFragmentLifecycleTracing;
                    ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) savedInstanceState).$init(o0, o1, i2);
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManager) activity).registerFragmentLifecycleCallbacks(savedInstanceState, i0);
                case 9:
                    return;
            }
        }
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        return;
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        return;
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        return;
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object activity, Object outState) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        activity = "outState";
        api.kotlin.jvm.internal.Intrinsics.f(outState, activity);
        return;
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        return;
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        return;
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object hub, Object options) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "hub";
        api.kotlin.jvm.internal.Intrinsics.f(hub, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.f(options, o0);
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).hub = hub;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).options = options;
        hub = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).application;
        ((api.android.app.Application) hub).registerActivityLifecycleCallbacks(self);
        hub = ((api.io.sentry.SentryOptions) options).getLogger();
        options = api.io.sentry.SentryLevel.DEBUG;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        o1 = "FragmentLifecycleIntegration installed.";
        ((api.io.sentry.ILogger) hub).c(options, o1, o0);
        hub = "FragmentLifecycle";
        api.io.sentry.util.IntegrationUtils.a(hub);
        hub = api.io.sentry.SentryIntegrationPackageStorage.c();
        options = "maven:io.sentry:sentry-android-fragment";
        o0 = "7.18.0";
        ((api.io.sentry.SentryIntegrationPackageStorage) hub).b(options, o0);
        return;
    }
}
