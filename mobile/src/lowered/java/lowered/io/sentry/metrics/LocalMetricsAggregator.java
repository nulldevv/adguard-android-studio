package lowered.io.sentry.metrics;

/** LocalMetricsAggregator.java (io.sentry.metrics.d) */
public final class LocalMetricsAggregator {
    /** Ljava/util/Map; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.io.sentry.metrics.LocalMetricsAggregator) self).a = o0;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o15 = null, o16 = null;
        int i4 = 0, i7 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o2 = ((api.io.sentry.metrics.LocalMetricsAggregator) o1).a;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        o3 = ((api.io.sentry.metrics.LocalMetricsAggregator) o1).a;
                        o3 = ((api.java.util.Map) o3).entrySet();
                        o3 = ((api.java.util.Set) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                        o5 = ((api.java.util.Map$Entry) o4).getKey();
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        api.java.util.Objects.requireNonNull(o5);
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        o4 = ((api.java.util.Map$Entry) o4).getValue();
                        o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                        o4 = ((api.java.util.Map) o4).values();
                        o4 = ((api.java.util.Collection) o4).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i7 = ((api.java.util.Iterator) o4).hasNext();
                        if (i7 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o7 = ((api.java.util.Iterator) o4).next();
                        o7 = bridge.Runtime.cast(o7, api.io.sentry.metrics.GaugeMetric.class);
                        o15 = api.io.sentry.protocol.MetricSummary.$allocate();
                        l9 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) o7).i());
                        l11 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) o7).h());
                        l13 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) o7).j());
                        i16 = ((api.io.sentry.metrics.GaugeMetric) o7).g();
                        o7 = ((api.io.sentry.metrics.Metric) o7).b();
                        o8 = o15;
                        o1 = o15;
                        i15 = i16;
                        o16 = o7;
                        ((api.io.sentry.protocol.MetricSummary) o8).$init(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), i15, o16);
                        ((api.java.util.List) o6).add(o1);
                        o1 = self;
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
                        ((api.java.util.Map) o0).put(o5, o6);
                        o1 = self;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o2);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    throw (Throwable) o0;
            }
        }
    }
}
