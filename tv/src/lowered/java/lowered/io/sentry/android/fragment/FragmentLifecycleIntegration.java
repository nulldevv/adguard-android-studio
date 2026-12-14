package lowered.io.sentry.android.fragment;

/** io.sentry.android.fragment.FragmentLifecycleIntegration */
public final class FragmentLifecycleIntegration {
    /** Landroid/app/Application; */
    public Object e;
    /** Ljava/util/Set; */
    public Object i;
    public boolean j;
    /** Lio/sentry/O; */
    public Object k;
    /** Lio/sentry/q2; */
    public Object l;

    /** <init>(Landroid/app/Application;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "application";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.io.sentry.android.fragment.a.Companion;
        o0 = ((api.io.sentry.android.fragment.a$a) o0).a();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).$init(arg1, o0, i1);
        return;
    }

    /** <init>(Landroid/app/Application;Ljava/util/Set;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "application";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "filterFragmentLifecycleBreadcrumbs";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).e = arg1;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).i = arg2;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).j = arg3;
        return;
    }

    /** <init>(Landroid/app/Application;ZZ)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "application";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.io.sentry.android.fragment.a.Companion;
                    o0 = ((api.io.sentry.android.fragment.a$a) o0).a();
                    if (arg2 == 0) { block = 2; continue; }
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
                    ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).$init(arg1, o0, arg3);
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
                    o0 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).e;
                    ((api.android.app.Application) o0).unregisterActivityLifecycleCallbacks(self);
                    o0 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "options";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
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
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "activity";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    iA2 = (arg1 instanceof api.androidx.fragment.app.FragmentActivity ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentActivity.class);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 == null) { block = 9; continue; }
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentActivity) arg1).getSupportFragmentManager();
                    if (arg1 == null) { block = 9; continue; }
                case 5:
                    arg2 = api.io.sentry.android.fragment.d.$allocate();
                    o1 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).k;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = "hub";
                    api.kotlin.jvm.internal.p.w(o1);
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    o1 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).i;
                    i2 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).j;
                    ((api.io.sentry.android.fragment.d) arg2).$init(o0, o1, i2);
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManager) arg1).registerFragmentLifecycleCallbacks(arg2, i0);
                case 9:
                    return;
            }
        }
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "outState";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        return;
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "hub";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "options";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).k = arg1;
        ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).l = arg2;
        arg1 = ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) self).e;
        ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(self);
        arg1 = ((api.io.sentry.q2) arg2).getLogger();
        arg2 = api.io.sentry.h2.DEBUG;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        o1 = "FragmentLifecycleIntegration installed.";
        ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
        arg1 = "FragmentLifecycle";
        api.io.sentry.util.k.a(arg1);
        arg1 = api.io.sentry.f2.c();
        arg2 = "maven:io.sentry:sentry-android-fragment";
        o0 = "7.18.0";
        ((api.io.sentry.f2) arg1).b(arg2, o0);
        return;
    }
}
