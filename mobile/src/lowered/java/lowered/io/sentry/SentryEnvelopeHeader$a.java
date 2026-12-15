package lowered.io.sentry;

/** SentryEnvelopeHeader.java (io.sentry.C1$a) */
public final class SentryEnvelopeHeader$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeHeader$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/C1; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                    o4 = o3;
                case 1:
                    o5 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o6 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o5 != o6) { block = 24; continue; }
                case 2:
                    o5 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o5).$hashCode();
                    i6 = ((api.java.lang.String) o5).$hashCode();
                    i7 = -1;
                    switch (i6) {
                        case 113722: block = 13; continue;
                        case 110620997: block = 10; continue;
                        case 278118624: block = 7; continue;
                        case 1980389946: block = 4; continue;
                    }
                case 3:
                    block = 16; continue;
                case 4:
                    o6 = "sent_at";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    i7 = 3;
                    block = 16; continue;
                case 7:
                    o6 = "event_id";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i7 = 2;
                    block = 16; continue;
                case 10:
                    o6 = "trace";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i7 = 1;
                    block = 16; continue;
                case 13:
                    o6 = "sdk";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i7 = 0;
                    o7 = null;
                case 16:
                    switch (i7) {
                        case 0: block = 23; continue;
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                    }
                case 17:
                    if (o4 != null) { block = 19; continue; }
                case 18:
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                case 19:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o4, o5);
                    block = 1; continue;
                case 20:
                    o3 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 1; continue;
                case 21:
                    o0 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) o0).$init();
                    o0 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryId.class);
                    block = 1; continue;
                case 22:
                    o2 = api.io.sentry.TraceContext$b.$allocate();
                    ((api.io.sentry.TraceContext$b) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.TraceContext.class);
                    block = 1; continue;
                case 23:
                    o1 = api.io.sentry.protocol.SdkVersion$a.$allocate();
                    ((api.io.sentry.protocol.SdkVersion$a) o1).$init();
                    o1 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.SdkVersion.class);
                    block = 1; continue;
                case 24:
                    arg2 = api.io.sentry.SentryEnvelopeHeader.$allocate();
                    ((api.io.sentry.SentryEnvelopeHeader) arg2).$init(o0, o1, o2);
                    ((api.io.sentry.SentryEnvelopeHeader) arg2).d(o3);
                    ((api.io.sentry.SentryEnvelopeHeader) arg2).e(o4);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return arg2;
            }
        }
    }
}
