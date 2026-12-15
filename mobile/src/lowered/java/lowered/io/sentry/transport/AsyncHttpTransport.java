package lowered.io.sentry.transport;

/** AsyncHttpTransport.java (io.sentry.transport.e) */
public final class AsyncHttpTransport {
    /** Lio/sentry/transport/w; */
    public Object e;
    /** Lio/sentry/cache/g; */
    public Object i;
    /** Lio/sentry/q2; */
    public Object j;
    /** Lio/sentry/transport/z; */
    public Object k;
    /** Lio/sentry/transport/r; */
    public Object l;
    /** Lio/sentry/transport/o; */
    public Object m;
    /** Ljava/lang/Runnable; */
    public volatile Object n;

    /** <init>(Lio/sentry/q2;Lio/sentry/transport/z;Lio/sentry/transport/r;Lio/sentry/b1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) arg1).getMaxQueueSize();
        o1 = ((api.io.sentry.SentryOptions) arg1).getEnvelopeDiskCache();
        o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
        o3 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
        o5 = api.io.sentry.transport.AsyncHttpTransport.R(i0, o1, o2, o3);
        o9 = api.io.sentry.transport.HttpConnection.$allocate();
        ((api.io.sentry.transport.HttpConnection) o9).$init(arg1, arg4, arg2);
        o4 = self;
        o6 = arg1;
        o7 = arg2;
        o8 = arg3;
        ((api.io.sentry.transport.AsyncHttpTransport) o4).$init(o5, o6, o7, o8, o9);
        return;
    }

    /** <init>(Lio/sentry/transport/w;Lio/sentry/q2;Lio/sentry/transport/z;Lio/sentry/transport/r;Lio/sentry/transport/o;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.AsyncHttpTransport) self).n = o0;
        o0 = "executor is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.QueuedThreadPoolExecutor.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).e = arg1;
        arg1 = ((api.io.sentry.SentryOptions) arg2).getEnvelopeDiskCache();
        o0 = "envelopeCache is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.cache.IEnvelopeCache.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).i = arg1;
        arg1 = "options is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).j = arg1;
        arg1 = "rateLimiter is required";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.RateLimiter.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).k = arg1;
        arg1 = "transportGate is required";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.ITransportGate.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).l = arg1;
        arg1 = "httpConnection is required";
        arg1 = api.io.sentry.util.Objects.c(arg5, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.HttpConnection.class);
        ((api.io.sentry.transport.AsyncHttpTransport) self).m = arg1;
        return;
    }

    /** D(Lio/sentry/transport/e;)Lio/sentry/q2; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport) arg1).j;
        return arg1;
    }

    /** K(Lio/sentry/transport/e;)Lio/sentry/transport/r; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport) arg1).l;
        return arg1;
    }

    /** N(Lio/sentry/transport/e;)Lio/sentry/transport/o; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport) arg1).m;
        return arg1;
    }

    /** R(ILio/sentry/cache/g;Lio/sentry/ILogger;Lio/sentry/A1;)Lio/sentry/transport/w; */
    public static Object R(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o4 = api.io.sentry.transport.a.$allocate();
        ((api.io.sentry.transport.a) o4).$init(arg2, arg3);
        arg2 = api.io.sentry.transport.QueuedThreadPoolExecutor.$allocate();
        o3 = api.io.sentry.transport.AsyncHttpTransport$b.$allocate();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.AsyncHttpTransport$b) o3).$init(o0);
        i1 = 1;
        o0 = arg2;
        i2 = arg1;
        o5 = arg3;
        o6 = arg4;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) o0).$init(i1, i2, o3, o4, o5, o6);
        return arg2;
    }

    /** X(Lio/sentry/cache/g;Lio/sentry/ILogger;Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void X(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = (arg3 instanceof api.io.sentry.transport.AsyncHttpTransport$c ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.io.sentry.transport.AsyncHttpTransport$c.class);
                    arg4 = api.io.sentry.transport.AsyncHttpTransport$c.h(arg3);
                    o0 = api.io.sentry.hints.Cached.class;
                    iA3 = api.io.sentry.util.HintUtils.h(arg4, o0);
                    if (iA3 != 0) { block = 3; continue; }
                case 2:
                    arg4 = api.io.sentry.transport.AsyncHttpTransport$c.i(arg3);
                    o0 = api.io.sentry.transport.AsyncHttpTransport$c.h(arg3);
                    ((api.io.sentry.cache.IEnvelopeCache) arg1).R(arg4, o0);
                case 3:
                    arg1 = api.io.sentry.transport.AsyncHttpTransport$c.h(arg3);
                    iA2 = 1;
                    api.io.sentry.transport.AsyncHttpTransport.s0(arg1, iA2);
                    arg1 = api.io.sentry.SentryLevel.WARNING;
                    iA2 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA2];
                    arg4 = "Envelope rejected";
                    ((api.io.sentry.ILogger) arg2).c(arg1, arg4, arg3);
                case 4:
                    return;
            }
        }
    }

    /** f(Lio/sentry/hints/p;)V */
    public static void f(Object arg1) throws Throwable {
        api.io.sentry.transport.AsyncHttpTransport.f0(arg1);
        return;
    }

    /** f0(Lio/sentry/hints/p;)V */
    public static void f0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.hints.SubmissionResult) arg1).b(i0);
        return;
    }

    /** i(Lio/sentry/transport/e;Lio/sentry/hints/g;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport) arg1).p0(arg2);
        return;
    }

    /** l0(ZLio/sentry/hints/k;)V */
    public static void l0(int arg1, Object arg2) throws Throwable {
        ((api.io.sentry.hints.Retryable) arg2).c(arg1);
        return;
    }

    /** n(ZLio/sentry/hints/k;)V */
    public static void n(int arg1, Object arg2) throws Throwable {
        api.io.sentry.transport.AsyncHttpTransport.l0(arg1, arg2);
        return;
    }

    /** p(Lio/sentry/cache/g;Lio/sentry/ILogger;Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.transport.AsyncHttpTransport.X(arg1, arg2, arg3, arg4);
        return;
    }

    /** s0(Lio/sentry/C;Z)V */
    public static void s0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.io.sentry.transport.c.$allocate();
        ((api.io.sentry.transport.c) o0).$init();
        o1 = api.io.sentry.hints.SubmissionResult.class;
        api.io.sentry.util.HintUtils.o(arg1, o1, o0);
        o0 = api.io.sentry.transport.d.$allocate();
        ((api.io.sentry.transport.d) o0).$init(arg2);
        oA1 = api.io.sentry.hints.Retryable.class;
        api.io.sentry.util.HintUtils.o(arg1, oA1, o0);
        return;
    }

    /** v(Lio/sentry/transport/e;Ljava/lang/Runnable;)Ljava/lang/Runnable; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport) arg1).n = arg2;
        return arg2;
    }

    /** Q(Lio/sentry/B1;Lio/sentry/C;)V */
    public static void Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).i;
                    o1 = api.io.sentry.hints.Cached.class;
                    i1 = api.io.sentry.util.HintUtils.h(arg2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.transport.NoOpEnvelopeCache.a();
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "Captured Envelope is already cached";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    i2 = 1;
                case 2:
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport) self).k;
                    o1 = ((api.io.sentry.transport.RateLimiter) o1).D(arg1, arg2);
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    if (i2 == 0) { block = 11; continue; }
                case 4:
                    arg2 = ((api.io.sentry.transport.AsyncHttpTransport) self).i;
                    ((api.io.sentry.cache.IEnvelopeCache) arg2).p(arg1);
                    block = 11; continue;
                case 5:
                    arg1 = api.io.sentry.UncaughtExceptionHandlerIntegration$a.class;
                    iA1 = api.io.sentry.util.HintUtils.h(arg2, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getClientReportRecorder();
                    o1 = ((api.io.sentry.clientreport.IClientReportRecorder) arg1).d(o1);
                case 7:
                    arg1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                    o2 = api.io.sentry.transport.AsyncHttpTransport$c.$allocate();
                    ((api.io.sentry.transport.AsyncHttpTransport$c) o2).$init(self, o1, arg2, o0);
                    arg1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) arg1).submit(o2);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    iA1 = ((api.java.util.concurrent.Future) arg1).isCancelled();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getClientReportRecorder();
                    arg2 = api.io.sentry.clientreport.DiscardReason.QUEUE_OVERFLOW;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg1).b(arg2, o1);
                    block = 11; continue;
                case 10:
                    arg1 = api.io.sentry.transport.b.$allocate();
                    ((api.io.sentry.transport.b) arg1).$init(self);
                    o0 = api.io.sentry.hints.Enqueable.class;
                    api.io.sentry.util.HintUtils.o(arg2, o0, arg1);
                case 11:
                    return;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).k;
                    ((api.io.sentry.transport.RateLimiter) o0).close();
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                    ((api.java.util.concurrent.ExecutorService) o0).shutdown();
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o3 = new api.java.lang.Object[i2];
                    o4 = "Shutting down";
                    ((api.io.sentry.ILogger) o0).c(o1, o4, o3);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    block = 3; continue;
                case 2:
                    try {
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                        l0 = ((api.io.sentry.SentryOptions) oA1).getFlushTimeoutMillis();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        arg1 = ((api.java.util.concurrent.ExecutorService) oA1).awaitTermination(l0, o3);
                        if (arg1 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                        oA1 = ((api.io.sentry.SentryOptions) oA1).getLogger();
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Failed to shutdown the async connection async sender  within ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(l0);
                        o0 = " ms. Trying to force it now.";
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        o1 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) oA1).c(o3, o0, o1);
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                        ((api.java.util.concurrent.ExecutorService) oA1).shutdownNow();
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).n;
                        if (oA1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                        oA1 = ((api.java.util.concurrent.ThreadPoolExecutor) oA1).getRejectedExecutionHandler();
                        o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).n;
                        o1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                        ((api.java.util.concurrent.RejectedExecutionHandler) oA1).rejectedExecution(o0, o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
                    oA1 = ((api.io.sentry.SentryOptions) oA1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Thread interrupted while closing the connection.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) oA1).c(o0, o1, o2);
                    oA1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA1).interrupt();
                case 8:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.AsyncHttpTransport) self).b(i0);
        return;
    }

    /** d()Lio/sentry/transport/z; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).k;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).k;
                    i0 = ((api.io.sentry.transport.RateLimiter) o0).R();
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
                    i1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) o1).f();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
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

    /** g(J)V */
    public static void g(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport) self).e;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) o0).n(arg1);
        return;
    }

    /** p0(Lio/sentry/hints/g;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        ((api.io.sentry.hints.Enqueable) arg1).d();
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport) self).j;
        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
        o0 = api.io.sentry.SentryLevel.DEBUG;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "Envelope enqueued";
        ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
        return;
    }
}
