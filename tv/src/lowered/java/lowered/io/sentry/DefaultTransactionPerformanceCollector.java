package lowered.io.sentry;

/** DefaultTransactionPerformanceCollector.java (io.sentry.m) */
public final class DefaultTransactionPerformanceCollector {
    /** Ljava/lang/Object; */
    public Object a;
    /** Ljava/util/Timer; */
    public volatile Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;
    /** Lio/sentry/q2; */
    public Object g;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object h;
    public long i;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).a = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c = o0;
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).h = o0;
                    l2 = 0L;
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).i = l2;
                    o0 = "The options object is required.";
                    o0 = api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryOptions.class);
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).d = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e = o0;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getPerformanceCollectors();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.IPerformanceCollector.class);
                    i2 = (o0 instanceof api.io.sentry.IPerformanceSnapshotCollector ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).d;
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.IPerformanceSnapshotCollector.class);
                    ((api.java.util.List) o2).add(o3);
                case 4:
                    i2 = (o0 instanceof api.io.sentry.IPerformanceContinuousCollector ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o2 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.java.util.List) o2).add(o0);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).d;
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                case 9:
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).f = i1;
                    return;
            }
        }
    }

    /** e(Lio/sentry/m;Lio/sentry/b0;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.DefaultTransactionPerformanceCollector) arg1).j(arg2);
        return;
    }

    /** f(Lio/sentry/m;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) arg1).d;
        return arg1;
    }

    /** g(Lio/sentry/m;)J */
    public static long g(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) arg1).i;
        return l0;
    }

    /** h(Lio/sentry/m;J)J */
    public static long h(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.DefaultTransactionPerformanceCollector) arg1).i = arg2;
        return arg2;
    }

    /** i(Lio/sentry/m;)Ljava/util/Map; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) arg1).c;
        return arg1;
    }

    /** a(Lio/sentry/a0;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.io.sentry.IPerformanceContinuousCollector) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Lio/sentry/a0;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.io.sentry.IPerformanceContinuousCollector) o1).b(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Lio/sentry/b0;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.ITransaction) arg1).getName();
                    o3 = ((api.io.sentry.ISpan) arg1).q();
                    o3 = ((api.io.sentry.SpanContext) o3).k();
                    o3 = ((api.io.sentry.protocol.SentryId) o3).$toString();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o3 = "stop collecting performance info for transactions %s (%s)";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c;
                    o1 = ((api.io.sentry.ITransaction) arg1).n();
                    o1 = ((api.io.sentry.protocol.SentryId) o1).$toString();
                    o0 = ((api.java.util.Map) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.io.sentry.IPerformanceContinuousCollector) o2).a(arg1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c;
                    iA1 = ((api.java.util.Map) arg1).isEmpty();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) self).close();
                case 5:
                    return o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "stop collecting all performance info for transactions";
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o4);
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c;
                    ((api.java.util.Map) o0).clear();
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.io.sentry.IPerformanceContinuousCollector) o1).clear();
                    block = 1; continue;
                case 3:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).h;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).getAndSet(i3);
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).a;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b;
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b;
                        ((api.java.util.Timer) o1).cancel();
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b = o1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) o1;
                case 11:
                    return;
            }
        }
    }

    /** d(Lio/sentry/b0;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).f;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o1 = "No collector found. Performance stats will not be captured during transactions.";
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, o2);
                    return;
                case 2:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IPerformanceContinuousCollector.class);
                    ((api.io.sentry.IPerformanceContinuousCollector) o1).b(arg1);
                    block = 3; continue;
                case 5:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c;
                    o1 = ((api.io.sentry.ITransaction) arg1).n();
                    o1 = ((api.io.sentry.protocol.SentryId) o1).$toString();
                    i0 = ((api.java.util.Map) o0).containsKey(o1);
                    if (i0 != 0) { block = 10; continue; }
                case 6:
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c;
                    o1 = ((api.io.sentry.ITransaction) arg1).n();
                    o1 = ((api.io.sentry.protocol.SentryId) o1).$toString();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.java.util.Map) o0).put(o1, o2);
                case 7:
                    try {
                        o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g;
                        o0 = ((api.io.sentry.SentryOptions) o0).getExecutorService();
                        o1 = api.io.sentry.l.$allocate();
                        ((api.io.sentry.l) o1).$init(self, arg1);
                        l2 = 30000L;
                        ((api.io.sentry.ISentryExecutorService) o0).b(o1, l2);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).g;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Failed to call the executor. Performance collector will not be automatically finished. Did you call Sentry.close()?";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 10:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).h;
                    i0 = 1;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).getAndSet(i0);
                    if (iA1 != 0) { block = 18; continue; }
                case 11:
                    arg1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).a;
                    bridge.Runtime.lock(arg1);
                case 12:
                    try {
                        o1 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b;
                        if (o1 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o1 = api.java.util.Timer.$allocate();
                        ((api.java.util.Timer) o1).$init(i0);
                        ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b = o1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b;
                        o1 = api.io.sentry.DefaultTransactionPerformanceCollector$a.$allocate();
                        ((api.io.sentry.DefaultTransactionPerformanceCollector$a) o1).$init(self);
                        l2 = 0L;
                        ((api.java.util.Timer) o0).schedule(o1, l2);
                        o5 = api.io.sentry.DefaultTransactionPerformanceCollector$b.$allocate();
                        ((api.io.sentry.DefaultTransactionPerformanceCollector$b) o5).$init(self);
                        o4 = ((api.io.sentry.DefaultTransactionPerformanceCollector) self).b;
                        l6 = 100L;
                        l8 = 100L;
                        ((api.java.util.Timer) o4).scheduleAtFixedRate(o5, l6, l8);
                        bridge.Runtime.unlock(arg1);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    throw (Throwable) o0;
                case 18:
                    return;
            }
        }
    }

    /** j(Lio/sentry/b0;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.DefaultTransactionPerformanceCollector) self).c(arg1);
        return;
    }
}
