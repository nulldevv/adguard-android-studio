package lowered.io.sentry.android.core;

/** AnrV2Integration.java (io.sentry.android.core.AnrV2Integration) */
public final class AnrV2Integration {
    public static long k;
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/transport/p; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.DAYS;
        l1 = 91L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.io.sentry.android.core.AnrV2Integration.k = l0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.transport.CurrentDateProvider.b();
        ((api.io.sentry.android.core.AnrV2Integration) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/transport/p;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.AnrV2Integration) self).e = arg1;
        ((api.io.sentry.android.core.AnrV2Integration) self).i = arg2;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "AnrV2Integration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 2:
                    return;
            }
        }
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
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
                    o0 = api.io.sentry.util.Objects.c(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.AnrV2Integration) self).j = o0;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) o2).isAnrEnabled();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "AnrIntegration enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getCacheDirPath();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    o0 = "Cache dir is not set, unable to process ANRs";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    return;
                case 5:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isAnrEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o2 = api.io.sentry.android.core.AnrV2Integration$a.$allocate();
                        o3 = ((api.io.sentry.android.core.AnrV2Integration) self).e;
                        o4 = ((api.io.sentry.android.core.AnrV2Integration) self).j;
                        o5 = ((api.io.sentry.android.core.AnrV2Integration) self).i;
                        ((api.io.sentry.android.core.AnrV2Integration$a) o2).$init(o3, arg1, o4, o5);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Failed to start AnrProcessor.";
                    ((api.io.sentry.ILogger) o0).b(o2, o3, arg1);
                case 9:
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = "AnrV2Integration installed.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    arg1 = "AnrV2";
                    api.io.sentry.util.IntegrationUtils.a(arg1);
                case 10:
                    return;
            }
        }
    }
}
