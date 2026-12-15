package lowered.io.sentry.clientreport;

/** AtomicClientReportStorage.java (io.sentry.clientreport.b) */
public final class AtomicClientReportStorage {
    /** Lio/sentry/util/m; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.util.LazyEvaluator.$allocate();
        o1 = api.io.sentry.clientreport.a.$allocate();
        ((api.io.sentry.clientreport.a) o1).$init();
        ((api.io.sentry.util.LazyEvaluator) o0).$init(o1);
        ((api.io.sentry.clientreport.AtomicClientReportStorage) self).a = o0;
        return;
    }

    /** c()Ljava/util/Map; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.clientreport.AtomicClientReportStorage.d();
        return o0;
    }

    /** d()Ljava/util/Map; */
    public static Object d() throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        long l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    o1 = api.io.sentry.clientreport.DiscardReason.values();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 6; continue; }
                case 2:
                    o5 = ((Object[]) o1)[i4];
                    o6 = api.io.sentry.DataCategory.values();
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = i3;
                case 3:
                    if (i8 >= i7) { block = 5; continue; }
                case 4:
                    o9 = ((Object[]) o6)[i8];
                    o10 = api.io.sentry.clientreport.ClientReportKey.$allocate();
                    o11 = ((api.io.sentry.clientreport.DiscardReason) o5).getReason();
                    o9 = ((api.io.sentry.DataCategory) o9).getCategory();
                    ((api.io.sentry.clientreport.ClientReportKey) o10).$init(o11, o9);
                    o9 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
                    l11 = 0L;
                    ((api.java.util.concurrent.atomic.AtomicLong) o9).$init(l11);
                    ((api.java.util.Map) o0).put(o10, o9);
                    i8 = i8 + 1;
                    block = 3; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.Collections.unmodifiableMap(o0);
                    return o0;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.io.sentry.clientreport.AtomicClientReportStorage) self).a;
                    o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.concurrent.atomic.AtomicLong.class);
                    l4 = 0L;
                    l6 = ((api.java.util.concurrent.atomic.AtomicLong) o3).getAndSet(l4);
                    o3 = api.java.lang.Long.valueOf(l6);
                    i4 = Long.compare(l6, l4);
                    if (i4 <= 0) { block = 1; continue; }
                case 3:
                    o4 = api.io.sentry.clientreport.DiscardedEvent.$allocate();
                    o5 = ((api.java.util.Map$Entry) o2).getKey();
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.clientreport.ClientReportKey.class);
                    o5 = ((api.io.sentry.clientreport.ClientReportKey) o5).b();
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.clientreport.ClientReportKey.class);
                    o2 = ((api.io.sentry.clientreport.ClientReportKey) o2).a();
                    ((api.io.sentry.clientreport.DiscardedEvent) o4).$init(o5, o2, o3);
                    ((api.java.util.List) o0).add(o4);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** b(Lio/sentry/clientreport/d;Ljava/lang/Long;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.clientreport.AtomicClientReportStorage) self).a;
                    o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.atomic.AtomicLong.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg2).longValue();
                    ((api.java.util.concurrent.atomic.AtomicLong) arg1).addAndGet(l0);
                case 2:
                    return;
            }
        }
    }
}
