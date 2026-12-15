package lowered.io.sentry;

/** TraceContext.java (io.sentry.V2$b) */
public final class TraceContext$b {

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
        arg1 = ((api.io.sentry.TraceContext$b) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/V2; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i3 = 0, i10 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i3 = 0;
                    o3 = null;
                    o4 = o3;
                    o5 = o4;
                    o6 = o5;
                    o7 = o6;
                    o8 = o7;
                    o9 = o8;
                    o11 = o9;
                    o12 = o11;
                    o13 = o12;
                    o14 = o13;
                    o15 = o14;
                case 1:
                    o10 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o16 = o14;
                    o14 = "public_key";
                    o17 = o13;
                    o13 = "trace_id";
                    if (o10 != o0) { block = 55; continue; }
                case 2:
                    o0 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o0).$hashCode();
                    i10 = ((api.java.lang.String) o0).$hashCode();
                    i18 = -1;
                    switch (i10) {
                        case -795593025: block = 34; continue;
                        case -454767501: block = 31; continue;
                        case -147132913: block = 28; continue;
                        case -85904877: block = 25; continue;
                        case 3599307: block = 22; continue;
                        case 153193045: block = 19; continue;
                        case 1090594823: block = 16; continue;
                        case 1270300245: block = 13; continue;
                        case 1864843258: block = 10; continue;
                        case 1904812937: block = 7; continue;
                        case 2141246174: block = 4; continue;
                    }
                case 3:
                    block = 37; continue;
                case 4:
                    o10 = "transaction";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 6; continue; }
                case 5:
                    block = 37; continue;
                case 6:
                    i18 = 10;
                    block = 37; continue;
                case 7:
                    i10 = ((api.java.lang.String) o0).$equals(o14);
                    if (i10 != 0) { block = 9; continue; }
                case 8:
                    block = 37; continue;
                case 9:
                    i18 = 9;
                    block = 37; continue;
                case 10:
                    o10 = "sampled";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 12; continue; }
                case 11:
                    block = 37; continue;
                case 12:
                    i18 = 8;
                    block = 37; continue;
                case 13:
                    i10 = ((api.java.lang.String) o0).$equals(o13);
                    if (i10 != 0) { block = 15; continue; }
                case 14:
                    block = 37; continue;
                case 15:
                    i18 = 7;
                    block = 37; continue;
                case 16:
                    o10 = "release";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 18; continue; }
                case 17:
                    block = 37; continue;
                case 18:
                    i18 = 6;
                    block = 37; continue;
                case 19:
                    o10 = "sample_rate";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 21; continue; }
                case 20:
                    block = 37; continue;
                case 21:
                    i18 = 5;
                    block = 37; continue;
                case 22:
                    o10 = "user";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 24; continue; }
                case 23:
                    block = 37; continue;
                case 24:
                    i18 = 4;
                    block = 37; continue;
                case 25:
                    o10 = "environment";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 27; continue; }
                case 26:
                    block = 37; continue;
                case 27:
                    i18 = 3;
                    block = 37; continue;
                case 28:
                    o10 = "user_id";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 30; continue; }
                case 29:
                    block = 37; continue;
                case 30:
                    i18 = 2;
                    block = 37; continue;
                case 31:
                    o10 = "replay_id";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 33; continue; }
                case 32:
                    block = 37; continue;
                case 33:
                    i18 = 1;
                    block = 37; continue;
                case 34:
                    o10 = "user_segment";
                    i10 = ((api.java.lang.String) o0).$equals(o10);
                    if (i10 != 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    i18 = 0;
                    o18 = null;
                case 37:
                    switch (i18) {
                        case 0: block = 53; continue;
                        case 1: block = 52; continue;
                        case 2: block = 51; continue;
                        case 3: block = 50; continue;
                        case 4: block = 49; continue;
                        case 5: block = 48; continue;
                        case 6: block = 47; continue;
                        case 7: block = 46; continue;
                        case 8: block = 45; continue;
                        case 9: block = 44; continue;
                        case 10: block = 43; continue;
                    }
                case 38:
                    if (o15 != null) { block = 40; continue; }
                case 39:
                    o15 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o15).$init();
                case 40:
                    ((api.io.sentry.ObjectReader) o1).T(o2, o15, o0);
                case 41:
                    o14 = o16;
                case 42:
                    o13 = o17;
                    block = 54; continue;
                case 43:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o11 = o0;
                    block = 41; continue;
                case 44:
                    o0 = ((api.io.sentry.ObjectReader) arg1).s();
                    o7 = o0;
                    block = 41; continue;
                case 45:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o13 = o0;
                    o14 = o16;
                    block = 54; continue;
                case 46:
                    o0 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o0).$init();
                    o0 = ((api.io.sentry.protocol.SentryId$a) o0).b(o1, o2);
                    o5 = o0;
                    block = 41; continue;
                case 47:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o8 = o0;
                    block = 41; continue;
                case 48:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o12 = o0;
                    block = 41; continue;
                case 49:
                    o0 = api.io.sentry.TraceContext$c$a.$allocate();
                    ((api.io.sentry.TraceContext$c$a) o0).$init();
                    o0 = ((api.io.sentry.ObjectReader) o1).q0(o2, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.TraceContext$c.class);
                    o3 = o0;
                    block = 41; continue;
                case 50:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o9 = o0;
                    block = 41; continue;
                case 51:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o4 = o0;
                    block = 41; continue;
                case 52:
                    o0 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o0).$init();
                    o0 = ((api.io.sentry.protocol.SentryId$a) o0).b(o1, o2);
                    o14 = o0;
                    block = 42; continue;
                case 53:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o6 = o0;
                    block = 41; continue;
                case 54:
                    o0 = self;
                    block = 1; continue;
                case 55:
                    if (o5 == null) { block = 65; continue; }
                case 56:
                    if (o7 == null) { block = 64; continue; }
                case 57:
                    if (o3 == null) { block = 62; continue; }
                case 58:
                    if (o4 != null) { block = 60; continue; }
                case 59:
                    o4 = ((api.io.sentry.TraceContext$c) o3).a();
                case 60:
                    if (o6 != null) { block = 62; continue; }
                case 61:
                    o0 = ((api.io.sentry.TraceContext$c) o3).b();
                    o10 = o0;
                    o0 = o4;
                    block = 63; continue;
                case 62:
                    o0 = o4;
                    o10 = o6;
                case 63:
                    o2 = api.io.sentry.TraceContext.$allocate();
                    o4 = o2;
                    o6 = o7;
                    o7 = o8;
                    o8 = o9;
                    o9 = o0;
                    o13 = o17;
                    o14 = o16;
                    ((api.io.sentry.TraceContext) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14);
                    ((api.io.sentry.TraceContext) o2).b(o15);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o2;
                case 64:
                    o0 = self;
                    o1 = ((api.io.sentry.TraceContext$b) o0).c(o14, o2);
                    throw (Throwable) o1;
                case 65:
                    o0 = self;
                    o1 = ((api.io.sentry.TraceContext$b) o0).c(o13, o2);
                    throw (Throwable) o1;
            }
        }
    }
}
