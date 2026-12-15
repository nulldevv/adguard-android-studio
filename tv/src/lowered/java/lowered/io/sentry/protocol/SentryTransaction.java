package lowered.io.sentry.protocol;

/** SentryTransaction.java (io.sentry.protocol.y) */
public final class SentryTransaction {
    public String A;
    /** Ljava/util/Map; */
    public Object B;
    /** Ljava/util/Map; */
    public Object C;
    /** Lio/sentry/protocol/z; */
    public Object D;
    /** Ljava/util/Map; */
    public Object E;
    public String w;
    /** Ljava/lang/Double; */
    public Object x;
    /** Ljava/lang/Double; */
    public Object y;
    /** Ljava/util/List; */
    public Object z;

    /** <init>(Lio/sentry/D2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) arg1).n();
                    ((api.io.sentry.SentryBaseEvent) self).$init(o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.protocol.SentryTransaction) self).z = o0;
                    o0 = "transaction";
                    ((api.io.sentry.protocol.SentryTransaction) self).A = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.io.sentry.protocol.SentryTransaction) self).B = o0;
                    o0 = "sentryTracer is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = ((api.io.sentry.SentryTracer) arg1).x();
                    l0 = ((api.io.sentry.SentryDate) o0).j();
                    l0 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.l(l0));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    ((api.io.sentry.protocol.SentryTransaction) self).x = o0;
                    o0 = ((api.io.sentry.SentryTracer) arg1).x();
                    o1 = ((api.io.sentry.SentryTracer) arg1).s();
                    l0 = ((api.io.sentry.SentryDate) o0).i(o1);
                    l0 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.l(l0));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    ((api.io.sentry.protocol.SentryTransaction) self).y = o0;
                    o0 = ((api.io.sentry.SentryTracer) arg1).getName();
                    ((api.io.sentry.protocol.SentryTransaction) self).w = o0;
                    o0 = ((api.io.sentry.SentryTracer) arg1).L();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Span.class);
                    o2 = api.java.lang.Boolean.TRUE;
                    o3 = ((api.io.sentry.Span) o1).M();
                    i2 = ((api.java.lang.Boolean) o2).$equals(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).z;
                    o3 = api.io.sentry.protocol.SentrySpan.$allocate();
                    ((api.io.sentry.protocol.SentrySpan) o3).$init(o1);
                    ((api.java.util.List) o2).add(o3);
                    block = 1; continue;
                case 4:
                    o0 = ((api.io.sentry.SentryBaseEvent) self).C();
                    o1 = ((api.io.sentry.SentryTracer) arg1).M();
                    ((api.java.util.AbstractMap) o0).putAll(o1);
                    o1 = ((api.io.sentry.SentryTracer) arg1).q();
                    o11 = api.io.sentry.SpanContext.$allocate();
                    o3 = ((api.io.sentry.SpanContext) o1).k();
                    o4 = ((api.io.sentry.SpanContext) o1).h();
                    o5 = ((api.io.sentry.SpanContext) o1).d();
                    o6 = ((api.io.sentry.SpanContext) o1).b();
                    o7 = ((api.io.sentry.SpanContext) o1).a();
                    o8 = ((api.io.sentry.SpanContext) o1).g();
                    o9 = ((api.io.sentry.SpanContext) o1).i();
                    o10 = ((api.io.sentry.SpanContext) o1).c();
                    o2 = o11;
                    ((api.io.sentry.SpanContext) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    ((api.io.sentry.protocol.Contexts) o0).m(o11);
                    o0 = ((api.io.sentry.SpanContext) o1).j();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) self).d0(o2, o1);
                    block = 5; continue;
                case 7:
                    o0 = ((api.io.sentry.SentryTracer) arg1).N();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.io.sentry.SentryBaseEvent) self).W(o2, o1);
                    block = 9; continue;
                case 11:
                    o0 = api.io.sentry.protocol.TransactionInfo.$allocate();
                    o1 = ((api.io.sentry.SentryTracer) arg1).w();
                    o1 = ((api.io.sentry.protocol.TransactionNameSource) o1).apiName();
                    ((api.io.sentry.protocol.TransactionInfo) o0).$init(o1);
                    ((api.io.sentry.protocol.SentryTransaction) self).D = o0;
                    arg1 = ((api.io.sentry.SentryTracer) arg1).O();
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.io.sentry.metrics.LocalMetricsAggregator) arg1).a();
                    ((api.io.sentry.protocol.SentryTransaction) self).C = arg1;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.protocol.SentryTransaction) self).C = arg1;
                case 14:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lio/sentry/protocol/z;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.SentryBaseEvent) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.protocol.SentryTransaction) self).z = o0;
                    o1 = "transaction";
                    ((api.io.sentry.protocol.SentryTransaction) self).A = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.io.sentry.protocol.SentryTransaction) self).B = o1;
                    ((api.io.sentry.protocol.SentryTransaction) self).w = arg1;
                    ((api.io.sentry.protocol.SentryTransaction) self).x = arg2;
                    ((api.io.sentry.protocol.SentryTransaction) self).y = arg3;
                    ((api.java.util.List) o0).addAll(arg4);
                    ((api.java.util.Map) o1).putAll(arg5);
                    arg1 = ((api.java.util.List) arg4).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.SentrySpan.class);
                    arg3 = ((api.io.sentry.protocol.SentryTransaction) self).B;
                    arg2 = ((api.io.sentry.protocol.SentrySpan) arg2).c();
                    ((api.java.util.Map) arg3).putAll(arg2);
                    block = 1; continue;
                case 3:
                    ((api.io.sentry.protocol.SentryTransaction) self).D = arg7;
                    ((api.io.sentry.protocol.SentryTransaction) self).C = arg6;
                    return;
            }
        }
    }

    /** g0(Lio/sentry/protocol/y;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) arg1).w = arg2;
        return arg2;
    }

    /** h0(Lio/sentry/protocol/y;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object h0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) arg1).x = arg2;
        return arg2;
    }

    /** i0(Lio/sentry/protocol/y;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object i0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) arg1).y = arg2;
        return arg2;
    }

    /** j0(Lio/sentry/protocol/y;)Ljava/util/List; */
    public static Object j0(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SentryTransaction) arg1).z;
        return arg1;
    }

    /** k0(Lio/sentry/protocol/y;)Ljava/util/Map; */
    public static Object k0(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SentryTransaction) arg1).B;
        return arg1;
    }

    /** l0(Lio/sentry/protocol/y;Ljava/util/Map;)Ljava/util/Map; */
    public static Object l0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) arg1).C = arg2;
        return arg2;
    }

    /** m0(Lio/sentry/protocol/y;Lio/sentry/protocol/z;)Lio/sentry/protocol/z; */
    public static Object m0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) arg1).D = arg2;
        return arg2;
    }

    /** n0(Ljava/lang/Double;)Ljava/math/BigDecimal; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
        arg1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l0));
        i0 = 6;
        o1 = api.java.math.RoundingMode.DOWN;
        arg1 = ((api.java.math.BigDecimal) arg1).setScale(i0, o1);
        return arg1;
    }

    /** o0()Ljava/util/Map; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryTransaction) self).B;
        return o0;
    }

    /** p0()Lio/sentry/X2; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) self).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.SpanContext) o0).g();
                    return o0;
            }
        }
    }

    /** q0()Ljava/util/List; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryTransaction) self).z;
        return o0;
    }

    /** r0()Z */
    public static int r0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).y;
                    if (o0 == null) { block = 2; continue; }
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

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).p0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.io.sentry.TracesSamplingDecision) o0).d();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
            }
        }
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).w;
                    o1 = "transaction";
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).w;
                    ((api.io.sentry.ObjectWriter) o0).c(o2);
                case 2:
                    o0 = "start_timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).x;
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).n0(o2);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o2);
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).y;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).y;
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).n0(o2);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o2);
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).z;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "spans";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).z;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o2);
                case 6:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).B;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "measurements";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryTransaction) self).B;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).C;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = "_metrics_summary";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryTransaction) self).C;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 11:
                    o0 = "transaction_info";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryTransaction) self).D;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = api.io.sentry.SentryBaseEvent$b.$allocate();
                    ((api.io.sentry.SentryBaseEvent$b) o0).$init();
                    ((api.io.sentry.SentryBaseEvent$b) o0).a(self, arg1, arg2);
                    o0 = ((api.io.sentry.protocol.SentryTransaction) self).E;
                    if (o0 == null) { block = 15; continue; }
                case 12:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) self).E;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 13; continue;
                case 15:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** t0(Ljava/util/Map;)V */
    public static void t0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryTransaction) self).E = arg1;
        return;
    }
}
