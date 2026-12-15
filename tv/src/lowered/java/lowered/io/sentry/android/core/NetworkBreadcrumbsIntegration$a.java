package lowered.io.sentry.android.core;

/** NetworkBreadcrumbsIntegration.java (io.sentry.android.core.NetworkBreadcrumbsIntegration$a) */
public final class NetworkBreadcrumbsIntegration$a {
    /** Lio/sentry/O; */
    public Object e;
    /** Lio/sentry/q2; */
    public Object i;
    /** Lio/sentry/android/core/NetworkBreadcrumbsIntegration; */
    public Object j;

    /** <init>(Lio/sentry/android/core/NetworkBreadcrumbsIntegration;Lio/sentry/O;Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j = arg1;
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).e = arg2;
        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).i = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                    i0 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.i(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                    o0 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.m(o0);
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o2 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration$c.$allocate();
                        o3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).e;
                        o4 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o4 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.o(o4);
                        o5 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).i;
                        o5 = ((api.io.sentry.SentryOptions) o5).getDateProvider();
                        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$c) o2).$init(o3, o4, o5);
                        ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) o1).n = o2;
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o1 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.B(o1);
                        o2 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o2 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.J(o2);
                        o3 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o3 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.o(o3);
                        o4 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o4 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) o4).n;
                        i1 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.i(o1, o2, o3, o4);
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o1 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.J(o1);
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "NetworkBreadcrumbsIntegration installed.";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                        o1 = "NetworkBreadcrumbs";
                        api.io.sentry.util.IntegrationUtils.a(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration$a) self).j;
                        o1 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.J(o1);
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "NetworkBreadcrumbsIntegration not installed.";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) o1;
            }
        }
    }
}
