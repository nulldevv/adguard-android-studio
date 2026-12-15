package lowered.io.sentry.android.core;

/** AppComponentsBreadcrumbsIntegration.java (io.sentry.android.core.AppComponentsBreadcrumbsIntegration) */
public final class AppComponentsBreadcrumbsIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "Context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).e = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JLandroid/content/res/Configuration;)V */
    public static void f(Object arg1, long arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) arg1).N(arg2, arg3);
        return;
    }

    /** i(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;JI)V */
    public static void i(Object arg1, long arg2, int arg3) throws Throwable {
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) arg1).T(arg2, arg3);
        return;
    }

    /** m(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;J)V */
    public static void m(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) arg1).S(arg2);
        return;
    }

    /** B(JLjava/lang/Integer;)V */
    public static void B(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init(arg1);
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    iA2 = 40;
                    if (iA1 >= iA2) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA1 = "level";
                    ((api.io.sentry.Breadcrumb) o0).n(oA1, arg2);
                case 5:
                    oA1 = "system";
                    ((api.io.sentry.Breadcrumb) o0).q(oA1);
                    oA1 = "device.event";
                    ((api.io.sentry.Breadcrumb) o0).m(oA1);
                    oA1 = "Low memory";
                    ((api.io.sentry.Breadcrumb) o0).p(oA1);
                    oA1 = "action";
                    oA2 = "LOW_MEMORY";
                    ((api.io.sentry.Breadcrumb) o0).n(oA1, oA2);
                    oA1 = api.io.sentry.SentryLevel.WARNING;
                    ((api.io.sentry.Breadcrumb) o0).o(oA1);
                    oA1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).i;
                    ((api.io.sentry.IHub) oA1).l(o0);
                case 6:
                    return;
            }
        }
    }

    /** J(Ljava/lang/Runnable;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        ((api.io.sentry.ISentryExecutorService) o0).submit(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Failed to submit app components breadcrumb task";
                    ((api.io.sentry.ILogger) o0).a(o1, arg1, o3, o2);
                case 4:
                    return;
            }
        }
    }

    /** N(JLandroid/content/res/Configuration;)V */
    public static void N(Object self, long arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).o(arg1, arg2);
        return;
    }

    /** S(J)V */
    public static void S(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).B(arg1, o0);
        return;
    }

    /** T(JI)V */
    public static void T(Object self, long arg1, int arg2) throws Throwable {
        Object oA3 = null;
        oA3 = api.java.lang.Integer.valueOf(arg2);
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).B(arg1, oA3);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).e;
                        ((api.android.content.Context) o1).unregisterComponentCallbacks(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "It was not possible to unregisterComponentCallbacks";
                    o5 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o4, o5);
                case 5:
                    o1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "AppComponentsBreadcrumbsIntegration removed.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                case 7:
                    return;
            }
        }
    }

    /** o(JLandroid/content/res/Configuration;)V */
    public static void o(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).e;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).orientation;
                    o0 = api.io.sentry.android.core.internal.util.DeviceOrientations.a(i0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.lang.Enum) o0).name();
                    o1 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o1);
                    block = 4; continue;
                case 3:
                    o0 = "undefined";
                case 4:
                    o1 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o1).$init(arg1);
                    oA1 = "navigation";
                    ((api.io.sentry.Breadcrumb) o1).q(oA1);
                    oA1 = "device.orientation";
                    ((api.io.sentry.Breadcrumb) o1).m(oA1);
                    oA1 = "position";
                    ((api.io.sentry.Breadcrumb) o1).n(oA1, o0);
                    oA1 = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o1).o(oA1);
                    oA1 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) oA1).$init();
                    oA2 = "android:configuration";
                    ((api.io.sentry.Hint) oA1).k(oA2, arg2);
                    oA2 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).i;
                    ((api.io.sentry.IHub) oA2).h(o1, oA1);
                case 5:
                    return;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        o2 = api.io.sentry.android.core.N.$allocate();
        ((api.io.sentry.android.core.N) o2).$init(self, l0, arg1);
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).J(o2);
        return;
    }

    /** onLowMemory()V */
    public static void onLowMemory(Object self) throws Throwable {
        Object o2 = null;
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        o2 = api.io.sentry.android.core.M.$allocate();
        ((api.io.sentry.android.core.M) o2).$init(self, l0);
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).J(o2);
        return;
    }

    /** onTrimMemory(I)V */
    public static void onTrimMemory(Object self, int arg1) throws Throwable {
        Object o2 = null;
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        o2 = api.io.sentry.android.core.O.$allocate();
        ((api.io.sentry.android.core.O) o2).$init(self, l0, arg1);
        ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).J(o2);
        return;
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
                    ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).i = arg1;
                    iA1 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    o0 = "SentryAndroidOptions is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j = arg1;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    i1 = ((api.io.sentry.android.core.SentryAndroidOptions) o1).isEnableAppComponentBreadcrumbs();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "AppComponentsBreadcrumbsIntegration enabled: %s";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableAppComponentBreadcrumbs();
                    if (iA1 == 0) { block = 8; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    try {
                        o1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).e;
                        ((api.android.content.Context) o1).registerComponentCallbacks(self);
                        o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o2 = "AppComponentsBreadcrumbsIntegration installed.";
                        o3 = new api.java.lang.Object[iA1];
                        ((api.io.sentry.ILogger) o1).c(o0, o2, o3);
                        o0 = "AppComponentsBreadcrumbs";
                        api.io.sentry.util.IntegrationUtils.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) self).j;
                    ((api.io.sentry.android.core.SentryAndroidOptions) o1).setEnableAppComponentBreadcrumbs(iA1);
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = "ComponentCallbacks2 is not available.";
                    arg1 = new api.java.lang.Object[iA1];
                    ((api.io.sentry.ILogger) arg2).a(o1, o0, o2, arg1);
                case 8:
                    return;
            }
        }
    }
}
