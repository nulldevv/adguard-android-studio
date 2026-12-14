package lowered.io.sentry.android.fragment;

/** io.sentry.android.fragment.d */
public final class d {
    /** Lio/sentry/android/fragment/d$a; */
    public static Object e;
    /** Lio/sentry/O; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    public boolean c;
    /** Ljava/util/WeakHashMap; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.fragment.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.fragment.d$a) o0).$init(o1);
        api.io.sentry.android.fragment.d.e = o0;
        return;
    }

    /** <init>(Lio/sentry/O;Ljava/util/Set;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "hub";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "filterFragmentLifecycleBreadcrumbs";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) self).$init();
        ((api.io.sentry.android.fragment.d) self).a = arg1;
        ((api.io.sentry.android.fragment.d) self).b = arg2;
        ((api.io.sentry.android.fragment.d) self).c = arg3;
        arg1 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) arg1).$init();
        ((api.io.sentry.android.fragment.d) self).d = arg1;
        return;
    }

    /** a(Lkotlin/jvm/internal/F;Lio/sentry/V;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.android.fragment.d.i(arg1, arg2);
        return;
    }

    /** b(Lio/sentry/android/fragment/d;Landroidx/fragment/app/Fragment;Lio/sentry/V;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.fragment.d.g(arg1, arg2, arg3);
        return;
    }

    /** g(Lio/sentry/android/fragment/d;Landroidx/fragment/app/Fragment;Lio/sentry/V;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "$fragment";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        arg1 = ((api.io.sentry.android.fragment.d) arg1).d(arg2);
        ((api.io.sentry.V) arg3).q(arg1);
        return;
    }

    /** i(Lkotlin/jvm/internal/F;Lio/sentry/V;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$transaction";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = ((api.io.sentry.V) arg2).k();
        ((api.kotlin.jvm.internal.F) arg1).e = arg2;
        return;
    }

    /** c(Landroidx/fragment/app/Fragment;Lio/sentry/android/fragment/a;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.fragment.d) self).b;
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.e.$allocate();
                    ((api.io.sentry.e) o0).$init();
                    o1 = "navigation";
                    ((api.io.sentry.e) o0).q(o1);
                    o1 = "state";
                    arg2 = ((api.io.sentry.android.fragment.a) arg2).getBreadcrumbName$sentry_android_fragment_release();
                    ((api.io.sentry.e) o0).n(o1, arg2);
                    arg2 = "screen";
                    o1 = ((api.io.sentry.android.fragment.d) self).d(arg1);
                    ((api.io.sentry.e) o0).n(arg2, o1);
                    arg2 = "ui.fragment.lifecycle";
                    ((api.io.sentry.e) o0).m(arg2);
                    arg2 = api.io.sentry.h2.INFO;
                    ((api.io.sentry.e) o0).o(arg2);
                    arg2 = api.io.sentry.C.$allocate();
                    ((api.io.sentry.C) arg2).$init();
                    o1 = "android:fragment";
                    ((api.io.sentry.C) arg2).k(o1, arg1);
                    arg1 = ((api.io.sentry.android.fragment.d) self).a;
                    ((api.io.sentry.O) arg1).h(o0, arg2);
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
                    api.kotlin.jvm.internal.p.e(o0, arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.fragment.d) self).a;
                    o0 = ((api.io.sentry.O) o0).v();
                    i0 = ((api.io.sentry.q2) o0).isTracingEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.d) self).c;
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
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.android.fragment.d) self).d;
        iA1 = ((api.java.util.WeakHashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** h(Landroidx/fragment/app/Fragment;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.fragment.d) self).e();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.d) self).f(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o0).$init();
                    o1 = ((api.io.sentry.android.fragment.d) self).a;
                    o2 = api.io.sentry.android.fragment.c.$allocate();
                    ((api.io.sentry.android.fragment.c) o2).$init(o0);
                    ((api.io.sentry.O) o1).s(o2);
                    o1 = ((api.io.sentry.android.fragment.d) self).d(arg1);
                    o0 = ((api.kotlin.jvm.internal.F) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.a0.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = "ui.load";
                    o0 = ((api.io.sentry.a0) o0).v(o2, o1);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.fragment.d) self).d;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    arg1 = ((api.io.sentry.a0) o0).q();
                    o0 = "auto.ui.fragment";
                    ((api.io.sentry.L2) arg1).m(o0);
                case 8:
                    return;
            }
        }
    }

    /** j(Landroidx/fragment/app/Fragment;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.fragment.d) self).e();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.fragment.d) self).f(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.android.fragment.d) self).d;
                    o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.a0.class);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.io.sentry.a0) o0).r();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.io.sentry.P2.OK;
                case 6:
                    ((api.io.sentry.a0) o0).h(o1);
                    o0 = ((api.io.sentry.android.fragment.d) self).d;
                    arg1 = ((api.java.util.WeakHashMap) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.a0.class);
                case 7:
                    return;
            }
        }
    }

    /** onFragmentAttached(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V */
    public static void onFragmentAttached(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = "context";
        api.kotlin.jvm.internal.p.f(arg3, arg1);
        arg1 = api.io.sentry.android.fragment.a.ATTACHED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V */
    public static void onFragmentCreated(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "fragmentManager";
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    arg1 = "fragment";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = api.io.sentry.android.fragment.a.CREATED;
                    ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
                    iA1 = ((api.androidx.fragment.app.Fragment) arg2).isAdded();
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.fragment.d) self).a;
                    arg1 = ((api.io.sentry.O) arg1).v();
                    iA1 = ((api.io.sentry.q2) arg1).isEnableScreenTracking();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.io.sentry.android.fragment.d) self).a;
                    arg3 = api.io.sentry.android.fragment.b.$allocate();
                    ((api.io.sentry.android.fragment.b) arg3).$init(self, arg2);
                    ((api.io.sentry.O) arg1).s(arg3);
                case 3:
                    ((api.io.sentry.android.fragment.d) self).h(arg2);
                case 4:
                    return;
            }
        }
    }

    /** onFragmentDestroyed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentDestroyed(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.DESTROYED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        ((api.io.sentry.android.fragment.d) self).j(arg2);
        return;
    }

    /** onFragmentDetached(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentDetached(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.DETACHED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentPaused(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentPaused(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.PAUSED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentResumed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentResumed(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.RESUMED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentSaveInstanceState(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V */
    public static void onFragmentSaveInstanceState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = "outState";
        api.kotlin.jvm.internal.p.f(arg3, arg1);
        arg1 = api.io.sentry.android.fragment.a.SAVE_INSTANCE_STATE;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentStarted(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentStarted(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.STARTED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        ((api.io.sentry.android.fragment.d) self).j(arg2);
        return;
    }

    /** onFragmentStopped(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentStopped(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.STOPPED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentViewCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onFragmentViewCreated(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, arg4);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = "view";
        api.kotlin.jvm.internal.p.f(arg3, arg1);
        arg1 = api.io.sentry.android.fragment.a.VIEW_CREATED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }

    /** onFragmentViewDestroyed(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onFragmentViewDestroyed(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "fragment";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.io.sentry.android.fragment.a.VIEW_DESTROYED;
        ((api.io.sentry.android.fragment.d) self).c(arg2, arg1);
        return;
    }
}
