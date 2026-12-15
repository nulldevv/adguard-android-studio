package lowered.io.sentry.android.core;

/** NetworkBreadcrumbsIntegration.java (io.sentry.android.core.NetworkBreadcrumbsIntegration) */
public final class NetworkBreadcrumbsIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/android/core/T; */
    public Object i;
    /** Lio/sentry/ILogger; */
    public Object j;
    /** Ljava/lang/Object; */
    public Object k;
    public volatile boolean l;
    /** Lio/sentry/q2; */
    public Object m;
    /** Lio/sentry/android/core/NetworkBreadcrumbsIntegration$c; */
    public volatile Object n;

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).k = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "Context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).e = arg1;
        arg1 = "BuildInfoProvider is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).i = arg1;
        arg1 = "ILogger is required";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j = arg1;
        return;
    }

    /** D(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).e;
        return arg1;
    }

    /** K(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)Lio/sentry/ILogger; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).j;
        return arg1;
    }

    /** f(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).N();
        return;
    }

    /** i(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).l;
        return iA0;
    }

    /** n(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)Ljava/lang/Object; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).k;
        return arg1;
    }

    /** p(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;)Lio/sentry/android/core/T; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg1).i;
        return arg1;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).k;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).n;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).e;
                        o2 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                        o3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).i;
                        o4 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).n;
                        api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.j(o1, o2, o3, o4);
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "NetworkBreadcrumbsIntegration removed.";
                        i4 = 0;
                        o4 = null;
                        o4 = new api.java.lang.Object[i4];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).n = o1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).l = i0;
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).m;
                        o1 = "Options is required";
                        o0 = api.io.sentry.util.Objects.c(o0, o1);
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryOptions.class);
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.android.core.k0.$allocate();
                        ((api.io.sentry.android.core.k0) o1).$init(self);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error submitting NetworkBreadcrumbsIntegration task.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 4:
                    return;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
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
                    o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    i3 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableNetworkEventBreadcrumbs();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "NetworkBreadcrumbsIntegration enabled: %s";
                    ((api.io.sentry.ILogger) o1).c(o2, o4, o3);
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).m = arg2;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableNetworkEventBreadcrumbs();
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).i;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 24;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.Object[iA2];
                    o0 = "NetworkCallbacks need Android N+.";
                    ((api.io.sentry.ILogger) arg1).c(o2, o0, arg2);
                    return;
                case 6:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o1 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a.$allocate();
                        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) self).j;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error submitting NetworkBreadcrumbsIntegration task.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 9:
                    return;
            }
        }
    }
}
