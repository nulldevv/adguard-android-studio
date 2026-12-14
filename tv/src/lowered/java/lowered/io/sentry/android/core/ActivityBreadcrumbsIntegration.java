package lowered.io.sentry.android.core;

/** io.sentry.android.core.ActivityBreadcrumbsIntegration */
public final class ActivityBreadcrumbsIntegration {
    /** Landroid/app/Application; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;
    public boolean j;

    /** <init>(Landroid/app/Application;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "Application is required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).e = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).j;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).e;
                    ((api.android.app.Application) o0).unregisterActivityLifecycleCallbacks(self);
                    o0 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.O) o0).v();
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "ActivityBreadcrumbsIntegration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 3:
                    return;
            }
        }
    }

    /** f(Landroid/app/Activity;Ljava/lang/String;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.e.$allocate();
                    ((api.io.sentry.e) o0).$init();
                    o1 = "navigation";
                    ((api.io.sentry.e) o0).q(o1);
                    o1 = "state";
                    ((api.io.sentry.e) o0).n(o1, arg2);
                    arg2 = "screen";
                    o1 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).i(arg1);
                    ((api.io.sentry.e) o0).n(arg2, o1);
                    arg2 = "ui.lifecycle";
                    ((api.io.sentry.e) o0).m(arg2);
                    arg2 = api.io.sentry.h2.INFO;
                    ((api.io.sentry.e) o0).o(arg2);
                    arg2 = api.io.sentry.C.$allocate();
                    ((api.io.sentry.C) arg2).$init();
                    o1 = "android:activity";
                    ((api.io.sentry.C) arg2).k(o1, arg1);
                    arg1 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).i;
                    ((api.io.sentry.O) arg1).h(o0, arg2);
                    return;
            }
        }
    }

    /** i(Landroid/app/Activity;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getSimpleName();
        return arg1;
    }

    /** onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg2 = "created";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityDestroyed(Landroid/app/Activity;)V */
    public static void onActivityDestroyed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "destroyed";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityPaused(Landroid/app/Activity;)V */
    public static void onActivityPaused(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "paused";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityResumed(Landroid/app/Activity;)V */
    public static void onActivityResumed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "resumed";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V */
    public static void onActivitySaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg2 = "saveInstanceState";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityStarted(Landroid/app/Activity;)V */
    public static void onActivityStarted(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "started";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActivityStopped(Landroid/app/Activity;)V */
    public static void onActivityStopped(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "stopped";
                        ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).f(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "SentryAndroidOptions is required";
                    o0 = api.io.sentry.util.p.c(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    o1 = "Hub is required";
                    arg1 = api.io.sentry.util.p.c(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.O.class);
                    ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).i = arg1;
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableActivityLifecycleBreadcrumbs();
                    ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).j = iA1;
                    arg1 = ((api.io.sentry.q2) arg2).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
                    i1 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).j;
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "ActivityBreadcrumbsIntegration enabled: %s";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    iA1 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).j;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) self).e;
                    ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(self);
                    arg1 = ((api.io.sentry.q2) arg2).getLogger();
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.Object[iA2];
                    o1 = "ActivityBreadcrumbIntegration installed.";
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, arg2);
                    arg1 = "ActivityBreadcrumbs";
                    api.io.sentry.util.k.a(arg1);
                case 5:
                    return;
            }
        }
    }
}
