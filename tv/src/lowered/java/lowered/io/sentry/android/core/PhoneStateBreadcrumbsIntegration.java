package lowered.io.sentry.android.core;

/** PhoneStateBreadcrumbsIntegration.java (io.sentry.android.core.PhoneStateBreadcrumbsIntegration) */
public final class PhoneStateBreadcrumbsIntegration {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object i;
    /** Lio/sentry/android/core/PhoneStateBreadcrumbsIntegration$a; */
    public Object j;
    /** Landroid/telephony/TelephonyManager; */
    public Object k;
    public boolean l;
    /** Ljava/lang/Object; */
    public Object m;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).l = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).m = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "Context is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).e = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/PhoneStateBreadcrumbsIntegration;Lio/sentry/O;Lio/sentry/q2;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) arg1).i(arg2, arg3);
        return;
    }

    /** i(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).l;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).m(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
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
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).m;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).l = i1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).k;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).j;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.android.telephony.TelephonyManager) o0).listen(o1, i2);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).j = o0;
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).i;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "PhoneStateBreadcrumbsIntegration removed.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 6:
                    return;
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }

    /** m(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).e;
                    o1 = "phone";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.telephony.TelephonyManager.class);
                    ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).k = o0;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration$a.$allocate();
                        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration$a) o0).$init(arg1);
                        ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).j = o0;
                        arg1 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).k;
                        i2 = 32;
                        ((api.android.telephony.TelephonyManager) arg1).listen(o0, i2);
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o0 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "PhoneStateBreadcrumbsIntegration installed.";
                        o3 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg1).c(o0, o2, o3);
                        arg1 = "PhoneStateBreadcrumbs";
                        api.io.sentry.util.IntegrationUtils.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o2 = "TelephonyManager is not available or ready to use.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).a(o0, arg1, o2, o1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    o0 = "TelephonyManager is not available";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                case 5:
                    return;
            }
        }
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
                    ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).i = o0;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).i;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) o2).isEnableSystemEventBreadcrumbs();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "enableSystemEventBreadcrumbs enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).i;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableSystemEventBreadcrumbs();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) self).e;
                    o1 = "android.permission.READ_PHONE_STATE";
                    i0 = api.io.sentry.android.core.internal.util.Permissions.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o1 = api.io.sentry.android.core.o0.$allocate();
                        ((api.io.sentry.android.core.o0) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Failed to start PhoneStateBreadcrumbsIntegration on executor thread.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 8:
                    return;
            }
        }
    }
}
