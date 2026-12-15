package lowered.io.sentry;

/** SentryEvent.java (io.sentry.a2$a) */
public final class SentryEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.SentryEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/a2; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.SentryEvent.$allocate();
                    ((api.io.sentry.SentryEvent) o0).$init();
                    o1 = api.io.sentry.SentryBaseEvent$a.$allocate();
                    ((api.io.sentry.SentryBaseEvent$a) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o3 != o4) { block = 47; continue; }
                case 2:
                    o3 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    i4 = ((api.java.lang.String) o3).$hashCode();
                    i5 = -1;
                    switch (i4) {
                        case -1375934236: block = 28; continue;
                        case -1337936983: block = 25; continue;
                        case -1097337456: block = 22; continue;
                        case 55126294: block = 19; continue;
                        case 102865796: block = 16; continue;
                        case 954925063: block = 13; continue;
                        case 1227433863: block = 10; continue;
                        case 1481625679: block = 7; continue;
                        case 2141246174: block = 4; continue;
                    }
                case 3:
                    block = 31; continue;
                case 4:
                    o4 = "transaction";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    block = 31; continue;
                case 6:
                    i5 = 8;
                    block = 31; continue;
                case 7:
                    o4 = "exception";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    block = 31; continue;
                case 9:
                    i5 = 7;
                    block = 31; continue;
                case 10:
                    o4 = "modules";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    block = 31; continue;
                case 12:
                    i5 = 6;
                    block = 31; continue;
                case 13:
                    o4 = "message";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 15; continue; }
                case 14:
                    block = 31; continue;
                case 15:
                    i5 = 5;
                    block = 31; continue;
                case 16:
                    o4 = "level";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    block = 31; continue;
                case 18:
                    i5 = 4;
                    block = 31; continue;
                case 19:
                    o4 = "timestamp";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    block = 31; continue;
                case 21:
                    i5 = 3;
                    block = 31; continue;
                case 22:
                    o4 = "logger";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    i5 = 2;
                    block = 31; continue;
                case 25:
                    o4 = "threads";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 27; continue; }
                case 26:
                    block = 31; continue;
                case 27:
                    i5 = 1;
                    block = 31; continue;
                case 28:
                    o4 = "fingerprint";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i5 = 0;
                    o5 = null;
                case 31:
                    switch (i5) {
                        case 0: block = 45; continue;
                        case 1: block = 44; continue;
                        case 2: block = 43; continue;
                        case 3: block = 41; continue;
                        case 4: block = 40; continue;
                        case 5: block = 39; continue;
                        case 6: block = 38; continue;
                        case 7: block = 37; continue;
                        case 8: block = 36; continue;
                    }
                case 32:
                    i4 = ((api.io.sentry.SentryBaseEvent$a) o1).a(o0, o3, arg1, arg2);
                    if (i4 != 0) { block = 1; continue; }
                case 33:
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
                case 35:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 36:
                    o3 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.SentryEvent.m0(o0, o3);
                    block = 1; continue;
                case 37:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    ((api.io.sentry.ObjectReader) arg1).a0();
                    o3 = api.io.sentry.SentryValues.$allocate();
                    o4 = api.io.sentry.protocol.SentryException$a.$allocate();
                    ((api.io.sentry.protocol.SentryException$a) o4).$init();
                    o4 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o4);
                    ((api.io.sentry.SentryValues) o3).$init(o4);
                    api.io.sentry.SentryEvent.k0(o0, o3);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    block = 1; continue;
                case 38:
                    o3 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    o3 = api.io.sentry.util.CollectionUtils.d(o3);
                    api.io.sentry.SentryEvent.o0(o0, o3);
                    block = 1; continue;
                case 39:
                    o3 = api.io.sentry.protocol.Message$a.$allocate();
                    ((api.io.sentry.protocol.Message$a) o3).$init();
                    o3 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o3);
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.protocol.Message.class);
                    api.io.sentry.SentryEvent.h0(o0, o3);
                    block = 1; continue;
                case 40:
                    o3 = api.io.sentry.SentryLevel$a.$allocate();
                    ((api.io.sentry.SentryLevel$a) o3).$init();
                    o3 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o3);
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.SentryLevel.class);
                    api.io.sentry.SentryEvent.l0(o0, o3);
                    block = 1; continue;
                case 41:
                    o3 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o3 == null) { block = 1; continue; }
                case 42:
                    api.io.sentry.SentryEvent.g0(o0, o3);
                    block = 1; continue;
                case 43:
                    o3 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.SentryEvent.i0(o0, o3);
                    block = 1; continue;
                case 44:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    ((api.io.sentry.ObjectReader) arg1).a0();
                    o3 = api.io.sentry.SentryValues.$allocate();
                    o4 = api.io.sentry.protocol.SentryThread$a.$allocate();
                    ((api.io.sentry.protocol.SentryThread$a) o4).$init();
                    o4 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o4);
                    ((api.io.sentry.SentryValues) o3).$init(o4);
                    api.io.sentry.SentryEvent.j0(o0, o3);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    block = 1; continue;
                case 45:
                    o3 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 1; continue; }
                case 46:
                    api.io.sentry.SentryEvent.n0(o0, o3);
                    block = 1; continue;
                case 47:
                    ((api.io.sentry.SentryEvent) o0).H0(o2);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }
}
