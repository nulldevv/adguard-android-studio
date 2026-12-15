package lowered.io.sentry.clientreport;

/** ClientReportRecorder.java (io.sentry.clientreport.e) */
public final class ClientReportRecorder {
    /** Lio/sentry/clientreport/i; */
    public Object a;
    /** Lio/sentry/q2; */
    public Object b;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.clientreport.ClientReportRecorder) self).b = arg1;
        arg1 = api.io.sentry.clientreport.AtomicClientReportStorage.$allocate();
        ((api.io.sentry.clientreport.AtomicClientReportStorage) arg1).$init();
        ((api.io.sentry.clientreport.ClientReportRecorder) self).a = arg1;
        return;
    }

    /** a(Lio/sentry/clientreport/f;Lio/sentry/i;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = 1L;
        ((api.io.sentry.clientreport.ClientReportRecorder) self).c(arg1, arg2, l0);
        return;
    }

    /** b(Lio/sentry/clientreport/f;Lio/sentry/B1;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        arg2 = ((api.io.sentry.SentryEnvelope) arg2).c();
                        arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.java.util.Iterator) arg2).hasNext();
                        if (i0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.java.util.Iterator) arg2).next();
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryEnvelopeItem.class);
                        ((api.io.sentry.clientreport.ClientReportRecorder) self).e(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 3; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Unable to record lost envelope.";
                    ((api.io.sentry.ILogger) arg2).a(o0, arg1, o2, o1);
                case 7:
                    return;
            }
        }
    }

    /** c(Lio/sentry/clientreport/f;Lio/sentry/i;J)V */
    public static void c(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.io.sentry.clientreport.DiscardReason) arg1).getReason();
                        arg2 = ((api.io.sentry.DataCategory) arg2).getCategory();
                        oA3 = api.java.lang.Long.valueOf(arg3);
                        ((api.io.sentry.clientreport.ClientReportRecorder) self).g(arg1, arg2, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    oA3 = api.io.sentry.SentryLevel.ERROR;
                    iA4 = 0;
                    oA4 = null;
                    oA4 = new api.java.lang.Object[iA4];
                    o0 = "Unable to record lost event.";
                    ((api.io.sentry.ILogger) arg2).a(oA3, arg1, o0, oA4);
                case 3:
                    return;
            }
        }
    }

    /** d(Lio/sentry/B1;)Lio/sentry/B1; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.clientreport.ClientReportRecorder) self).h();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        o2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "Attaching client report to envelope.";
                        o5 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        o3 = ((api.io.sentry.SentryEnvelope) arg1).c();
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.SentryEnvelopeItem.class);
                        ((api.java.util.List) o2).add(o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                        o3 = ((api.io.sentry.SentryOptions) o3).getSerializer();
                        o0 = api.io.sentry.SentryEnvelopeItem.x(o3, o0);
                        ((api.java.util.List) o2).add(o0);
                        o0 = api.io.sentry.SentryEnvelope.$allocate();
                        o3 = ((api.io.sentry.SentryEnvelope) arg1).b();
                        ((api.io.sentry.SentryEnvelope) o0).$init(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    return o0;
                case 9:
                    o2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Unable to attach client report to envelope.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o2).a(o3, o0, o4, o1);
                    return arg1;
            }
        }
    }

    /** e(Lio/sentry/clientreport/f;Lio/sentry/Y1;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        long l3 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        o1 = ((api.io.sentry.SentryEnvelopeItem) arg2).F();
                        o1 = ((api.io.sentry.SentryEnvelopeItemHeader) o1).b();
                        o2 = api.io.sentry.SentryItemType.ClientReport;
                        i2 = ((api.java.lang.Object) o2).$equals(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    try {
                        arg1 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getSerializer();
                        arg1 = ((api.io.sentry.SentryEnvelopeItem) arg2).D(arg1);
                        ((api.io.sentry.clientreport.ClientReportRecorder) self).i(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 15; continue;
                case 7:
                    arg1 = caughtError;
                    block = 14; continue;
                case 8:
                    try {
                        arg1 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        arg2 = api.io.sentry.SentryLevel.ERROR;
                        o1 = "Unable to restore counts from previous client report.";
                        o2 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg1).c(arg2, o1, o2);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.io.sentry.clientreport.ClientReportRecorder) self).f(o1);
                        o2 = api.io.sentry.DataCategory.Transaction;
                        i2 = ((api.java.lang.Object) o1).$equals(o2);
                        l3 = 1L;
                        if (i2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                        o2 = ((api.io.sentry.SentryOptions) o2).getSerializer();
                        arg2 = ((api.io.sentry.SentryEnvelopeItem) arg2).G(o2);
                        if (arg2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        arg2 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                        o2 = ((api.io.sentry.clientreport.DiscardReason) arg1).getReason();
                        o5 = api.io.sentry.DataCategory.Span;
                        o5 = ((api.io.sentry.DataCategory) o5).getCategory();
                        iA2 = ((api.java.util.List) arg2).size();
                        l6 = (long) iA2;
                        l6 = l6 + l3;
                        arg2 = api.java.lang.Long.valueOf(l6);
                        ((api.io.sentry.clientreport.ClientReportRecorder) self).g(o2, o5, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        arg1 = ((api.io.sentry.clientreport.DiscardReason) arg1).getReason();
                        arg2 = ((api.io.sentry.DataCategory) o1).getCategory();
                        o1 = api.java.lang.Long.valueOf(l3);
                        ((api.io.sentry.clientreport.ClientReportRecorder) self).g(arg1, arg2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg2 = ((api.io.sentry.clientreport.ClientReportRecorder) self).b;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Unable to record lost envelope item.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg2).a(o1, arg1, o2, o0);
                case 15:
                    return;
            }
        }
    }

    /** f(Lio/sentry/g2;)Lio/sentry/i; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.SentryItemType.Event;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.DataCategory.Error;
                    return arg1;
                case 2:
                    o0 = api.io.sentry.SentryItemType.Session;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.DataCategory.Session;
                    return arg1;
                case 4:
                    o0 = api.io.sentry.SentryItemType.Transaction;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.io.sentry.DataCategory.Transaction;
                    return arg1;
                case 6:
                    o0 = api.io.sentry.SentryItemType.UserFeedback;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.io.sentry.DataCategory.UserReport;
                    return arg1;
                case 8:
                    o0 = api.io.sentry.SentryItemType.Profile;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.io.sentry.DataCategory.Profile;
                    return arg1;
                case 10:
                    o0 = api.io.sentry.SentryItemType.Statsd;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.io.sentry.DataCategory.MetricBucket;
                    return arg1;
                case 12:
                    o0 = api.io.sentry.SentryItemType.Attachment;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.io.sentry.DataCategory.Attachment;
                    return arg1;
                case 14:
                    o0 = api.io.sentry.SentryItemType.CheckIn;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.io.sentry.DataCategory.Monitor;
                    return arg1;
                case 16:
                    o0 = api.io.sentry.SentryItemType.ReplayVideo;
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.io.sentry.DataCategory.Replay;
                    return arg1;
                case 18:
                    arg1 = api.io.sentry.DataCategory.Default;
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.clientreport.ClientReportKey.$allocate();
        ((api.io.sentry.clientreport.ClientReportKey) o0).$init(arg1, arg2);
        arg1 = ((api.io.sentry.clientreport.ClientReportRecorder) self).a;
        ((api.io.sentry.clientreport.IClientReportStorage) arg1).b(o0, arg3);
        return;
    }

    /** h()Lio/sentry/clientreport/c; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.DateUtils.c();
                    o1 = ((api.io.sentry.clientreport.ClientReportRecorder) self).a;
                    o1 = ((api.io.sentry.clientreport.IClientReportStorage) o1).a();
                    i2 = ((api.java.util.List) o1).isEmpty();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o2 = api.io.sentry.clientreport.ClientReport.$allocate();
                    ((api.io.sentry.clientreport.ClientReport) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** i(Lio/sentry/clientreport/c;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.io.sentry.clientreport.ClientReport) arg1).a();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.clientreport.DiscardedEvent.class);
                    o1 = ((api.io.sentry.clientreport.DiscardedEvent) o0).c();
                    o2 = ((api.io.sentry.clientreport.DiscardedEvent) o0).a();
                    o0 = ((api.io.sentry.clientreport.DiscardedEvent) o0).b();
                    ((api.io.sentry.clientreport.ClientReportRecorder) self).g(o1, o2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
