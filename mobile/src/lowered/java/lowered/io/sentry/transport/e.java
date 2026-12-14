package lowered.io.sentry.transport;

/** io.sentry.transport.e */
public final class e {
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
        i0 = ((api.io.sentry.q2) arg1).getMaxQueueSize();
        o1 = ((api.io.sentry.q2) arg1).getEnvelopeDiskCache();
        o2 = ((api.io.sentry.q2) arg1).getLogger();
        o3 = ((api.io.sentry.q2) arg1).getDateProvider();
        o5 = api.io.sentry.transport.e.R(i0, o1, o2, o3);
        o9 = api.io.sentry.transport.o.$allocate();
        ((api.io.sentry.transport.o) o9).$init(arg1, arg4, arg2);
        o4 = self;
        o6 = arg1;
        o7 = arg2;
        o8 = arg3;
        ((api.io.sentry.transport.e) o4).$init(o5, o6, o7, o8, o9);
        return;
    }

    /** <init>(Lio/sentry/transport/w;Lio/sentry/q2;Lio/sentry/transport/z;Lio/sentry/transport/r;Lio/sentry/transport/o;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.e) self).n = o0;
        o0 = "executor is required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.w.class);
        ((api.io.sentry.transport.e) self).e = arg1;
        arg1 = ((api.io.sentry.q2) arg2).getEnvelopeDiskCache();
        o0 = "envelopeCache is required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.cache.g.class);
        ((api.io.sentry.transport.e) self).i = arg1;
        arg1 = "options is required";
        arg1 = api.io.sentry.util.p.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.q2.class);
        ((api.io.sentry.transport.e) self).j = arg1;
        arg1 = "rateLimiter is required";
        arg1 = api.io.sentry.util.p.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.z.class);
        ((api.io.sentry.transport.e) self).k = arg1;
        arg1 = "transportGate is required";
        arg1 = api.io.sentry.util.p.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.r.class);
        ((api.io.sentry.transport.e) self).l = arg1;
        arg1 = "httpConnection is required";
        arg1 = api.io.sentry.util.p.c(arg5, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.transport.o.class);
        ((api.io.sentry.transport.e) self).m = arg1;
        return;
    }

    /** D(Lio/sentry/transport/e;)Lio/sentry/q2; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.e) arg1).j;
        return arg1;
    }

    /** K(Lio/sentry/transport/e;)Lio/sentry/transport/r; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.e) arg1).l;
        return arg1;
    }

    /** N(Lio/sentry/transport/e;)Lio/sentry/transport/o; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.e) arg1).m;
        return arg1;
    }

    /** R(ILio/sentry/cache/g;Lio/sentry/ILogger;Lio/sentry/A1;)Lio/sentry/transport/w; */
    public static Object R(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o4 = api.io.sentry.transport.a.$allocate();
        ((api.io.sentry.transport.a) o4).$init(arg2, arg3);
        arg2 = api.io.sentry.transport.w.$allocate();
        o3 = api.io.sentry.transport.e$b.$allocate();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.e$b) o3).$init(o0);
        i1 = 1;
        o0 = arg2;
        i2 = arg1;
        o5 = arg3;
        o6 = arg4;
        ((api.io.sentry.transport.w) o0).$init(i1, i2, o3, o4, o5, o6);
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
                    iA3 = (arg3 instanceof api.io.sentry.transport.e$c ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.io.sentry.transport.e$c.class);
                    arg4 = api.io.sentry.transport.e$c.h(arg3);
                    o0 = api.io.sentry.hints.e.class;
                    iA3 = api.io.sentry.util.j.h(arg4, o0);
                    if (iA3 != 0) { block = 3; continue; }
                case 2:
                    arg4 = api.io.sentry.transport.e$c.i(arg3);
                    o0 = api.io.sentry.transport.e$c.h(arg3);
                    ((api.io.sentry.cache.g) arg1).R(arg4, o0);
                case 3:
                    arg1 = api.io.sentry.transport.e$c.h(arg3);
                    iA2 = 1;
                    api.io.sentry.transport.e.s0(arg1, iA2);
                    arg1 = api.io.sentry.h2.WARNING;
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
        api.io.sentry.transport.e.f0(arg1);
        return;
    }

    /** f0(Lio/sentry/hints/p;)V */
    public static void f0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.hints.p) arg1).b(i0);
        return;
    }

    /** i(Lio/sentry/transport/e;Lio/sentry/hints/g;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.transport.e) arg1).p0(arg2);
        return;
    }

    /** l0(ZLio/sentry/hints/k;)V */
    public static void l0(int arg1, Object arg2) throws Throwable {
        ((api.io.sentry.hints.k) arg2).c(arg1);
        return;
    }

    /** n(ZLio/sentry/hints/k;)V */
    public static void n(int arg1, Object arg2) throws Throwable {
        api.io.sentry.transport.e.l0(arg1, arg2);
        return;
    }

    /** p(Lio/sentry/cache/g;Lio/sentry/ILogger;Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.io.sentry.transport.e.X(arg1, arg2, arg3, arg4);
        return;
    }

    /** s0(Lio/sentry/C;Z)V */
    public static void s0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.io.sentry.transport.c.$allocate();
        ((api.io.sentry.transport.c) o0).$init();
        o1 = api.io.sentry.hints.p.class;
        api.io.sentry.util.j.o(arg1, o1, o0);
        o0 = api.io.sentry.transport.d.$allocate();
        ((api.io.sentry.transport.d) o0).$init(arg2);
        oA1 = api.io.sentry.hints.k.class;
        api.io.sentry.util.j.o(arg1, oA1, o0);
        return;
    }

    /** v(Lio/sentry/transport/e;Ljava/lang/Runnable;)Ljava/lang/Runnable; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.transport.e) arg1).n = arg2;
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
                    o0 = ((api.io.sentry.transport.e) self).i;
                    o1 = api.io.sentry.hints.e.class;
                    i1 = api.io.sentry.util.j.h(arg2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.transport.s.a();
                    o1 = ((api.io.sentry.transport.e) self).j;
                    o1 = ((api.io.sentry.q2) o1).getLogger();
                    o3 = api.io.sentry.h2.DEBUG;
                    o4 = "Captured Envelope is already cached";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o2);
                    i2 = 1;
                case 2:
                    o1 = ((api.io.sentry.transport.e) self).k;
                    o1 = ((api.io.sentry.transport.z) o1).D(arg1, arg2);
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    if (i2 == 0) { block = 11; continue; }
                case 4:
                    arg2 = ((api.io.sentry.transport.e) self).i;
                    ((api.io.sentry.cache.g) arg2).p(arg1);
                    block = 11; continue;
                case 5:
                    arg1 = api.io.sentry.UncaughtExceptionHandlerIntegration$a.class;
                    iA1 = api.io.sentry.util.j.h(arg2, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.transport.e) self).j;
                    arg1 = ((api.io.sentry.q2) arg1).getClientReportRecorder();
                    o1 = ((api.io.sentry.clientreport.h) arg1).d(o1);
                case 7:
                    arg1 = ((api.io.sentry.transport.e) self).e;
                    o2 = api.io.sentry.transport.e$c.$allocate();
                    ((api.io.sentry.transport.e$c) o2).$init(self, o1, arg2, o0);
                    arg1 = ((api.io.sentry.transport.w) arg1).submit(o2);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    iA1 = ((api.java.util.concurrent.Future) arg1).isCancelled();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.io.sentry.transport.e) self).j;
                    arg1 = ((api.io.sentry.q2) arg1).getClientReportRecorder();
                    arg2 = api.io.sentry.clientreport.f.QUEUE_OVERFLOW;
                    ((api.io.sentry.clientreport.h) arg1).b(arg2, o1);
                    block = 11; continue;
                case 10:
                    arg1 = api.io.sentry.transport.b.$allocate();
                    ((api.io.sentry.transport.b) arg1).$init(self);
                    o0 = api.io.sentry.hints.g.class;
                    api.io.sentry.util.j.o(arg2, o0, arg1);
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
                    o0 = ((api.io.sentry.transport.e) self).k;
                    ((api.io.sentry.transport.z) o0).close();
                    o0 = ((api.io.sentry.transport.e) self).e;
                    ((api.java.util.concurrent.ExecutorService) o0).shutdown();
                    o0 = ((api.io.sentry.transport.e) self).j;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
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
                        oA1 = ((api.io.sentry.transport.e) self).j;
                        l0 = ((api.io.sentry.q2) oA1).getFlushTimeoutMillis();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        oA1 = ((api.io.sentry.transport.e) self).e;
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        arg1 = ((api.java.util.concurrent.ExecutorService) oA1).awaitTermination(l0, o3);
                        if (arg1 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        oA1 = ((api.io.sentry.transport.e) self).j;
                        oA1 = ((api.io.sentry.q2) oA1).getLogger();
                        o3 = api.io.sentry.h2.WARNING;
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
                        oA1 = ((api.io.sentry.transport.e) self).e;
                        ((api.java.util.concurrent.ExecutorService) oA1).shutdownNow();
                        oA1 = ((api.io.sentry.transport.e) self).n;
                        if (oA1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        oA1 = ((api.io.sentry.transport.e) self).e;
                        oA1 = ((api.java.util.concurrent.ThreadPoolExecutor) oA1).getRejectedExecutionHandler();
                        o0 = ((api.io.sentry.transport.e) self).n;
                        o1 = ((api.io.sentry.transport.e) self).e;
                        ((api.java.util.concurrent.RejectedExecutionHandler) oA1).rejectedExecution(o0, o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA1 = ((api.io.sentry.transport.e) self).j;
                    oA1 = ((api.io.sentry.q2) oA1).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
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
        ((api.io.sentry.transport.e) self).b(i0);
        return;
    }

    /** d()Lio/sentry/transport/z; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.e) self).k;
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
                    o0 = ((api.io.sentry.transport.e) self).k;
                    i0 = ((api.io.sentry.transport.z) o0).R();
                    o1 = ((api.io.sentry.transport.e) self).e;
                    i1 = ((api.io.sentry.transport.w) o1).f();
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
        o0 = ((api.io.sentry.transport.e) self).e;
        ((api.io.sentry.transport.w) o0).n(arg1);
        return;
    }

    /** p0(Lio/sentry/hints/g;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        ((api.io.sentry.hints.g) arg1).d();
        arg1 = ((api.io.sentry.transport.e) self).j;
        arg1 = ((api.io.sentry.q2) arg1).getLogger();
        o0 = api.io.sentry.h2.DEBUG;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "Envelope enqueued";
        ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
        return;
    }
}
