package lowered.io.sentry.android.core;

/** AppLifecycleIntegration.java (io.sentry.android.core.AppLifecycleIntegration) */
public final class AppLifecycleIntegration {
    /** Lio/sentry/android/core/LifecycleWatcher; */
    public volatile Object e;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object i;
    /** Lio/sentry/android/core/i0; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.MainLooperHandler.$allocate();
        ((api.io.sentry.android.core.MainLooperHandler) o0).$init();
        ((api.io.sentry.android.core.AppLifecycleIntegration) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/android/core/i0;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.AppLifecycleIntegration) self).j = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/AppLifecycleIntegration;Lio/sentry/O;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.AppLifecycleIntegration) arg1).B(arg2);
        return;
    }

    /** i(Lio/sentry/android/core/AppLifecycleIntegration;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.io.sentry.android.core.AppLifecycleIntegration) arg1).o();
        return;
    }

    /** B(Lio/sentry/O;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.AppLifecycleIntegration) self).m(arg1);
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.androidx.lifecycle.ProcessLifecycleOwner.get();
                    o1 = ((api.androidx.lifecycle.LifecycleOwner) o1).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o1).removeObserver(o0);
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "AppLifecycleIntegration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.AppLifecycleIntegration) self).e = o0;
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.android.core.internal.util.AndroidMainThreadChecker.b();
                    i0 = ((api.io.sentry.android.core.internal.util.AndroidMainThreadChecker) o0).a();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.android.core.AppLifecycleIntegration) self).J();
                    block = 5; continue;
                case 4:
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).j;
                    o1 = api.io.sentry.android.core.P.$allocate();
                    ((api.io.sentry.android.core.P) o1).$init(self);
                    ((api.io.sentry.android.core.MainLooperHandler) o0).b(o1);
                case 5:
                    return;
            }
        }
    }

    /** m(Lio/sentry/O;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o7 = api.io.sentry.android.core.LifecycleWatcher.$allocate();
                    l3 = ((api.io.sentry.SentryOptions) o0).getSessionTrackingIntervalMillis();
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i5 = ((api.io.sentry.SentryOptions) o0).isEnableAutoSessionTracking();
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i6 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableAppLifecycleBreadcrumbs();
                    o1 = o7;
                    o2 = arg1;
                    ((api.io.sentry.android.core.LifecycleWatcher) o1).$init(o2, l3, i5, i6);
                    ((api.io.sentry.android.core.AppLifecycleIntegration) self).e = o7;
                case 3:
                    try {
                        arg1 = api.androidx.lifecycle.ProcessLifecycleOwner.get();
                        arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                        o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).e;
                        ((api.androidx.lifecycle.Lifecycle) arg1).addObserver(o0);
                        arg1 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = api.io.sentry.SentryLevel.DEBUG;
                        o1 = "AppLifecycleIntegration installed.";
                        i2 = 0;
                        o2 = null;
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg1).c(o0, o1, o2);
                        arg1 = "AppLifecycle";
                        api.io.sentry.util.IntegrationUtils.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.AppLifecycleIntegration) self).e = o0;
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "AppLifecycleIntegration failed to get Lifecycle and could not be installed.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 6:
                    return;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        ((api.io.sentry.android.core.AppLifecycleIntegration) self).J();
        return;
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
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
                    o0 = api.io.sentry.util.Objects.c(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.AppLifecycleIntegration) self).i = o0;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i2 = ((api.io.sentry.SentryOptions) o2).isEnableAutoSessionTracking();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "enableSessionTracking enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) o2).isEnableAppLifecycleBreadcrumbs();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "enableAppLifecycleBreadcrumbs enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i0 = ((api.io.sentry.SentryOptions) o0).isEnableAutoSessionTracking();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).i;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableAppLifecycleBreadcrumbs();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    try {
                        o0 = api.androidx.lifecycle.ProcessLifecycleOwner.Companion;
                        o0 = api.io.sentry.android.core.internal.util.AndroidMainThreadChecker.b();
                        i0 = ((api.io.sentry.android.core.internal.util.AndroidMainThreadChecker) o0).a();
                        if (i0 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.io.sentry.android.core.AppLifecycleIntegration) self).m(arg1);
                        block = 13; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.io.sentry.android.core.AppLifecycleIntegration) self).j;
                        o1 = api.io.sentry.android.core.Q.$allocate();
                        ((api.io.sentry.android.core.Q) o1).$init(self, arg1);
                        ((api.io.sentry.android.core.MainLooperHandler) o0).b(o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "AppLifecycleIntegration could not be installed";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o1 = "androidx.lifecycle is not available, AppLifecycleIntegration won\'t be installed";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 13:
                    return;
            }
        }
    }
}
