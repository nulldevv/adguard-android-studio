package lowered.io.sentry.protocol;

/** SentrySpan.java (io.sentry.protocol.u$a) */
public final class SentrySpan$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Exception; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Missing required field \"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        o1 = api.io.sentry.SentryLevel.ERROR;
        ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
        return o0;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SentrySpan$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/u; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i22 = 0;
        long l11 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                case 1:
                    o3 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o18 = o13;
                    o13 = "trace_id";
                    o19 = o12;
                    o12 = "op";
                    o20 = o11;
                    o11 = "start_timestamp";
                    o21 = o9;
                    o9 = "span_id";
                    if (o3 != o0) { block = 73; continue; }
                case 2:
                    o0 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o0).$hashCode();
                    i3 = ((api.java.lang.String) o0).$hashCode();
                    i22 = -1;
                    switch (i3) {
                        case -2011840976: block = 40; continue;
                        case -1757797477: block = 37; continue;
                        case -1724546052: block = 34; continue;
                        case -1526966919: block = 31; continue;
                        case -1008619738: block = 28; continue;
                        case -892481550: block = 25; continue;
                        case -682561045: block = 22; continue;
                        case -362243017: block = 19; continue;
                        case 3553: block = 16; continue;
                        case 3076010: block = 13; continue;
                        case 3552281: block = 10; continue;
                        case 55126294: block = 7; continue;
                        case 1270300245: block = 4; continue;
                    }
                case 3:
                    block = 43; continue;
                case 4:
                    i3 = ((api.java.lang.String) o0).$equals(o13);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 43; continue;
                case 6:
                    i22 = 12;
                    block = 43; continue;
                case 7:
                    o3 = "timestamp";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 43; continue;
                case 9:
                    i22 = 11;
                    block = 43; continue;
                case 10:
                    o3 = "tags";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 43; continue;
                case 12:
                    i22 = 10;
                    block = 43; continue;
                case 13:
                    o3 = "data";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 43; continue;
                case 15:
                    i22 = 9;
                    block = 43; continue;
                case 16:
                    i3 = ((api.java.lang.String) o0).$equals(o12);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 43; continue;
                case 18:
                    i22 = 8;
                    block = 43; continue;
                case 19:
                    o3 = "measurements";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 43; continue;
                case 21:
                    i22 = 7;
                    block = 43; continue;
                case 22:
                    o3 = "_metrics_summary";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 43; continue;
                case 24:
                    i22 = 6;
                    block = 43; continue;
                case 25:
                    o3 = "status";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 43; continue;
                case 27:
                    i22 = 5;
                    block = 43; continue;
                case 28:
                    o3 = "origin";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 43; continue;
                case 30:
                    i22 = 4;
                    block = 43; continue;
                case 31:
                    i3 = ((api.java.lang.String) o0).$equals(o11);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 43; continue;
                case 33:
                    i22 = 3;
                    block = 43; continue;
                case 34:
                    o3 = "description";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 43; continue;
                case 36:
                    i22 = 2;
                    block = 43; continue;
                case 37:
                    o3 = "parent_span_id";
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 39; continue; }
                case 38:
                    block = 43; continue;
                case 39:
                    i22 = 1;
                    block = 43; continue;
                case 40:
                    i3 = ((api.java.lang.String) o0).$equals(o9);
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i22 = 0;
                    o22 = null;
                case 43:
                    switch (i22) {
                        case 0: block = 71; continue;
                        case 1: block = 70; continue;
                        case 2: block = 69; continue;
                        case 3: block = 64; continue;
                        case 4: block = 63; continue;
                        case 5: block = 62; continue;
                        case 6: block = 61; continue;
                        case 7: block = 60; continue;
                        case 8: block = 59; continue;
                        case 9: block = 58; continue;
                        case 10: block = 57; continue;
                        case 11: block = 52; continue;
                        case 12: block = 51; continue;
                    }
                case 44:
                    if (o15 != null) { block = 46; continue; }
                case 45:
                    o15 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o15).$init();
                case 46:
                    ((api.io.sentry.ObjectReader) o1).T(o2, o15, o0);
                case 47:
                    o13 = o18;
                case 48:
                    o12 = o19;
                case 49:
                    o11 = o20;
                case 50:
                    o9 = o21;
                    block = 72; continue;
                case 51:
                    o0 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o0).$init();
                    o7 = ((api.io.sentry.protocol.SentryId$a) o0).b(o1, o2);
                    block = 47; continue;
                case 52:
                    try {
                        o6 = ((api.io.sentry.ObjectReader) arg1).Y();
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 54; continue;
                    }
                case 53:
                    block = 47; continue;
                case 54:
                    o0 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    l11 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.b(o0));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l11));
                    o6 = o0;
                    block = 47; continue;
                case 56:
                    i6 = 0;
                    o6 = null;
                    block = 47; continue;
                case 57:
                    o0 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    block = 47; continue;
                case 58:
                    o0 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o17 = o0;
                    o17 = bridge.Runtime.cast(o17, api.java.util.Map.class);
                    block = 47; continue;
                case 59:
                    o10 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 47; continue;
                case 60:
                    o0 = api.io.sentry.protocol.MeasurementValue$a.$allocate();
                    ((api.io.sentry.protocol.MeasurementValue$a) o0).$init();
                    o14 = ((api.io.sentry.ObjectReader) o1).S(o2, o0);
                    block = 47; continue;
                case 61:
                    o0 = api.io.sentry.protocol.MetricSummary$a.$allocate();
                    ((api.io.sentry.protocol.MetricSummary$a) o0).$init();
                    o16 = ((api.io.sentry.ObjectReader) o1).B(o2, o0);
                    block = 47; continue;
                case 62:
                    o0 = api.io.sentry.SpanStatus$a.$allocate();
                    ((api.io.sentry.SpanStatus$a) o0).$init();
                    o0 = ((api.io.sentry.ObjectReader) o1).q0(o2, o0);
                    o12 = o0;
                    o12 = bridge.Runtime.cast(o12, api.io.sentry.SpanStatus.class);
                    o13 = o18;
                    block = 49; continue;
                case 63:
                    o13 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 48; continue;
                case 64:
                    try {
                        o5 = ((api.io.sentry.ObjectReader) arg1).Y();
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 66; continue;
                    }
                case 65:
                    block = 47; continue;
                case 66:
                    o0 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o0 == null) { block = 68; continue; }
                case 67:
                    l11 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.b(o0));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l11));
                    o5 = o0;
                    block = 47; continue;
                case 68:
                    i5 = 0;
                    o5 = null;
                    block = 47; continue;
                case 69:
                    o11 = ((api.io.sentry.ObjectReader) arg1).P();
                    o13 = o18;
                    o12 = o19;
                    block = 50; continue;
                case 70:
                    o0 = api.io.sentry.SpanId$a.$allocate();
                    ((api.io.sentry.SpanId$a) o0).$init();
                    o0 = ((api.io.sentry.ObjectReader) o1).q0(o2, o0);
                    o9 = o0;
                    o9 = bridge.Runtime.cast(o9, api.io.sentry.SpanId.class);
                    o13 = o18;
                    o12 = o19;
                    o11 = o20;
                    block = 72; continue;
                case 71:
                    o0 = api.io.sentry.SpanId$a.$allocate();
                    ((api.io.sentry.SpanId$a) o0).$init();
                    o8 = ((api.io.sentry.SpanId$a) o0).b(o1, o2);
                    block = 47; continue;
                case 72:
                    o0 = self;
                    block = 1; continue;
                case 73:
                    if (o5 == null) { block = 87; continue; }
                case 74:
                    if (o7 == null) { block = 86; continue; }
                case 75:
                    if (o8 == null) { block = 85; continue; }
                case 76:
                    if (o10 == null) { block = 84; continue; }
                case 77:
                    if (o4 != null) { block = 79; continue; }
                case 78:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    block = 80; continue;
                case 79:
                    o0 = o4;
                case 80:
                    if (o14 != null) { block = 82; continue; }
                case 81:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    block = 83; continue;
                case 82:
                    o2 = o14;
                case 83:
                    o3 = api.io.sentry.protocol.SentrySpan.$allocate();
                    o4 = o3;
                    o9 = o21;
                    o11 = o20;
                    o12 = o19;
                    o13 = o18;
                    o14 = o0;
                    o0 = o15;
                    o15 = o2;
                    ((api.io.sentry.protocol.SentrySpan) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17);
                    ((api.io.sentry.protocol.SentrySpan) o3).i(o0);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o3;
                case 84:
                    o0 = self;
                    o1 = ((api.io.sentry.protocol.SentrySpan$a) o0).c(o12, o2);
                    throw (Throwable) o1;
                case 85:
                    o0 = self;
                    o1 = ((api.io.sentry.protocol.SentrySpan$a) o0).c(o9, o2);
                    throw (Throwable) o1;
                case 86:
                    o0 = self;
                    o1 = ((api.io.sentry.protocol.SentrySpan$a) o0).c(o13, o2);
                    throw (Throwable) o1;
                case 87:
                    o0 = self;
                    o1 = ((api.io.sentry.protocol.SentrySpan$a) o0).c(o11, o2);
                    throw (Throwable) o1;
            }
        }
    }
}
