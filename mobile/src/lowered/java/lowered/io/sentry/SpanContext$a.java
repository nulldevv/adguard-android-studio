package lowered.io.sentry;

/** SpanContext.java (io.sentry.L2$a) */
public final class SpanContext$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.SpanContext$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/L2; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o2 = o0;
                    o3 = o2;
                    o5 = o3;
                    o7 = o5;
                    o8 = o7;
                    o9 = o8;
                    o10 = o9;
                    o11 = o10;
                case 1:
                    o1 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 != o4) { block = 40; continue; }
                case 2:
                    o1 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i4 = ((api.java.lang.String) o1).$hashCode();
                    i6 = -1;
                    switch (i4) {
                        case -2011840976: block = 25; continue;
                        case -1757797477: block = 22; continue;
                        case -1724546052: block = 19; continue;
                        case -1008619738: block = 16; continue;
                        case -892481550: block = 13; continue;
                        case 3553: block = 10; continue;
                        case 3552281: block = 7; continue;
                        case 1270300245: block = 4; continue;
                    }
                case 3:
                    block = 28; continue;
                case 4:
                    o4 = "trace_id";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    block = 28; continue;
                case 6:
                    i6 = 7;
                    block = 28; continue;
                case 7:
                    o4 = "tags";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    block = 28; continue;
                case 9:
                    i6 = 6;
                    block = 28; continue;
                case 10:
                    o4 = "op";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    block = 28; continue;
                case 12:
                    i6 = 5;
                    block = 28; continue;
                case 13:
                    o4 = "status";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 15; continue; }
                case 14:
                    block = 28; continue;
                case 15:
                    i6 = 4;
                    block = 28; continue;
                case 16:
                    o4 = "origin";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    block = 28; continue;
                case 18:
                    i6 = 3;
                    block = 28; continue;
                case 19:
                    o4 = "description";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    i6 = 2;
                    block = 28; continue;
                case 22:
                    o4 = "parent_span_id";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    i6 = 1;
                    block = 28; continue;
                case 25:
                    o4 = "span_id";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i6 = 0;
                    o6 = null;
                case 28:
                    switch (i6) {
                        case 0: block = 39; continue;
                        case 1: block = 38; continue;
                        case 2: block = 37; continue;
                        case 3: block = 36; continue;
                        case 4: block = 35; continue;
                        case 5: block = 34; continue;
                        case 6: block = 33; continue;
                        case 7: block = 32; continue;
                    }
                case 29:
                    if (o7 != null) { block = 31; continue; }
                case 30:
                    o7 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o7).$init();
                case 31:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o7, o1);
                    block = 1; continue;
                case 32:
                    o1 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.SentryId$a) o1).b(arg1, arg2);
                    o2 = o1;
                    block = 1; continue;
                case 33:
                    o1 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o1 = api.io.sentry.util.CollectionUtils.d(o1);
                    o11 = o1;
                    block = 1; continue;
                case 34:
                    o0 = ((api.io.sentry.ObjectReader) arg1).s();
                    block = 1; continue;
                case 35:
                    o1 = api.io.sentry.SpanStatus$a.$allocate();
                    ((api.io.sentry.SpanStatus$a) o1).$init();
                    o1 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.SpanStatus.class);
                    o9 = o1;
                    block = 1; continue;
                case 36:
                    o1 = ((api.io.sentry.ObjectReader) arg1).s();
                    o10 = o1;
                    block = 1; continue;
                case 37:
                    o1 = ((api.io.sentry.ObjectReader) arg1).s();
                    o8 = o1;
                    block = 1; continue;
                case 38:
                    o1 = api.io.sentry.SpanId$a.$allocate();
                    ((api.io.sentry.SpanId$a) o1).$init();
                    o1 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.SpanId.class);
                    o5 = o1;
                    block = 1; continue;
                case 39:
                    o1 = api.io.sentry.SpanId$a.$allocate();
                    ((api.io.sentry.SpanId$a) o1).$init();
                    o1 = ((api.io.sentry.SpanId$a) o1).b(arg1, arg2);
                    o3 = o1;
                    block = 1; continue;
                case 40:
                    if (o2 == null) { block = 49; continue; }
                case 41:
                    if (o3 == null) { block = 48; continue; }
                case 42:
                    if (o0 != null) { block = 44; continue; }
                case 43:
                    arg2 = "";
                    o4 = arg2;
                    block = 45; continue;
                case 44:
                    o4 = o0;
                case 45:
                    arg2 = api.io.sentry.SpanContext.$allocate();
                    i6 = 0;
                    o6 = null;
                    o1 = arg2;
                    ((api.io.sentry.SpanContext) o1).$init(o2, o3, o4, o5, o6);
                    ((api.io.sentry.SpanContext) arg2).l(o8);
                    ((api.io.sentry.SpanContext) arg2).o(o9);
                    ((api.io.sentry.SpanContext) arg2).m(o10);
                    if (o11 == null) { block = 47; continue; }
                case 46:
                    ((api.io.sentry.SpanContext) arg2).o = o11;
                case 47:
                    ((api.io.sentry.SpanContext) arg2).p(o7);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return arg2;
                case 48:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"span_id\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
                case 49:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"trace_id\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }
}
