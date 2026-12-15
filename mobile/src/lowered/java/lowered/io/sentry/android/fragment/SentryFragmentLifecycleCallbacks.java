package lowered.io.sentry.android.fragment;

/** SentryFragmentLifecycleCallbacks.kt (io.sentry.android.fragment.d) */
public final class SentryFragmentLifecycleCallbacks {
    /** Lio/sentry/android/fragment/d$a; */
    public static Object e;
    /** Lio/sentry/O; */
    public Object hub;
    /** Ljava/util/Set; */
    public Object filterFragmentLifecycleBreadcrumbs;
    public boolean enableAutoFragmentLifecycleTracing;
    /** Ljava/util/WeakHashMap; */
    public Object fragmentsWithOngoingTransactions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks$a) o0).$init(o1);
        api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks.e = o0;
        return;
    }

    /** <init>(Lio/sentry/O;Ljava/util/Set;Z)V */
    public static void initialize(Object self, Object hub, Object filterFragmentLifecycleBreadcrumbs, int enableAutoFragmentLifecycleTracing) throws Throwable {
        Object o0 = null;
        o0 = "hub";
        api.kotlin.jvm.internal.Intrinsics.g(hub, o0);
        o0 = "filterFragmentLifecycleBreadcrumbs";
        api.kotlin.jvm.internal.Intrinsics.g(filterFragmentLifecycleBreadcrumbs, o0);
        ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) self).$init();
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub = hub;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).filterFragmentLifecycleBreadcrumbs = filterFragmentLifecycleBreadcrumbs;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).enableAutoFragmentLifecycleTracing = enableAutoFragmentLifecycleTracing;
        hub = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) hub).$init();
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).fragmentsWithOngoingTransactions = hub;
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks.i(arg1, arg2);
        return;
    }

    /** b(Lio/sentry/android/fragment/d;Landroidx/fragment/app/Fragment;Lio/sentry/V;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks.g(arg1, arg2, arg3);
        return;
    }

    /** g(Lio/sentry/android/fragment/d;Landroidx/fragment/app/Fragment;Lio/sentry/V;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$fragment";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) arg1).d(arg2);
        ((api.io.sentry.IScope) arg3).q(arg1);
        return;
    }

    /** i(Lkotlin/jvm/internal/G;Lio/sentry/V;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$transaction";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = ((api.io.sentry.IScope) arg2).k();
        ((api.kotlin.jvm.internal.Ref$G) arg1).e = arg2;
        return;
    }

    /** c(Landroidx/fragment/app/Fragment;Lio/sentry/android/fragment/a;)V */
    public static void c(Object self, Object arg1, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).filterFragmentLifecycleBreadcrumbs;
                    i0 = ((api.java.util.Set) o0).contains(state);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init();
                    o1 = "navigation";
                    ((api.io.sentry.Breadcrumb) o0).q(o1);
                    o1 = "state";
                    state = ((api.io.sentry.android.fragment.FragmentLifecycleState) state).getBreadcrumbName();
                    ((api.io.sentry.Breadcrumb) o0).n(o1, state);
                    state = "screen";
                    o1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).d(arg1);
                    ((api.io.sentry.Breadcrumb) o0).n(state, o1);
                    state = "ui.fragment.lifecycle";
                    ((api.io.sentry.Breadcrumb) o0).m(state);
                    state = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o0).o(state);
                    state = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) state).$init();
                    o1 = "android:fragment";
                    ((api.io.sentry.Hint) state).k(o1, arg1);
                    arg1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub;
                    ((api.io.sentry.IHub) arg1).h(o0, state);
                    return;
            }
        }
    }

    /** d(Landroidx/fragment/app/Fragment;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) arg1).getSimpleName();
                    arg1 = "fragment.javaClass.simpleName";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** e()Z */
    public static int isPerformanceEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    i0 = ((api.io.sentry.SentryOptions) o0).isTracingEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).enableAutoFragmentLifecycleTracing;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** f(Landroidx/fragment/app/Fragment;)Z */
    public static int f(Object self, Object fragment) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).fragmentsWithOngoingTransactions;
        iA1 = ((api.java.util.WeakHashMap) o0).containsKey(fragment);
        return iA1;
    }

    /** h(Landroidx/fragment/app/Fragment;)V */
    public static void h(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).isPerformanceEnabled();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).f(fragment);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o0).$init();
                    o1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub;
                    o2 = api.io.sentry.android.fragment.c.$allocate();
                    ((api.io.sentry.android.fragment.c) o2).$init(o0);
                    ((api.io.sentry.IHub) o1).s(o2);
                    o1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).d(fragment);
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.ISpan.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = "ui.load";
                    o0 = ((api.io.sentry.ISpan) o0).v(o2, o1);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).fragmentsWithOngoingTransactions;
                    ((api.java.util.Map) o1).put(fragment, o0);
                    fragment = ((api.io.sentry.ISpan) o0).q();
                    o0 = "auto.ui.fragment";
                    ((api.io.sentry.SpanContext) fragment).m(o0);
                case 8:
                    return;
            }
        }
    }

    /** j(Landroidx/fragment/app/Fragment;)V */
    public static void j(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).isPerformanceEnabled();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).f(fragment);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).fragmentsWithOngoingTransactions;
                    o0 = ((api.java.util.WeakHashMap) o0).get(fragment);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.ISpan.class);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.io.sentry.ISpan) o0).r();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.io.sentry.SpanStatus.OK;
                case 6:
                    ((api.io.sentry.ISpan) o0).h(o1);
                    o0 = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).fragmentsWithOngoingTransactions;
                    fragment = ((api.java.util.WeakHashMap) o0).remove(fragment);
                    fragment = bridge.Runtime.cast(fragment, api.io.sentry.ISpan.class);
                case 7:
                    return;
            }
        }
    }

    /** onFragmentAttached(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V */
    public static void onFragmentAttached(Object self, Object fragmentManager, Object fragment, Object context) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.ATTACHED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V */
    public static void onFragmentCreated(Object self, Object fragmentManager, Object fragment, Object savedInstanceState) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    savedInstanceState = "fragmentManager";
                    api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, savedInstanceState);
                    fragmentManager = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
                    fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.CREATED;
                    ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
                    iA1 = ((api.androidx.fragment.app.Fragment) fragment).isAdded();
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    fragmentManager = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub;
                    fragmentManager = ((api.io.sentry.IHub) fragmentManager).v();
                    iA1 = ((api.io.sentry.SentryOptions) fragmentManager).isEnableScreenTracking();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    fragmentManager = ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).hub;
                    savedInstanceState = api.io.sentry.android.fragment.b.$allocate();
                    ((api.io.sentry.android.fragment.b) savedInstanceState).$init(self, fragment);
                    ((api.io.sentry.IHub) fragmentManager).s(savedInstanceState);
                case 3:
                    ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).h(fragment);
                case 4:
                    return;
            }
        }
    }

    /** onFragmentDestroyed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentDestroyed(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.DESTROYED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).j(fragment);
        return;
    }

    /** onFragmentDetached(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentDetached(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.DETACHED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentPaused(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentPaused(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.PAUSED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentResumed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentResumed(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.RESUMED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentSaveInstanceState(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V */
    public static void onFragmentSaveInstanceState(Object self, Object fragmentManager, Object fragment, Object outState) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = "outState";
        api.kotlin.jvm.internal.Intrinsics.g(outState, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.SAVE_INSTANCE_STATE;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentStarted(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentStarted(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.STARTED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).j(fragment);
        return;
    }

    /** onFragmentStopped(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentStopped(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.STOPPED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentViewCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onFragmentViewCreated(Object self, Object fragmentManager, Object fragment, Object view, Object savedInstanceState) throws Throwable {
        savedInstanceState = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, savedInstanceState);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_CREATED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }

    /** onFragmentViewDestroyed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentViewDestroyed(Object self, Object fragmentManager, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.g(fragmentManager, o0);
        fragmentManager = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, fragmentManager);
        fragmentManager = api.io.sentry.android.fragment.FragmentLifecycleState.VIEW_DESTROYED;
        ((api.io.sentry.android.fragment.SentryFragmentLifecycleCallbacks) self).c(fragment, fragmentManager);
        return;
    }
}
