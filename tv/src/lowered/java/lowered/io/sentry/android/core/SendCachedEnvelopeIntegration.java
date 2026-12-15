package lowered.io.sentry.android.core;

/** SendCachedEnvelopeIntegration.java (io.sentry.android.core.SendCachedEnvelopeIntegration) */
public final class SendCachedEnvelopeIntegration {
    /** Lio/sentry/k1; */
    public Object e;
    /** Lio/sentry/util/m; */
    public Object i;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object j;
    /** Lio/sentry/L; */
    public Object k;
    /** Lio/sentry/O; */
    public Object l;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object m;
    /** Lio/sentry/h1; */
    public Object n;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object o;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object p;

    /** <init>(Lio/sentry/k1;Lio/sentry/util/m;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).j = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).o = o0;
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).p = o0;
        o0 = "SendFireAndForgetFactory is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$k1.class);
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).e = arg1;
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).i = arg2;
        return;
    }

    /** f(Lio/sentry/android/core/SendCachedEnvelopeIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/O;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) arg1).i(arg2, arg3);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).p;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.IConnectionStatusProvider) o0).d(self);
                case 2:
                    return;
            }
        }
    }

    /** i(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/O;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).p;
                        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = api.io.sentry.SentryLevel.INFO;
                        o2 = "SendCachedEnvelopeIntegration, not trying to send after closing.";
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg2 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).o;
                        i2 = 1;
                        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i2);
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg1).getConnectionStatusProvider();
                        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).k = o0;
                        ((api.io.sentry.IConnectionStatusProvider) o0).c(self);
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).e;
                        o0 = ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$k1) o0).d(arg2, arg1);
                        ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).n = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).k;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.io.sentry.IConnectionStatusProvider) o0).b();
                        o2 = api.io.sentry.IConnectionStatusProvider$a.DISCONNECTED;
                        if (o0 != o2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = api.io.sentry.SentryLevel.INFO;
                        o2 = "SendCachedEnvelopeIntegration, no connection.";
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.io.sentry.IHub) arg2).d();
                        if (arg2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        o0 = api.io.sentry.DataCategory.All;
                        iA2 = ((api.io.sentry.transport.RateLimiter) arg2).N(o0);
                        if (iA2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = api.io.sentry.SentryLevel.INFO;
                        o2 = "SendCachedEnvelopeIntegration, rate limiting active.";
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        arg2 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).n;
                        if (arg2 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = api.io.sentry.SentryLevel.ERROR;
                        o2 = "SendCachedEnvelopeIntegration factory is null.";
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$h1) arg2).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed trying to send cached events.";
                    ((api.io.sentry.ILogger) arg1).b(o0, o1, arg2);
                case 16:
                    return;
            }
        }
    }

    /** m(Lio/sentry/L$a;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).l;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).m;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).o(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** o(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o1 = api.io.sentry.android.core.p0.$allocate();
                        ((api.io.sentry.android.core.p0) o1).$init(self, arg2, arg1);
                        arg1 = ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).i;
                        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 9; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).j;
                        i2 = 1;
                        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                        if (i0 == 0) { block = 9; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Startup Crash marker exists, blocking flush.";
                        o4 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) o0).c(o2, o3, o4);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        l2 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).getStartupCrashFlushTimeoutMillis();
                        o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        ((api.java.util.concurrent.Future) arg1).get(l2, o0);
                    } catch (caught.api.java.util.concurrent.TimeoutException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    arg1 = caughtError;
                    block = 13; continue;
                case 8:
                    try {
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o0 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "Synchronous send timed out, continuing in the background.";
                        o3 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg1).c(o0, o2, o3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o0 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "SendCachedEnvelopeIntegration installed.";
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 14; continue;
                case 11:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o0 = api.io.sentry.SentryLevel.ERROR;
                        o1 = "Failed to call the executor. Cached events will not be sent";
                        ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o0 = api.io.sentry.SentryLevel.ERROR;
                        o1 = "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?";
                        ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(self);
                    return;
                case 15:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    o0 = api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.IHub.class);
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).l = o0;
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
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).m = o0;
                    o0 = ((api.io.sentry.SentryOptions) arg2).getCacheDirPath();
                    o1 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).e;
                    o2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    i0 = ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$k1) o1).e(o0, o2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "No cache dir path is defined in options.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    return;
                case 5:
                    arg2 = "SendCachedEnvelope";
                    api.io.sentry.util.IntegrationUtils.a(arg2);
                    arg2 = ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).m;
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) self).o(arg1, arg2);
                    return;
            }
        }
    }
}
