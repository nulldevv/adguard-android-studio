package lowered.io.sentry;

/** SentryClient.java (io.sentry.x1) */
public final class SentryClient {
    public boolean a;
    /** Lio/sentry/q2; */
    public Object b;
    /** Lio/sentry/transport/q; */
    public Object c;
    /** Lio/sentry/x1$b; */
    public Object d;
    /** Lio/sentry/P; */
    public Object e;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.io.sentry.SentryClient$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.SentryClient$b) o0).$init(o1);
                    ((api.io.sentry.SentryClient) self).d = o0;
                    o0 = "SentryOptions is required.";
                    o0 = api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryOptions.class);
                    ((api.io.sentry.SentryClient) self).b = o0;
                    i0 = 1;
                    ((api.io.sentry.SentryClient) self).a = i0;
                    o0 = ((api.io.sentry.SentryOptions) arg1).getTransportFactory();
                    i1 = (o0 instanceof api.io.sentry.NoOpTransportFactory ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.AsyncHttpTransportFactory.$allocate();
                    ((api.io.sentry.AsyncHttpTransportFactory) o0).$init();
                    ((api.io.sentry.SentryOptions) arg1).setTransportFactory(o0);
                case 2:
                    o1 = api.io.sentry.RequestDetailsResolver.$allocate();
                    ((api.io.sentry.RequestDetailsResolver) o1).$init(arg1);
                    o1 = ((api.io.sentry.RequestDetailsResolver) o1).a();
                    o0 = ((api.io.sentry.ITransportFactory) o0).a(arg1, o1);
                    ((api.io.sentry.SentryClient) self).c = o0;
                    i0 = ((api.io.sentry.SentryOptions) arg1).isEnableMetrics();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.io.sentry.MetricsAggregator.$allocate();
                    ((api.io.sentry.MetricsAggregator) o0).$init(arg1, self);
                    block = 5; continue;
                case 4:
                    o0 = api.io.sentry.metrics.NoopMetricsAggregator.f();
                case 5:
                    ((api.io.sentry.SentryClient) self).e = o0;
                    return;
            }
        }
    }

    /** j(Lio/sentry/F2;)V */
    public static void j(Object arg1) throws Throwable {
        api.io.sentry.SentryClient.z(arg1);
        return;
    }

    /** k(Lio/sentry/x1;Lio/sentry/a2;Lio/sentry/C;Lio/sentry/F2;)V */
    public static void k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.SentryClient) arg1).A(arg2, arg3, arg4);
        return;
    }

    /** z(Lio/sentry/F2;)V */
    public static void z(Object arg1) throws Throwable {
        return;
    }

    /** A(Lio/sentry/a2;Lio/sentry/C;Lio/sentry/F2;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 17; continue; }
                case 1:
                    i1 = ((api.io.sentry.SentryEvent) arg1).x0();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.io.sentry.Session$b.Crashed;
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    o3 = api.io.sentry.Session$b.Crashed;
                    if (o3 == o1) { block = 6; continue; }
                case 5:
                    i3 = ((api.io.sentry.SentryEvent) arg1).y0();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    o3 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    if (o3 == null) { block = 11; continue; }
                case 8:
                    o3 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    o3 = ((api.io.sentry.protocol.Request) o3).l();
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    o3 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    o3 = ((api.io.sentry.protocol.Request) o3).l();
                    o4 = "user-agent";
                    i3 = ((api.java.util.Map) o3).containsKey(o4);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    arg1 = ((api.io.sentry.protocol.Request) arg1).l();
                    arg1 = ((api.java.util.Map) arg1).get(o4);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 12; continue;
                case 11:
                    arg1 = o2;
                case 12:
                    arg2 = api.io.sentry.util.HintUtils.g(arg2);
                    i3 = (arg2 instanceof api.io.sentry.hints.AbnormalExit ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.hints.AbnormalExit.class);
                    o2 = ((api.io.sentry.hints.AbnormalExit) arg2).g();
                    o1 = api.io.sentry.Session$b.Abnormal;
                case 14:
                    iA1 = ((api.io.sentry.Session) arg3).q(o1, arg1, i0, o2);
                    if (iA1 == 0) { block = 18; continue; }
                case 15:
                    iA1 = ((api.io.sentry.Session) arg3).m();
                    if (iA1 == 0) { block = 18; continue; }
                case 16:
                    ((api.io.sentry.Session) arg3).c();
                    block = 18; continue;
                case 17:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    arg3 = "Session is null on scope.withSession";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg3, o0);
                case 18:
                    return;
            }
        }
    }

    /** B(Lio/sentry/a2;Lio/sentry/C;Ljava/util/List;)Lio/sentry/a2; */
    public static Object B(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.EventProcessor.class);
                case 3:
                    try {
                        i1 = (o0 instanceof api.io.sentry.BackfillingEventProcessor ? 1 : 0);
                        o2 = api.io.sentry.hints.Backfillable.class;
                        i2 = api.io.sentry.util.HintUtils.h(arg2, o2);
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.io.sentry.EventProcessor) o0).i(arg1, arg2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (i1 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.io.sentry.EventProcessor) o0).i(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = ((api.java.lang.Object) o0).$getClass();
                    o4 = ((api.java.lang.Class) o4).getName();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "An exception occurred while processing event by processor: %s";
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o5, o4);
                case 12:
                    if (arg1 != null) { block = 1; continue; }
                case 13:
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Event was dropped by a processor: %s";
                    ((api.io.sentry.ILogger) arg2).c(arg3, o1, o0);
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
                    arg3 = api.io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
                    o0 = api.io.sentry.DataCategory.Error;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg2).a(arg3, o0);
                case 14:
                    return arg1;
            }
        }
    }

    /** C(Lio/sentry/r2;Lio/sentry/C;Ljava/util/List;)Lio/sentry/r2; */
    public static Object C(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.EventProcessor.class);
                case 3:
                    try {
                        arg1 = ((api.io.sentry.EventProcessor) o0).f(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = ((api.java.lang.Object) o0).$getClass();
                    o4 = ((api.java.lang.Class) o4).getName();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "An exception occurred while processing replay event by processor: %s";
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o5, o4);
                case 6:
                    if (arg1 != null) { block = 1; continue; }
                case 7:
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Replay event was dropped by a processor: %s";
                    ((api.io.sentry.ILogger) arg2).c(arg3, o1, o0);
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
                    arg3 = api.io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
                    o0 = api.io.sentry.DataCategory.Replay;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg2).a(arg3, o0);
                case 8:
                    return arg1;
            }
        }
    }

    /** D(Lio/sentry/protocol/y;Lio/sentry/C;Ljava/util/List;)Lio/sentry/protocol/y; */
    public static Object D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.EventProcessor.class);
                    o1 = ((api.io.sentry.protocol.SentryTransaction) arg1).q0();
                    i1 = ((api.java.util.List) o1).size();
                case 3:
                    try {
                        arg1 = ((api.io.sentry.EventProcessor) o0).m(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = caughtError;
                    o3 = ((api.io.sentry.SentryClient) self).b;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    o5 = ((api.java.lang.Object) o0).$getClass();
                    o5 = ((api.java.lang.Class) o5).getName();
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    o6 = "An exception occurred while processing transaction by processor: %s";
                    ((api.io.sentry.ILogger) o3).a(o4, o2, o6, o5);
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    i2 = 0;
                    o2 = null;
                    block = 9; continue;
                case 8:
                    o2 = ((api.io.sentry.protocol.SentryTransaction) arg1).q0();
                    i2 = ((api.java.util.List) o2).size();
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "Transaction was dropped by a processor: %s";
                    ((api.io.sentry.ILogger) arg2).c(arg3, o2, o0);
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
                    arg3 = api.io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
                    o0 = api.io.sentry.DataCategory.Transaction;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg2).a(arg3, o0);
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getClientReportRecorder();
                    o0 = api.io.sentry.DataCategory.Span;
                    i1 = i1 + 1;
                    l1 = (long) i1;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg2).c(arg3, o0, l1);
                    block = 13; continue;
                case 11:
                    if (i2 >= i1) { block = 1; continue; }
                case 12:
                    i1 = i1 - i2;
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) o0};
                    o4 = "%d spans were dropped by a processor: %s";
                    ((api.io.sentry.ILogger) o2).c(o3, o4, o0);
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o2 = api.io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
                    o3 = api.io.sentry.DataCategory.Span;
                    l4 = (long) i1;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o0).c(o2, o3, l4);
                    block = 1; continue;
                case 13:
                    return arg1;
            }
        }
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getSampleRate();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.util.SentryRandom.a();
                case 3:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getSampleRate();
                    i2 = 1;
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getSampleRate();
                    l3 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    l0 = Double.doubleToRawLongBits(((api.io.sentry.util.Random) o0).c());
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l3), Double.longBitsToDouble(l0));
                    if (i0 < 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    return i2;
            }
        }
    }

    /** F(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getBeforeEnvelopeCallback();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.io.sentry.SentryOptions$c) o0).f(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "The BeforeEnvelope callback threw an exception.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.io.sentry.SentryClient) self).c;
                    ((api.io.sentry.transport.ITransport) arg2).t0(arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.io.sentry.SentryClient) self).c;
                    ((api.io.sentry.transport.ITransport) o0).Q(arg1, arg2);
                case 7:
                    arg1 = ((api.io.sentry.SentryEnvelope) arg1).b();
                    arg1 = ((api.io.sentry.SentryEnvelopeHeader) arg1).a();
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = api.io.sentry.protocol.SentryId.i;
                case 10:
                    return arg1;
            }
        }
    }

    /** G(Lio/sentry/u1;Lio/sentry/C;)Z */
    public static int G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.io.sentry.util.HintUtils.u(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Event was cached so not applying scope: %s";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** H(Lio/sentry/F2;Lio/sentry/F2;)Z */
    public static int H(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 1;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.io.sentry.Session) arg2).l();
                    o3 = api.io.sentry.Session$b.Crashed;
                    if (o2 != o3) { block = 7; continue; }
                case 5:
                    o2 = ((api.io.sentry.Session) arg1).l();
                    if (o2 == o3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    iA2 = ((api.io.sentry.Session) arg2).e();
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.io.sentry.Session) arg1).e();
                    if (iA1 > 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    return i0;
            }
        }
    }

    /** I(Lio/sentry/u1;Ljava/util/Collection;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).B();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) arg1).addAll(arg2);
                    arg2 = ((api.io.sentry.SentryClient) self).d;
                    api.java.util.Collections.sort(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** J(Lio/sentry/a2;Lio/sentry/C;Lio/sentry/V;)Lio/sentry/F2; */
    public static Object J(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.util.HintUtils.u(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.w1.$allocate();
                    ((api.io.sentry.w1) o0).$init(self, arg1, arg2);
                    arg1 = ((api.io.sentry.IScope) arg3).o(o0);
                    block = 5; continue;
                case 3:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA3];
                    o0 = "Scope is null on client.captureEvent";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, arg3);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** a(Lio/sentry/F2;Lio/sentry/C;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Session is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = ((api.io.sentry.Session) arg1).h();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.io.sentry.Session) arg1).h();
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    try {
                        o0 = ((api.io.sentry.SentryClient) self).b;
                        o0 = ((api.io.sentry.SentryOptions) o0).getSerializer();
                        o1 = ((api.io.sentry.SentryClient) self).b;
                        o1 = ((api.io.sentry.SentryOptions) o1).getSdkVersion();
                        arg1 = api.io.sentry.SentryEnvelope.a(o0, arg1, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.io.sentry.SentryClient) self).m(arg1, arg2);
                    return;
                case 5:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to capture session.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    return;
                case 6:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.WARNING;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Sessions can\'t be captured without setting a release.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    return;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.INFO;
                    i2 = 0;
                    o2 = null;
                    o3 = new api.java.lang.Object[i2];
                    o4 = "Closing SentryClient.";
                    ((api.io.sentry.ILogger) o0).c(o1, o4, o3);
                case 1:
                    try {
                        o0 = ((api.io.sentry.SentryClient) self).e;
                        ((api.java.io.Closeable) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o3 = api.io.sentry.SentryLevel.WARNING;
                    o4 = "Failed to close the metrics aggregator.";
                    ((api.io.sentry.ILogger) o1).b(o3, o4, o0);
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    l0 = 0L;
                    block = 7; continue;
                case 6:
                    try {
                        o0 = ((api.io.sentry.SentryClient) self).b;
                        l0 = ((api.io.sentry.SentryOptions) o0).getShutdownTimeoutMillis();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        ((api.io.sentry.SentryClient) self).g(l0);
                        o0 = ((api.io.sentry.SentryClient) self).c;
                        ((api.io.sentry.transport.ITransport) o0).b(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    oA1 = caughtError;
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Failed to close the connection to the Sentry Server.";
                    ((api.io.sentry.ILogger) o0).b(o1, o3, oA1);
                case 10:
                    oA1 = ((api.io.sentry.SentryClient) self).b;
                    oA1 = ((api.io.sentry.SentryOptions) oA1).getEventProcessors();
                    oA1 = ((api.java.util.List) oA1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.EventProcessor.class);
                    i1 = (o0 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 13:
                    try {
                        o1 = o0;
                        o1 = bridge.Runtime.cast(o1, api.java.io.Closeable.class);
                        ((api.java.io.Closeable) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 11; continue;
                case 15:
                    o1 = caughtError;
                    o3 = ((api.io.sentry.SentryClient) self).b;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o4 = api.io.sentry.SentryLevel.WARNING;
                    o5 = "Failed to close the event processor {}.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    ((api.io.sentry.ILogger) o3).c(o4, o5, o0);
                    block = 11; continue;
                case 16:
                    ((api.io.sentry.SentryClient) self).a = i2;
                    return;
            }
        }
    }

    /** c(Lio/sentry/r2;Lio/sentry/V;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i4 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SessionReplay is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) arg3).$init();
                case 2:
                    i0 = ((api.io.sentry.SentryClient) self).G(arg1, arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.SentryClient) self).q(arg1, arg2);
                case 4:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Capturing session replay: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = api.io.sentry.protocol.SentryId.i;
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    block = 7; continue;
                case 6:
                    o2 = o0;
                case 7:
                    o3 = ((api.io.sentry.SentryClient) self).b;
                    o3 = ((api.io.sentry.SentryOptions) o3).getEventProcessors();
                    arg1 = ((api.io.sentry.SentryClient) self).C(arg1, arg3, o3);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    arg1 = ((api.io.sentry.SentryClient) self).u(arg1, arg3);
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    o3 = ((api.io.sentry.SentryClient) self).b;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    i4 = 0;
                    o4 = null;
                    o4 = new api.java.lang.Object[i4];
                    o5 = "Event was dropped by beforeSendReplay";
                    ((api.io.sentry.ILogger) o3).c(o1, o5, o4);
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getClientReportRecorder();
                    o3 = api.io.sentry.clientreport.DiscardReason.BEFORE_SEND;
                    o4 = api.io.sentry.DataCategory.Replay;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o1).a(o3, o4);
                case 10:
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    if (arg2 == null) { block = 17; continue; }
                case 13:
                    try {
                        o0 = ((api.io.sentry.IScope) arg2).k();
                        if (o0 == null) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        arg2 = ((api.io.sentry.ISpan) o0).b();
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o0 = ((api.io.sentry.SentryClient) self).b;
                        arg2 = api.io.sentry.util.TracingUtils.g(arg2, o0);
                        arg2 = ((api.io.sentry.PropagationContext) arg2).i();
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        iA2 = 0;
                        arg2 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        o0 = api.io.sentry.hints.Backfillable.class;
                        i0 = api.io.sentry.util.HintUtils.h(arg3, o0);
                        o1 = ((api.io.sentry.Hint) arg3).f();
                        arg1 = ((api.io.sentry.SentryClient) self).s(arg1, o1, arg2, i0);
                        ((api.io.sentry.Hint) arg3).b();
                        arg2 = ((api.io.sentry.SentryClient) self).c;
                        ((api.io.sentry.transport.ITransport) arg2).Q(arg1, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    block = 21; continue;
                case 20:
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.WARNING;
                    o0 = "Capturing event %s failed.";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    ((api.io.sentry.ILogger) arg2).a(arg3, arg1, o0, o1);
                    o2 = api.io.sentry.protocol.SentryId.i;
                case 21:
                    return o2;
            }
        }
    }

    /** d()Lio/sentry/transport/z; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryClient) self).c;
        o0 = ((api.io.sentry.transport.ITransport) o0).d();
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.SentryClient) self).c;
        i0 = ((api.io.sentry.transport.ITransport) o0).e();
        return i0;
    }

    /** f(Lio/sentry/metrics/a;)Lio/sentry/protocol/r; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.io.sentry.SentryEnvelopeItem.z(arg1);
                    o0 = api.io.sentry.SentryEnvelopeHeader.$allocate();
                    o1 = api.io.sentry.protocol.SentryId.$allocate();
                    ((api.io.sentry.protocol.SentryId) o1).$init();
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getSdkVersion();
                    i3 = 0;
                    o3 = null;
                    ((api.io.sentry.SentryEnvelopeHeader) o0).$init(o1, o2, o3);
                    o1 = api.io.sentry.SentryEnvelope.$allocate();
                    arg1 = api.java.util.Collections.singleton(arg1);
                    ((api.io.sentry.SentryEnvelope) o1).$init(o0, arg1);
                    arg1 = ((api.io.sentry.ISentryClient) self).o(o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.protocol.SentryId.i;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(J)V */
    public static void g(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryClient) self).c;
        ((api.io.sentry.transport.ITransport) o0).g(arg1);
        return;
    }

    /** h(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/V;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = "Transaction is required.";
                    api.io.sentry.util.Objects.c(arg1, o2);
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    o2 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) o2).$init();
                    o7 = o2;
                    block = 3; continue;
                case 2:
                    o7 = arg4;
                case 3:
                    i2 = ((api.io.sentry.SentryClient) self).G(arg1, o7);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.SentryClient) self).l(arg3, o7);
                case 5:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Capturing transaction: %s";
                    ((api.io.sentry.ILogger) o2).c(o3, o5, o4);
                    o2 = api.io.sentry.protocol.SentryId.i;
                    o4 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o4 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    o8 = o4;
                    block = 8; continue;
                case 7:
                    o8 = o2;
                case 8:
                    i4 = ((api.io.sentry.SentryClient) self).G(arg1, o7);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 14; continue; }
                case 9:
                    o0 = ((api.io.sentry.SentryClient) self).n(arg1, arg3);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryTransaction.class);
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    if (arg3 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.io.sentry.IScope) arg3).B();
                    o0 = ((api.io.sentry.SentryClient) self).D(o0, o7, o1);
                case 12:
                    if (o0 != null) { block = 15; continue; }
                case 13:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o4 = "Transaction was dropped by applyScope";
                    o6 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o6);
                    block = 15; continue;
                case 14:
                    o0 = arg1;
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getEventProcessors();
                    o0 = ((api.io.sentry.SentryClient) self).D(o0, o7, o1);
                case 17:
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = "Transaction was dropped by Event processors.";
                    o4 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) o0).c(o3, o1, o4);
                    return o2;
                case 19:
                    o1 = ((api.io.sentry.protocol.SentryTransaction) o0).q0();
                    i1 = ((api.java.util.List) o1).size();
                    o0 = ((api.io.sentry.SentryClient) self).v(o0, o7);
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    i4 = i5;
                    block = 22; continue;
                case 21:
                    o4 = ((api.io.sentry.protocol.SentryTransaction) o0).q0();
                    i4 = ((api.java.util.List) o4).size();
                case 22:
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o4 = "Transaction was dropped by beforeSendTransaction.";
                    o5 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) o0).c(o3, o4, o5);
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o3 = api.io.sentry.clientreport.DiscardReason.BEFORE_SEND;
                    o4 = api.io.sentry.DataCategory.Transaction;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o0).a(o3, o4);
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o4 = api.io.sentry.DataCategory.Span;
                    i1 = i1 + 1;
                    l5 = (long) i1;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o0).c(o3, o4, l5);
                    return o2;
                case 24:
                    if (i4 >= i1) { block = 26; continue; }
                case 25:
                    i1 = i1 - i4;
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.java.lang.Integer.valueOf(i1);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "%d spans were dropped by beforeSendTransaction.";
                    ((api.io.sentry.ILogger) o2).c(o3, o5, o4);
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getClientReportRecorder();
                    o3 = api.io.sentry.clientreport.DiscardReason.BEFORE_SEND;
                    o4 = api.io.sentry.DataCategory.Span;
                    l5 = (long) i1;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o2).c(o3, o4, l5);
                case 26:
                    try {
                        o1 = ((api.io.sentry.SentryClient) self).y(o7);
                        o3 = ((api.io.sentry.SentryClient) self).w(o1);
                        i4 = 0;
                        o4 = null;
                        o1 = self;
                        o2 = o0;
                        o5 = arg2;
                        o6 = arg5;
                        o0 = ((api.io.sentry.SentryClient) o1).r(o2, o3, o4, o5, o6);
                        ((api.io.sentry.Hint) o7).b();
                        if (o0 == null) { block = 32; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 27:
                    try {
                        o8 = ((api.io.sentry.SentryClient) self).F(o0, o7);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    block = 32; continue;
                case 29:
                    o0 = caughtError;
                    block = 31; continue;
                case 30:
                    o0 = caughtError;
                case 31:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Capturing transaction %s failed.";
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o3, o4);
                    o8 = api.io.sentry.protocol.SentryId.i;
                case 32:
                    return o8;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/V;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SentryEvent is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) arg3).$init();
                case 2:
                    i0 = ((api.io.sentry.SentryClient) self).G(arg1, arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.SentryClient) self).l(arg2, arg3);
                case 4:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Capturing event: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).O();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    i2 = ((api.io.sentry.SentryOptions) o2).containsIgnoredExceptionForType(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = ((api.java.lang.Object) o0).$getClass();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg3 = "Event was dropped as the exception %s is ignored";
                    ((api.io.sentry.ILogger) arg1).c(o1, arg3, arg2);
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getClientReportRecorder();
                    arg2 = api.io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
                    arg3 = api.io.sentry.DataCategory.Error;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg1).a(arg2, arg3);
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    return arg1;
                case 7:
                    i0 = ((api.io.sentry.SentryClient) self).G(arg1, arg3);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    arg1 = ((api.io.sentry.SentryClient) self).p(arg1, arg2, arg3);
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = "Event was dropped by applyScope";
                    arg3 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o1, arg2, arg3);
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    return arg1;
                case 10:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getEventProcessors();
                    arg1 = ((api.io.sentry.SentryClient) self).B(arg1, arg3, o0);
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    arg1 = ((api.io.sentry.SentryClient) self).t(arg1, arg3);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o3 = "Event was dropped by beforeSend";
                    o4 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o4);
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o3 = api.io.sentry.clientreport.DiscardReason.BEFORE_SEND;
                    o4 = api.io.sentry.DataCategory.Error;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o0).a(o3, o4);
                case 13:
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    return arg1;
                case 15:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 17; continue; }
                case 16:
                    o3 = api.io.sentry.v1.$allocate();
                    ((api.io.sentry.v1) o3).$init();
                    o3 = ((api.io.sentry.IScope) arg2).o(o3);
                    block = 18; continue;
                case 17:
                    o3 = o0;
                case 18:
                    if (o3 == null) { block = 22; continue; }
                case 19:
                    i4 = ((api.io.sentry.Session) o3).m();
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o8 = o0;
                    block = 23; continue;
                case 22:
                    o4 = ((api.io.sentry.SentryClient) self).J(arg1, arg3, arg2);
                    o8 = o4;
                case 23:
                    i4 = ((api.io.sentry.SentryClient) self).E();
                    if (i4 != 0) { block = 25; continue; }
                case 24:
                    o4 = ((api.io.sentry.SentryClient) self).b;
                    o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o5 = "Event %s was dropped due to sampling decision.";
                    ((api.io.sentry.ILogger) o4).c(o1, o5, arg1);
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getClientReportRecorder();
                    o4 = api.io.sentry.clientreport.DiscardReason.SAMPLE_RATE;
                    o5 = api.io.sentry.DataCategory.Error;
                    ((api.io.sentry.clientreport.IClientReportRecorder) arg1).a(o4, o5);
                    o6 = o0;
                    block = 26; continue;
                case 25:
                    o6 = arg1;
                case 26:
                    iA1 = ((api.io.sentry.SentryClient) self).H(o3, o8);
                    if (o6 != null) { block = 29; continue; }
                case 27:
                    if (iA1 != 0) { block = 29; continue; }
                case 28:
                    arg1 = ((api.io.sentry.SentryClient) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = "Not sending session update for dropped event as it did not cause the session health to change.";
                    arg3 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o1, arg2, arg3);
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    return arg1;
                case 29:
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    if (o6 == null) { block = 32; continue; }
                case 30:
                    o1 = ((api.io.sentry.SentryBaseEvent) o6).G();
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    arg1 = ((api.io.sentry.SentryBaseEvent) o6).G();
                case 32:
                    o1 = api.io.sentry.hints.Backfillable.class;
                    i1 = api.io.sentry.util.HintUtils.h(arg3, o1);
                    if (o6 == null) { block = 37; continue; }
                case 33:
                    if (i1 != 0) { block = 37; continue; }
                case 34:
                    i2 = ((api.io.sentry.SentryEvent) o6).y0();
                    if (i2 != 0) { block = 36; continue; }
                case 35:
                    i2 = ((api.io.sentry.SentryEvent) o6).x0();
                    if (i2 == 0) { block = 37; continue; }
                case 36:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getReplayController();
                    i3 = ((api.io.sentry.SentryEvent) o6).x0();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.io.sentry.ReplayController) o2).i(o3);
                case 37:
                    if (i1 == 0) { block = 43; continue; }
                case 38:
                    if (o6 == null) { block = 47; continue; }
                case 39:
                    try {
                        o1 = ((api.io.sentry.SentryClient) self).b;
                        o1 = api.io.sentry.Baggage.b(o6, o1);
                        o1 = ((api.io.sentry.Baggage) o1).H();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 40:
                    try {
                        o9 = o1;
                        block = 48; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    try {
                        o0 = caughtError;
                        block = 53; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 42:
                    try {
                        o0 = caughtError;
                        block = 53; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 43:
                    try {
                        if (arg2 == null) { block = 47; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 44:
                    try {
                        o1 = ((api.io.sentry.IScope) arg2).k();
                        if (o1 == null) { block = 46; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 45:
                    try {
                        o1 = ((api.io.sentry.ISpan) o1).b();
                        block = 40; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 46:
                    try {
                        o1 = ((api.io.sentry.SentryClient) self).b;
                        o1 = api.io.sentry.util.TracingUtils.g(arg2, o1);
                        o1 = ((api.io.sentry.PropagationContext) o1).i();
                        block = 40; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 47:
                    try {
                        o9 = o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 48:
                    try {
                        if (o6 == null) { block = 50; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 49:
                    try {
                        o0 = ((api.io.sentry.SentryClient) self).y(arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 50:
                    try {
                        o7 = o0;
                        i10 = 0;
                        o10 = null;
                        o5 = self;
                        o0 = ((api.io.sentry.SentryClient) o5).r(o6, o7, o8, o9, o10);
                        ((api.io.sentry.Hint) arg3).b();
                        if (o0 == null) { block = 54; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 51:
                    try {
                        arg1 = ((api.io.sentry.SentryClient) self).F(o0, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.io.sentry.exception.SentryEnvelopeException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 52:
                    block = 54; continue;
                case 53:
                    o1 = ((api.io.sentry.SentryClient) self).b;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Capturing event %s failed.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o3, arg1);
                    arg1 = api.io.sentry.protocol.SentryId.i;
                case 54:
                    if (arg2 == null) { block = 56; continue; }
                case 55:
                    ((api.io.sentry.SentryClient) self).x(arg2, arg3);
                case 56:
                    return arg1;
            }
        }
    }

    /** l(Lio/sentry/V;Lio/sentry/C;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.IScope) arg1).s();
                    ((api.io.sentry.Hint) arg2).a(arg1);
                case 2:
                    return;
            }
        }
    }

    /** m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SentryEnvelope is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.io.sentry.Hint.$allocate();
                    ((api.io.sentry.Hint) arg2).$init();
                case 2:
                    try {
                        ((api.io.sentry.Hint) arg2).b();
                        arg1 = ((api.io.sentry.SentryClient) self).F(arg1, arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to capture envelope.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    return arg1;
            }
        }
    }

    /** n(Lio/sentry/u1;Lio/sentry/V;)Lio/sentry/u1; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 24; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.IScope) arg2).A();
                    ((api.io.sentry.SentryBaseEvent) arg1).a0(o0);
                case 3:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.IScope) arg2).z();
                    ((api.io.sentry.SentryBaseEvent) arg1).f0(o0);
                case 5:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.io.sentry.IScope) arg2).r();
                    ((api.java.util.HashMap) o0).$init(o1);
                    ((api.io.sentry.SentryBaseEvent) arg1).e0(o0);
                    block = 11; continue;
                case 7:
                    o0 = ((api.io.sentry.IScope) arg2).r();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 8; continue; }
                case 10:
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 8; continue;
                case 11:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).B();
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.IScope) arg2).g();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.io.sentry.SentryBaseEvent) arg1).R(o0);
                    block = 14; continue;
                case 13:
                    o0 = ((api.io.sentry.IScope) arg2).g();
                    ((api.io.sentry.SentryClient) self).I(arg1, o0);
                case 14:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.io.sentry.IScope) arg2).getExtras();
                    ((api.java.util.HashMap) o0).$init(o1);
                    ((api.io.sentry.SentryBaseEvent) arg1).X(o0);
                    block = 20; continue;
                case 16:
                    o0 = ((api.io.sentry.IScope) arg2).getExtras();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 17; continue; }
                case 19:
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 17; continue;
                case 20:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = api.io.sentry.protocol.Contexts.$allocate();
                    arg2 = ((api.io.sentry.IScope) arg2).t();
                    ((api.io.sentry.protocol.Contexts) o1).$init(arg2);
                    arg2 = ((api.java.util.AbstractMap) o1).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.AbstractMap) o0).containsKey(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 23:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.AbstractMap) o0).put(o2, o1);
                    block = 21; continue;
                case 24:
                    return arg1;
            }
        }
    }

    /** p(Lio/sentry/a2;Lio/sentry/V;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 12; continue; }
                case 1:
                    ((api.io.sentry.SentryClient) self).n(arg1, arg2);
                    o0 = ((api.io.sentry.SentryEvent) arg1).v0();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.IScope) arg2).C();
                    ((api.io.sentry.SentryEvent) arg1).G0(o0);
                case 3:
                    o0 = ((api.io.sentry.SentryEvent) arg1).q0();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.IScope) arg2).y();
                    ((api.io.sentry.SentryEvent) arg1).A0(o0);
                case 5:
                    o0 = ((api.io.sentry.IScope) arg2).getLevel();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.io.sentry.IScope) arg2).getLevel();
                    ((api.io.sentry.SentryEvent) arg1).B0(o0);
                case 7:
                    o0 = ((api.io.sentry.IScope) arg2).i();
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = ((api.io.sentry.protocol.Contexts) o1).e();
                    if (o1 != null) { block = 11; continue; }
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = ((api.io.sentry.IScope) arg2).m();
                    o1 = api.io.sentry.TransactionContext.q(o1);
                    ((api.io.sentry.protocol.Contexts) o0).m(o1);
                    block = 11; continue;
                case 10:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.ISpan) o0).q();
                    ((api.io.sentry.protocol.Contexts) o1).m(o0);
                case 11:
                    arg2 = ((api.io.sentry.IScope) arg2).B();
                    arg1 = ((api.io.sentry.SentryClient) self).B(arg1, arg3, arg2);
                case 12:
                    return arg1;
            }
        }
    }

    /** q(Lio/sentry/r2;Lio/sentry/V;)Lio/sentry/r2; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 19; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.IScope) arg2).A();
                    ((api.io.sentry.SentryBaseEvent) arg1).a0(o0);
                case 3:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.io.sentry.IScope) arg2).z();
                    ((api.io.sentry.SentryBaseEvent) arg1).f0(o0);
                case 5:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.io.sentry.IScope) arg2).r();
                    ((api.java.util.HashMap) o0).$init(o1);
                    ((api.io.sentry.SentryBaseEvent) arg1).e0(o0);
                    block = 11; continue;
                case 7:
                    o0 = ((api.io.sentry.IScope) arg2).r();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 8; continue; }
                case 10:
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 8; continue;
                case 11:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = api.io.sentry.protocol.Contexts.$allocate();
                    o2 = ((api.io.sentry.IScope) arg2).t();
                    ((api.io.sentry.protocol.Contexts) o1).$init(o2);
                    o1 = ((api.java.util.AbstractMap) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    i3 = ((api.java.util.AbstractMap) o0).containsKey(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 14:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.AbstractMap) o0).put(o3, o2);
                    block = 12; continue;
                case 15:
                    o0 = ((api.io.sentry.IScope) arg2).i();
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = ((api.io.sentry.protocol.Contexts) o1).e();
                    if (o1 != null) { block = 19; continue; }
                case 16:
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    arg2 = ((api.io.sentry.IScope) arg2).m();
                    arg2 = api.io.sentry.TransactionContext.q(arg2);
                    ((api.io.sentry.protocol.Contexts) o0).m(arg2);
                    block = 19; continue;
                case 18:
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.ISpan) o0).q();
                    ((api.io.sentry.protocol.Contexts) arg2).m(o0);
                case 19:
                    return arg1;
            }
        }
    }

    /** r(Lio/sentry/u1;Ljava/util/List;Lio/sentry/F2;Lio/sentry/V2;Lio/sentry/V0;)Lio/sentry/B1; */
    public static Object r(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getSerializer();
                    o2 = api.io.sentry.SentryEnvelopeItem.y(o2, arg1);
                    ((api.java.util.List) o0).add(o2);
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getSerializer();
                    arg3 = api.io.sentry.SentryEnvelopeItem.C(o2, arg3);
                    ((api.java.util.List) o0).add(arg3);
                case 5:
                    if (arg5 == null) { block = 8; continue; }
                case 6:
                    arg3 = ((api.io.sentry.SentryClient) self).b;
                    l2 = ((api.io.sentry.SentryOptions) arg3).getMaxTraceFileSize();
                    arg3 = ((api.io.sentry.SentryClient) self).b;
                    arg3 = ((api.io.sentry.SentryOptions) arg3).getSerializer();
                    arg3 = api.io.sentry.SentryEnvelopeItem.A(arg5, l2, arg3);
                    ((api.java.util.List) o0).add(arg3);
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.io.sentry.protocol.SentryId.$allocate();
                    arg3 = ((api.io.sentry.ProfilingTraceData) arg5).B();
                    ((api.io.sentry.protocol.SentryId) arg1).$init(arg3);
                case 8:
                    if (arg2 == null) { block = 12; continue; }
                case 9:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 10:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 12; continue; }
                case 11:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.io.sentry.Attachment.class);
                    arg5 = ((api.io.sentry.SentryClient) self).b;
                    arg5 = ((api.io.sentry.SentryOptions) arg5).getSerializer();
                    o2 = ((api.io.sentry.SentryClient) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = ((api.io.sentry.SentryClient) self).b;
                    l3 = ((api.io.sentry.SentryOptions) o3).getMaxAttachmentSize();
                    arg3 = api.io.sentry.SentryEnvelopeItem.w(arg5, o2, arg3, l3);
                    ((api.java.util.List) o0).add(arg3);
                    block = 10; continue;
                case 12:
                    iA2 = ((api.java.util.List) o0).isEmpty();
                    if (iA2 != 0) { block = 14; continue; }
                case 13:
                    arg2 = api.io.sentry.SentryEnvelopeHeader.$allocate();
                    arg3 = ((api.io.sentry.SentryClient) self).b;
                    arg3 = ((api.io.sentry.SentryOptions) arg3).getSdkVersion();
                    ((api.io.sentry.SentryEnvelopeHeader) arg2).$init(arg1, arg3, arg4);
                    arg1 = api.io.sentry.SentryEnvelope.$allocate();
                    ((api.io.sentry.SentryEnvelope) arg1).$init(arg2, o0);
                    return arg1;
                case 14:
                    return o1;
            }
        }
    }

    /** s(Lio/sentry/r2;Lio/sentry/a1;Lio/sentry/V2;Z)Lio/sentry/B1; */
    public static Object s(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = ((api.io.sentry.SentryClient) self).b;
        o1 = ((api.io.sentry.SentryOptions) o1).getSerializer();
        o2 = ((api.io.sentry.SentryClient) self).b;
        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
        arg2 = api.io.sentry.SentryEnvelopeItem.B(o1, o2, arg1, arg2, arg4);
        ((api.java.util.List) o0).add(arg2);
        arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
        arg2 = api.io.sentry.SentryEnvelopeHeader.$allocate();
        oA4 = ((api.io.sentry.SentryClient) self).b;
        oA4 = ((api.io.sentry.SentryOptions) oA4).getSdkVersion();
        ((api.io.sentry.SentryEnvelopeHeader) arg2).$init(arg1, oA4, arg3);
        arg1 = api.io.sentry.SentryEnvelope.$allocate();
        ((api.io.sentry.SentryEnvelope) arg1).$init(arg2, o0);
        return arg1;
    }

    /** t(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryClient) self).b;
                    o0 = ((api.io.sentry.SentryOptions) o0).getBeforeSend();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.io.sentry.SentryOptions$d) o0).a(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryClient) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** u(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/r2; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.io.sentry.SentryClient) self).b;
        ((api.io.sentry.SentryOptions) arg2).getBeforeSendReplay();
        return arg1;
    }

    /** v(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.io.sentry.SentryClient) self).b;
        ((api.io.sentry.SentryOptions) arg2).getBeforeSendTransaction();
        return arg1;
    }

    /** w(Ljava/util/List;)Ljava/util/List; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Attachment.class);
                    i2 = ((api.io.sentry.Attachment) o1).j();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** x(Lio/sentry/V;Lio/sentry/C;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.IScope) arg1).k();
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = api.io.sentry.hints.TransactionEnd.class;
                    i0 = api.io.sentry.util.HintUtils.h(arg2, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = api.io.sentry.util.HintUtils.g(arg2);
                    i1 = (o0 instanceof api.io.sentry.hints.DiskFlushNotification ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.hints.DiskFlushNotification.class);
                    o1 = ((api.io.sentry.ITransaction) arg1).n();
                    ((api.io.sentry.hints.DiskFlushNotification) o0).h(o1);
                    o0 = api.io.sentry.SpanStatus.ABORTED;
                    ((api.io.sentry.ITransaction) arg1).e(o0, i2, arg2);
                    block = 5; continue;
                case 4:
                    arg2 = api.io.sentry.SpanStatus.ABORTED;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.ITransaction) arg1).e(arg2, i2, o0);
                case 5:
                    return;
            }
        }
    }

    /** y(Lio/sentry/C;)Ljava/util/List; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Hint) arg1).e();
                    o1 = ((api.io.sentry.Hint) arg1).g();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).add(o1);
                case 2:
                    o1 = ((api.io.sentry.Hint) arg1).i();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                case 4:
                    arg1 = ((api.io.sentry.Hint) arg1).h();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) o0).add(arg1);
                case 6:
                    return o0;
            }
        }
    }
}
