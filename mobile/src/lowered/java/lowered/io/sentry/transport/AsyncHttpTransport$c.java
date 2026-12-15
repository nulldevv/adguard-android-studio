package lowered.io.sentry.transport;

/** AsyncHttpTransport.java (io.sentry.transport.e$c) */
public final class AsyncHttpTransport$c {
    /** Lio/sentry/B1; */
    public Object e;
    /** Lio/sentry/C; */
    public Object i;
    /** Lio/sentry/cache/g; */
    public Object j;
    /** Lio/sentry/transport/B; */
    public Object k;
    /** Lio/sentry/transport/e; */
    public Object l;

    /** <init>(Lio/sentry/transport/e;Lio/sentry/B1;Lio/sentry/C;Lio/sentry/cache/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) self).l = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.transport.TransportResult.a();
        ((api.io.sentry.transport.AsyncHttpTransport$c) self).k = arg1;
        arg1 = "Envelope is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryEnvelope.class);
        ((api.io.sentry.transport.AsyncHttpTransport$c) self).e = arg1;
        ((api.io.sentry.transport.AsyncHttpTransport$c) self).i = arg3;
        arg1 = "EnvelopeCache is required.";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.cache.IEnvelopeCache.class);
        ((api.io.sentry.transport.AsyncHttpTransport$c) self).j = arg1;
        return;
    }

    /** a(Lio/sentry/transport/e$c;Lio/sentry/transport/B;Lio/sentry/hints/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).q(arg2, arg3);
        return;
    }

    /** b(Lio/sentry/transport/e$c;Lio/sentry/hints/f;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).k(arg2);
        return;
    }

    /** c(Lio/sentry/transport/e$c;Lio/sentry/B1;Ljava/lang/Object;Ljava/lang/Class;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).n(arg2, arg3, arg4);
        return;
    }

    /** d(Lio/sentry/hints/k;)V */
    public static void d(Object arg1) throws Throwable {
        api.io.sentry.transport.AsyncHttpTransport$c.m(arg1);
        return;
    }

    /** e(Lio/sentry/transport/e$c;Lio/sentry/B1;Ljava/lang/Object;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).l(arg2, arg3);
        return;
    }

    /** f(Lio/sentry/hints/k;)V */
    public static void f(Object arg1) throws Throwable {
        api.io.sentry.transport.AsyncHttpTransport$c.o(arg1);
        return;
    }

    /** g(Lio/sentry/transport/e$c;Ljava/lang/Object;Ljava/lang/Class;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).p(arg2, arg3);
        return;
    }

    /** h(Lio/sentry/transport/e$c;)Lio/sentry/C; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).i;
        return arg1;
    }

    /** i(Lio/sentry/transport/e$c;)Lio/sentry/B1; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport$c) arg1).e;
        return arg1;
    }

    /** m(Lio/sentry/hints/k;)V */
    public static void m(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.io.sentry.hints.Retryable) arg1).c(i0);
        return;
    }

    /** o(Lio/sentry/hints/k;)V */
    public static void o(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.io.sentry.hints.Retryable) arg1).c(i0);
        return;
    }

    /** j()Lio/sentry/transport/B; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).k;
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
                    o1 = ((api.io.sentry.SentryEnvelope) o1).b();
                    i2 = 0;
                    o2 = null;
                    ((api.io.sentry.SentryEnvelopeHeader) o1).d(o2);
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).j;
                    o2 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
                    o3 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    ((api.io.sentry.cache.IEnvelopeCache) o1).R(o2, o3);
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    o2 = api.io.sentry.transport.g.$allocate();
                    ((api.io.sentry.transport.g) o2).$init(self);
                    o3 = api.io.sentry.hints.DiskFlushNotification.class;
                    api.io.sentry.util.HintUtils.o(o1, o3, o2);
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    o1 = api.io.sentry.transport.AsyncHttpTransport.K(o1);
                    i1 = ((api.io.sentry.transport.ITransportGate) o1).a();
                    o2 = api.io.sentry.hints.Retryable.class;
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    o0 = api.io.sentry.transport.AsyncHttpTransport.D(o0);
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
                    o0 = ((api.io.sentry.clientreport.IClientReportRecorder) o0).d(o1);
                case 2:
                    try {
                        o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                        o1 = api.io.sentry.transport.AsyncHttpTransport.D(o1);
                        o1 = ((api.io.sentry.SentryOptions) o1).getDateProvider();
                        o1 = ((api.io.sentry.SentryDateProvider) o1).now();
                        o3 = ((api.io.sentry.SentryEnvelope) o0).b();
                        l4 = ((api.io.sentry.SentryDate) o1).j();
                        o1 = api.io.sentry.DateUtils.j(l4);
                        ((api.io.sentry.SentryEnvelopeHeader) o3).d(o1);
                        o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                        o1 = api.io.sentry.transport.AsyncHttpTransport.N(o1);
                        o1 = ((api.io.sentry.transport.HttpConnection) o1).h(o0);
                        i3 = ((api.io.sentry.transport.TransportResult) o1).d();
                        if (i3 == 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).j;
                        o4 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
                        ((api.io.sentry.cache.IEnvelopeCache) o3).p(o4);
                        o0 = o1;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "The transport failed to send the envelope with response code ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        i4 = ((api.io.sentry.transport.TransportResult) o1).c();
                        ((api.java.lang.StringBuilder) o3).append(i4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        o4 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                        o4 = api.io.sentry.transport.AsyncHttpTransport.D(o4);
                        o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                        o5 = api.io.sentry.SentryLevel.ERROR;
                        i6 = 0;
                        o6 = null;
                        o6 = new api.java.lang.Object[i6];
                        ((api.io.sentry.ILogger) o4).c(o5, o3, o6);
                        i4 = ((api.io.sentry.transport.TransportResult) o1).c();
                        i5 = 400;
                        if (i4 < i5) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.io.sentry.transport.TransportResult) o1).c();
                        i4 = 429;
                        if (i1 == i4) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                        o4 = api.io.sentry.transport.h.$allocate();
                        ((api.io.sentry.transport.h) o4).$init(self, o0);
                        api.io.sentry.util.HintUtils.n(o1, o2, o4);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o1).$init(o3);
                        throw (Throwable) o1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    o3 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    o4 = api.io.sentry.transport.i.$allocate();
                    ((api.io.sentry.transport.i) o4).$init();
                    o5 = api.io.sentry.transport.j.$allocate();
                    ((api.io.sentry.transport.j) o5).$init(self, o0);
                    api.io.sentry.util.HintUtils.p(o3, o2, o4, o5);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Sending the event failed.";
                    ((api.java.lang.IllegalStateException) o0).$init(o2, o1);
                    throw (Throwable) o0;
                case 10:
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    o3 = api.io.sentry.transport.k.$allocate();
                    ((api.io.sentry.transport.k) o3).$init();
                    o4 = api.io.sentry.transport.l.$allocate();
                    ((api.io.sentry.transport.l) o4).$init(self);
                    api.io.sentry.util.HintUtils.p(o1, o2, o3, o4);
                case 11:
                    return o0;
            }
        }
    }

    /** k(Lio/sentry/hints/f;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
                    o0 = ((api.io.sentry.SentryEnvelope) o0).b();
                    o0 = ((api.io.sentry.SentryEnvelopeHeader) o0).a();
                    i0 = ((api.io.sentry.hints.DiskFlushNotification) arg1).f(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.hints.DiskFlushNotification) arg1).b();
                    arg1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    arg1 = api.io.sentry.transport.AsyncHttpTransport.D(arg1);
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Disk flush envelope fired";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    arg1 = api.io.sentry.transport.AsyncHttpTransport.D(arg1);
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Not firing envelope flush as there\'s an ongoing transaction";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                case 3:
                    return;
            }
        }
    }

    /** l(Lio/sentry/B1;Ljava/lang/Object;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        arg2 = api.io.sentry.transport.AsyncHttpTransport.D(arg2);
        arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
        o0 = api.io.sentry.clientreport.DiscardReason.NETWORK_ERROR;
        ((api.io.sentry.clientreport.IClientReportRecorder) arg2).b(o0, arg1);
        return;
    }

    /** n(Lio/sentry/B1;Ljava/lang/Object;Ljava/lang/Class;)V */
    public static void n(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        o0 = api.io.sentry.transport.AsyncHttpTransport.D(o0);
        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
        api.io.sentry.util.LogUtils.a(arg3, arg2, o0);
        arg2 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        arg2 = api.io.sentry.transport.AsyncHttpTransport.D(arg2);
        arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
        arg3 = api.io.sentry.clientreport.DiscardReason.NETWORK_ERROR;
        ((api.io.sentry.clientreport.IClientReportRecorder) arg2).b(arg3, arg1);
        return;
    }

    /** p(Ljava/lang/Object;Ljava/lang/Class;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        o0 = api.io.sentry.transport.AsyncHttpTransport.D(o0);
        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
        api.io.sentry.util.LogUtils.a(arg2, arg1, o0);
        arg1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        arg1 = api.io.sentry.transport.AsyncHttpTransport.D(arg1);
        arg1 = ((api.io.sentry.SentryOptions) arg1).getClientReportRecorder();
        arg2 = api.io.sentry.clientreport.DiscardReason.NETWORK_ERROR;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).e;
        ((api.io.sentry.clientreport.IClientReportRecorder) arg1).b(arg2, o0);
        return;
    }

    /** q(Lio/sentry/transport/B;Lio/sentry/hints/p;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
        o0 = api.io.sentry.transport.AsyncHttpTransport.D(o0);
        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
        o1 = api.io.sentry.SentryLevel.DEBUG;
        i2 = ((api.io.sentry.transport.TransportResult) arg1).d();
        o2 = api.java.lang.Boolean.valueOf(i2);
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
        o3 = "Marking envelope submission result: %s";
        ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
        iA1 = ((api.io.sentry.transport.TransportResult) arg1).d();
        ((api.io.sentry.hints.SubmissionResult) arg2).b(iA1);
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.hints.SubmissionResult.class;
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    api.io.sentry.transport.AsyncHttpTransport.v(o1, self);
                    o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).k;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o1 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).j();
                        o4 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                        o4 = api.io.sentry.transport.AsyncHttpTransport.D(o4);
                        o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                        o5 = api.io.sentry.SentryLevel.DEBUG;
                        o6 = "Envelope flushed";
                        o7 = new api.java.lang.Object[i3];
                        ((api.io.sentry.ILogger) o4).c(o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o3 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    o4 = api.io.sentry.transport.f.$allocate();
                    ((api.io.sentry.transport.f) o4).$init(self, o1);
                    api.io.sentry.util.HintUtils.o(o3, o0, o4);
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    api.io.sentry.transport.AsyncHttpTransport.v(o0, o2);
                    return;
                case 3:
                    o4 = caughtError;
                case 4:
                    try {
                        o5 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                        o5 = api.io.sentry.transport.AsyncHttpTransport.D(o5);
                        o5 = ((api.io.sentry.SentryOptions) o5).getLogger();
                        o6 = api.io.sentry.SentryLevel.ERROR;
                        o7 = "Envelope submission failed";
                        o3 = new api.java.lang.Object[i3];
                        ((api.io.sentry.ILogger) o5).a(o6, o4, o7, o3);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o3 = caughtError;
                    o4 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).i;
                    o5 = api.io.sentry.transport.f.$allocate();
                    ((api.io.sentry.transport.f) o5).$init(self, o1);
                    api.io.sentry.util.HintUtils.o(o4, o0, o5);
                    o0 = ((api.io.sentry.transport.AsyncHttpTransport$c) self).l;
                    api.io.sentry.transport.AsyncHttpTransport.v(o0, o2);
                    throw (Throwable) o3;
            }
        }
    }
}
