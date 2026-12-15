package lowered.io.sentry.protocol;

/** SentryTransaction.java (io.sentry.protocol.y$a) */
public final class SentryTransaction$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SentryTransaction$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/y; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o8 = api.io.sentry.protocol.SentryTransaction.$allocate();
                    l0 = 0L;
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o5).$init();
                    o7 = api.io.sentry.protocol.TransactionInfo.$allocate();
                    o0 = api.io.sentry.protocol.TransactionNameSource.CUSTOM;
                    o0 = ((api.io.sentry.protocol.TransactionNameSource) o0).apiName();
                    ((api.io.sentry.protocol.TransactionInfo) o7).$init(o0);
                    o1 = "";
                    i3 = 0;
                    o3 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = o8;
                    ((api.io.sentry.protocol.SentryTransaction) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    o0 = api.io.sentry.SentryBaseEvent$a.$allocate();
                    ((api.io.sentry.SentryBaseEvent$a) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o2 != o3) { block = 51; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1526966919: block = 25; continue;
                        case -682561045: block = 22; continue;
                        case -362243017: block = 19; continue;
                        case 3575610: block = 16; continue;
                        case 55126294: block = 13; continue;
                        case 109638249: block = 10; continue;
                        case 508716399: block = 7; continue;
                        case 2141246174: block = 4; continue;
                    }
                case 3:
                    block = 28; continue;
                case 4:
                    o3 = "transaction";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 28; continue;
                case 6:
                    i4 = 7;
                    block = 28; continue;
                case 7:
                    o3 = "transaction_info";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 28; continue;
                case 9:
                    i4 = 6;
                    block = 28; continue;
                case 10:
                    o3 = "spans";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 28; continue;
                case 12:
                    i4 = 5;
                    block = 28; continue;
                case 13:
                    o3 = "timestamp";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 28; continue;
                case 15:
                    i4 = 4;
                    block = 28; continue;
                case 16:
                    o3 = "type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 28; continue;
                case 18:
                    i4 = 3;
                    block = 28; continue;
                case 19:
                    o3 = "measurements";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    i4 = 2;
                    block = 28; continue;
                case 22:
                    o3 = "_metrics_summary";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    i4 = 1;
                    block = 28; continue;
                case 25:
                    o3 = "start_timestamp";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i4 = 0;
                    o4 = null;
                case 28:
                    switch (i4) {
                        case 0: block = 46; continue;
                        case 1: block = 45; continue;
                        case 2: block = 43; continue;
                        case 3: block = 42; continue;
                        case 4: block = 37; continue;
                        case 5: block = 35; continue;
                        case 6: block = 34; continue;
                        case 7: block = 33; continue;
                    }
                case 29:
                    i3 = ((api.io.sentry.SentryBaseEvent$a) o0).a(o8, o2, arg1, arg2);
                    if (i3 != 0) { block = 1; continue; }
                case 30:
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 32:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 33:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.SentryTransaction.g0(o8, o2);
                    block = 1; continue;
                case 34:
                    o2 = api.io.sentry.protocol.TransactionInfo$a.$allocate();
                    ((api.io.sentry.protocol.TransactionInfo$a) o2).$init();
                    o2 = ((api.io.sentry.protocol.TransactionInfo$a) o2).b(arg1, arg2);
                    api.io.sentry.protocol.SentryTransaction.m0(o8, o2);
                    block = 1; continue;
                case 35:
                    o2 = api.io.sentry.protocol.SentrySpan$a.$allocate();
                    ((api.io.sentry.protocol.SentrySpan$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 36:
                    o3 = api.io.sentry.protocol.SentryTransaction.j0(o8);
                    ((api.java.util.List) o3).addAll(o2);
                    block = 1; continue;
                case 37:
                    try {
                        o2 = ((api.io.sentry.ObjectReader) arg1).Y();
                        if (o2 == null) { block = 1; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 38:
                    try {
                        api.io.sentry.protocol.SentryTransaction.i0(o8, o2);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 39:
                    block = 1; continue;
                case 40:
                    o2 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o2 == null) { block = 1; continue; }
                case 41:
                    l2 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.b(o2));
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    api.io.sentry.protocol.SentryTransaction.i0(o8, o2);
                    block = 1; continue;
                case 42:
                    ((api.io.sentry.ObjectReader) arg1).s();
                    block = 1; continue;
                case 43:
                    o2 = api.io.sentry.protocol.MeasurementValue$a.$allocate();
                    ((api.io.sentry.protocol.MeasurementValue$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).S(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 44:
                    o3 = api.io.sentry.protocol.SentryTransaction.k0(o8);
                    ((api.java.util.Map) o3).putAll(o2);
                    block = 1; continue;
                case 45:
                    o2 = api.io.sentry.protocol.MetricSummary$a.$allocate();
                    ((api.io.sentry.protocol.MetricSummary$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).B(arg2, o2);
                    api.io.sentry.protocol.SentryTransaction.l0(o8, o2);
                    block = 1; continue;
                case 46:
                    try {
                        o2 = ((api.io.sentry.ObjectReader) arg1).Y();
                        if (o2 == null) { block = 1; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 47:
                    try {
                        api.io.sentry.protocol.SentryTransaction.h0(o8, o2);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 48:
                    block = 1; continue;
                case 49:
                    o2 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o2 == null) { block = 1; continue; }
                case 50:
                    l2 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.b(o2));
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    api.io.sentry.protocol.SentryTransaction.h0(o8, o2);
                    block = 1; continue;
                case 51:
                    ((api.io.sentry.protocol.SentryTransaction) o8).t0(o1);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o8;
            }
        }
    }
}
