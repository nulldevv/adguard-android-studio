package lowered.io.sentry;

/** MetricsAggregator.java (io.sentry.w0) */
public final class MetricsAggregator {
    /** Ljava/nio/charset/Charset; */
    public static Object q;
    /** Lio/sentry/ILogger; */
    public Object e;
    /** Lio/sentry/metrics/c; */
    public Object i;
    /** Lio/sentry/A1; */
    public Object j;
    /** Lio/sentry/Y; */
    public volatile Object k;
    public volatile boolean l;
    public volatile boolean m;
    /** Ljava/util/NavigableMap; */
    public Object n;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object o;
    public int p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.MetricsAggregator.q = o0;
        return;
    }

    /** <init>(Lio/sentry/metrics/c;Lio/sentry/ILogger;Lio/sentry/A1;ILio/sentry/q2$b;Lio/sentry/Y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        ((api.java.lang.Object) self).$init();
        iA5 = 0;
        arg5 = null;
        ((api.io.sentry.MetricsAggregator) self).l = iA5;
        ((api.io.sentry.MetricsAggregator) self).m = iA5;
        arg5 = api.java.util.concurrent.ConcurrentSkipListMap.$allocate();
        ((api.java.util.concurrent.ConcurrentSkipListMap) arg5).$init();
        ((api.io.sentry.MetricsAggregator) self).n = arg5;
        arg5 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) arg5).$init();
        ((api.io.sentry.MetricsAggregator) self).o = arg5;
        ((api.io.sentry.MetricsAggregator) self).i = arg1;
        ((api.io.sentry.MetricsAggregator) self).e = arg2;
        ((api.io.sentry.MetricsAggregator) self).j = arg3;
        ((api.io.sentry.MetricsAggregator) self).p = arg4;
        ((api.io.sentry.MetricsAggregator) self).k = arg6;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/metrics/c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
        o3 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
        ((api.io.sentry.SentryOptions) arg1).getBeforeEmitMetricCallback();
        i5 = 0;
        o5 = null;
        o6 = api.io.sentry.NoOpSentryExecutorService.e();
        i4 = 0x186a0;
        o0 = self;
        o1 = arg2;
        ((api.io.sentry.MetricsAggregator) o0).$init(o1, o2, o3, i4, o5, o6);
        return;
    }

    /** i(Ljava/util/Map;)I */
    public static int i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.metrics.Metric.class);
                    i1 = ((api.io.sentry.metrics.Metric) o1).e();
                    i0 = i0 + i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 1;
                case 1:
                    try {
                        ((api.io.sentry.MetricsAggregator) self).l = i0;
                        o1 = ((api.io.sentry.MetricsAggregator) self).k;
                        l2 = 0L;
                        ((api.io.sentry.ISentryExecutorService) o1).a(l2);
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.io.sentry.MetricsAggregator) self).f(i0);
                    return;
                case 3:
                    o0 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Z)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.io.sentry.MetricsAggregator) self).p();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.io.sentry.MetricsAggregator) self).e;
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = "Metrics: total weight exceeded, flushing all buckets";
                    o3 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) oA1).c(o1, o2, o3);
                    arg1 = 1;
                case 3:
                    ((api.io.sentry.MetricsAggregator) self).m = i0;
                    oA1 = ((api.io.sentry.MetricsAggregator) self).n(arg1);
                    i1 = ((api.java.util.Set) oA1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.io.sentry.MetricsAggregator) self).e;
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Metrics: nothing to flush";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) oA1).c(o1, o2, o0);
                    return;
                case 5:
                    o1 = ((api.io.sentry.MetricsAggregator) self).e;
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Metrics: flushing ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.java.util.Set) oA1).size();
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = " buckets";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o4 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    oA1 = ((api.java.util.Set) oA1).iterator();
                    i2 = i0;
                case 6:
                    i3 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) oA1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    ((api.java.lang.Long) o3).longValue();
                    o4 = ((api.io.sentry.MetricsAggregator) self).n;
                    o4 = ((api.java.util.Map) o4).remove(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    if (o4 == null) { block = 6; continue; }
                case 8:
                    bridge.Runtime.lock(o4);
                case 9:
                    try {
                        i5 = api.io.sentry.MetricsAggregator.i(o4);
                        o6 = ((api.io.sentry.MetricsAggregator) self).o;
                        i5 = -i5;
                        ((api.java.util.concurrent.atomic.AtomicInteger) o6).addAndGet(i5);
                        i5 = ((api.java.util.Map) o4).size();
                        i2 = i2 + i5;
                        ((api.java.util.Map) o1).put(o3, o4);
                        bridge.Runtime.unlock(o4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        oA1 = caughtError;
                        bridge.Runtime.unlock(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    throw (Throwable) oA1;
                case 12:
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    oA1 = ((api.io.sentry.MetricsAggregator) self).e;
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Metrics: only empty buckets found";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) oA1).c(o1, o2, o0);
                    return;
                case 14:
                    oA1 = ((api.io.sentry.MetricsAggregator) self).e;
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Metrics: capturing metrics";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) oA1).c(o2, o3, o0);
                    oA1 = ((api.io.sentry.MetricsAggregator) self).i;
                    o0 = api.io.sentry.metrics.EncodedMetrics.$allocate();
                    ((api.io.sentry.metrics.EncodedMetrics) o0).$init(o1);
                    ((api.io.sentry.metrics.IMetricsClient) oA1).f(o0);
                    return;
            }
        }
    }

    /** n(Z)Ljava/util/Set; */
    public static Object n(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.io.sentry.MetricsAggregator) self).n;
                    oA1 = ((api.java.util.SortedMap) oA1).keySet();
                    return oA1;
                case 2:
                    l0 = ((api.io.sentry.MetricsAggregator) self).v();
                    l0 = api.io.sentry.metrics.MetricsHelper.b(l0);
                    l0 = api.io.sentry.metrics.MetricsHelper.c(l0);
                    oA1 = ((api.io.sentry.MetricsAggregator) self).n;
                    o0 = api.java.lang.Long.valueOf(l0);
                    i1 = 1;
                    oA1 = ((api.java.util.NavigableMap) oA1).headMap(o0, i1);
                    oA1 = ((api.java.util.SortedMap) oA1).keySet();
                    return oA1;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.MetricsAggregator) self).n;
                    i0 = ((api.java.util.Map) o0).size();
                    o1 = ((api.io.sentry.MetricsAggregator) self).o;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).get();
                    i0 = i0 + i1;
                    i1 = ((api.io.sentry.MetricsAggregator) self).p;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.MetricsAggregator) self).f(i0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.MetricsAggregator) self).l;
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.MetricsAggregator) self).n;
                        i0 = ((api.java.util.Map) o0).isEmpty();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.io.sentry.MetricsAggregator) self).k;
                        l1 = 5000L;
                        ((api.io.sentry.ISentryExecutorService) o0).b(self, l1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o0;
            }
        }
    }

    /** v()J */
    public static long v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L, l1 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
        o1 = ((api.io.sentry.MetricsAggregator) self).j;
        o1 = ((api.io.sentry.SentryDateProvider) o1).now();
        l1 = ((api.io.sentry.SentryDate) o1).j();
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        return l0;
    }
}
