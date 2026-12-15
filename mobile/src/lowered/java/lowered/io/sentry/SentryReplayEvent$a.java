package lowered.io.sentry;

/** SentryReplayEvent.java (io.sentry.r2$a) */
public final class SentryReplayEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.SentryReplayEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/r2; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i4 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = api.io.sentry.SentryBaseEvent$a.$allocate();
                    ((api.io.sentry.SentryBaseEvent$a) o2).$init();
                    o3 = api.io.sentry.SentryReplayEvent.$allocate();
                    ((api.io.sentry.SentryReplayEvent) o3).$init();
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i4 = 0;
                    o4 = null;
                    o5 = o4;
                    o6 = o5;
                    o7 = o6;
                    o8 = o7;
                    o9 = o8;
                    o10 = o9;
                    o11 = o10;
                    o12 = o11;
                    o13 = o12;
                case 1:
                    o14 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o15 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o14 != o15) { block = 45; continue; }
                case 2:
                    o14 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o14).$hashCode();
                    i15 = ((api.java.lang.String) o14).$hashCode();
                    i16 = -1;
                    switch (i15) {
                        case -454767501: block = 28; continue;
                        case -264026847: block = 25; continue;
                        case 3575610: block = 22; continue;
                        case 3598564: block = 19; continue;
                        case 55126294: block = 16; continue;
                        case 329864193: block = 13; continue;
                        case 724602046: block = 10; continue;
                        case 1055447186: block = 7; continue;
                        case 1077649831: block = 4; continue;
                    }
                case 3:
                    block = 31; continue;
                case 4:
                    o15 = "segment_id";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 6; continue; }
                case 5:
                    block = 31; continue;
                case 6:
                    i16 = 8;
                    block = 31; continue;
                case 7:
                    o15 = "replay_type";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 9; continue; }
                case 8:
                    block = 31; continue;
                case 9:
                    i16 = 7;
                    block = 31; continue;
                case 10:
                    o15 = "trace_ids";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 12; continue; }
                case 11:
                    block = 31; continue;
                case 12:
                    i16 = 6;
                    block = 31; continue;
                case 13:
                    o15 = "error_ids";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 15; continue; }
                case 14:
                    block = 31; continue;
                case 15:
                    i16 = 5;
                    block = 31; continue;
                case 16:
                    o15 = "timestamp";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 18; continue; }
                case 17:
                    block = 31; continue;
                case 18:
                    i16 = 4;
                    block = 31; continue;
                case 19:
                    o15 = "urls";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 21; continue; }
                case 20:
                    block = 31; continue;
                case 21:
                    i16 = 3;
                    block = 31; continue;
                case 22:
                    o15 = "type";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    i16 = 2;
                    block = 31; continue;
                case 25:
                    o15 = "replay_start_timestamp";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 27; continue; }
                case 26:
                    block = 31; continue;
                case 27:
                    i16 = 1;
                    block = 31; continue;
                case 28:
                    o15 = "replay_id";
                    i15 = ((api.java.lang.String) o14).$equals(o15);
                    if (i15 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i16 = 0;
                    o16 = null;
                case 31:
                    switch (i16) {
                        case 0: block = 44; continue;
                        case 1: block = 43; continue;
                        case 2: block = 42; continue;
                        case 3: block = 41; continue;
                        case 4: block = 40; continue;
                        case 5: block = 39; continue;
                        case 6: block = 38; continue;
                        case 7: block = 37; continue;
                        case 8: block = 36; continue;
                    }
                case 32:
                    i15 = ((api.io.sentry.SentryBaseEvent$a) o2).a(o3, o14, o0, o1);
                    if (i15 != 0) { block = 1; continue; }
                case 33:
                    if (o8 != null) { block = 35; continue; }
                case 34:
                    o8 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o8).$init();
                case 35:
                    ((api.io.sentry.ObjectReader) o0).T(o1, o8, o14);
                    block = 1; continue;
                case 36:
                    o6 = ((api.io.sentry.ObjectReader) arg1).z();
                    block = 1; continue;
                case 37:
                    o5 = api.io.sentry.SentryReplayEvent$b$a.$allocate();
                    ((api.io.sentry.SentryReplayEvent$b$a) o5).$init();
                    o5 = ((api.io.sentry.ObjectReader) o0).q0(o1, o5);
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.SentryReplayEvent$b.class);
                    block = 1; continue;
                case 38:
                    o13 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o13 = bridge.Runtime.cast(o13, api.java.util.List.class);
                    block = 1; continue;
                case 39:
                    o12 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o12 = bridge.Runtime.cast(o12, api.java.util.List.class);
                    block = 1; continue;
                case 40:
                    o7 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 1; continue;
                case 41:
                    o11 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    block = 1; continue;
                case 42:
                    o4 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 43:
                    o10 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 1; continue;
                case 44:
                    o9 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o9).$init();
                    o9 = ((api.io.sentry.ObjectReader) o0).q0(o1, o9);
                    o9 = bridge.Runtime.cast(o9, api.io.sentry.protocol.SentryId.class);
                    block = 1; continue;
                case 45:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    if (o4 == null) { block = 47; continue; }
                case 46:
                    ((api.io.sentry.SentryReplayEvent) o3).p0(o4);
                case 47:
                    if (o5 == null) { block = 49; continue; }
                case 48:
                    ((api.io.sentry.SentryReplayEvent) o3).l0(o5);
                case 49:
                    if (o6 == null) { block = 51; continue; }
                case 50:
                    i0 = ((api.java.lang.Integer) o6).intValue();
                    ((api.io.sentry.SentryReplayEvent) o3).m0(i0);
                case 51:
                    if (o7 == null) { block = 53; continue; }
                case 52:
                    ((api.io.sentry.SentryReplayEvent) o3).n0(o7);
                case 53:
                    ((api.io.sentry.SentryReplayEvent) o3).j0(o9);
                    ((api.io.sentry.SentryReplayEvent) o3).k0(o10);
                    ((api.io.sentry.SentryReplayEvent) o3).r0(o11);
                    ((api.io.sentry.SentryReplayEvent) o3).i0(o12);
                    ((api.io.sentry.SentryReplayEvent) o3).o0(o13);
                    ((api.io.sentry.SentryReplayEvent) o3).q0(o8);
                    return o3;
            }
        }
    }
}
