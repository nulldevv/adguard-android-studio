package lowered.io.sentry;

/** SentryBaseEvent.java (io.sentry.u1$a) */
public final class SentryBaseEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/u1;Ljava/lang/String;Lio/sentry/M0;Lio/sentry/ILogger;)Z */
    public static int a(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg2).$hashCode();
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = -1;
                    switch (i0) {
                        case -1840434063: block = 41; continue;
                        case -758770169: block = 38; continue;
                        case -567312220: block = 35; continue;
                        case -85904877: block = 32; continue;
                        case -51457840: block = 29; continue;
                        case 113722: block = 26; continue;
                        case 3083686: block = 23; continue;
                        case 3552281: block = 20; continue;
                        case 3599307: block = 17; continue;
                        case 96965648: block = 14; continue;
                        case 278118624: block = 11; continue;
                        case 1090594823: block = 8; continue;
                        case 1095692943: block = 5; continue;
                        case 1874684019: block = 2; continue;
                    }
                case 1:
                    block = 44; continue;
                case 2:
                    o0 = "platform";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    block = 44; continue;
                case 4:
                    i3 = 13;
                    block = 44; continue;
                case 5:
                    o0 = "request";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 7; continue; }
                case 6:
                    block = 44; continue;
                case 7:
                    i3 = 12;
                    block = 44; continue;
                case 8:
                    o0 = "release";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 10; continue; }
                case 9:
                    block = 44; continue;
                case 10:
                    i3 = 11;
                    block = 44; continue;
                case 11:
                    o0 = "event_id";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 13; continue; }
                case 12:
                    block = 44; continue;
                case 13:
                    i3 = 10;
                    block = 44; continue;
                case 14:
                    o0 = "extra";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 16; continue; }
                case 15:
                    block = 44; continue;
                case 16:
                    i3 = 9;
                    block = 44; continue;
                case 17:
                    o0 = "user";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 19; continue; }
                case 18:
                    block = 44; continue;
                case 19:
                    i3 = 8;
                    block = 44; continue;
                case 20:
                    o0 = "tags";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 22; continue; }
                case 21:
                    block = 44; continue;
                case 22:
                    i3 = 7;
                    block = 44; continue;
                case 23:
                    o0 = "dist";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 25; continue; }
                case 24:
                    block = 44; continue;
                case 25:
                    i3 = 6;
                    block = 44; continue;
                case 26:
                    o0 = "sdk";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 28; continue; }
                case 27:
                    block = 44; continue;
                case 28:
                    i3 = 5;
                    block = 44; continue;
                case 29:
                    o0 = "breadcrumbs";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 31; continue; }
                case 30:
                    block = 44; continue;
                case 31:
                    i3 = 4;
                    block = 44; continue;
                case 32:
                    o0 = "environment";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 34; continue; }
                case 33:
                    block = 44; continue;
                case 34:
                    i3 = 3;
                    block = 44; continue;
                case 35:
                    o0 = "contexts";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 37; continue; }
                case 36:
                    block = 44; continue;
                case 37:
                    i3 = 2;
                    block = 44; continue;
                case 38:
                    o0 = "server_name";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 40; continue; }
                case 39:
                    block = 44; continue;
                case 40:
                    i3 = i2;
                    block = 44; continue;
                case 41:
                    o0 = "debug_meta";
                    iA2 = ((api.java.lang.String) arg2).$equals(o0);
                    if (iA2 != 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    i3 = i1;
                case 44:
                    switch (i3) {
                        case 0: block = 59; continue;
                        case 1: block = 58; continue;
                        case 2: block = 57; continue;
                        case 3: block = 56; continue;
                        case 4: block = 55; continue;
                        case 5: block = 54; continue;
                        case 6: block = 53; continue;
                        case 7: block = 52; continue;
                        case 8: block = 51; continue;
                        case 9: block = 50; continue;
                        case 10: block = 49; continue;
                        case 11: block = 48; continue;
                        case 12: block = 47; continue;
                        case 13: block = 46; continue;
                    }
                case 45:
                    return i1;
                case 46:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).P();
                    api.io.sentry.SentryBaseEvent.w(arg1, arg2);
                    return i2;
                case 47:
                    arg2 = api.io.sentry.protocol.Request$a.$allocate();
                    ((api.io.sentry.protocol.Request$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).p0(arg4, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.Request.class);
                    api.io.sentry.SentryBaseEvent.o(arg1, arg2);
                    return i2;
                case 48:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).P();
                    api.io.sentry.SentryBaseEvent.s(arg1, arg2);
                    return i2;
                case 49:
                    arg2 = api.io.sentry.protocol.SentryId$a.$allocate();
                    ((api.io.sentry.protocol.SentryId$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).p0(arg4, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.SentryId.class);
                    api.io.sentry.SentryBaseEvent.b(arg1, arg2);
                    return i2;
                case 50:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).w0();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    arg2 = api.io.sentry.util.CollectionUtils.d(arg2);
                    api.io.sentry.SentryBaseEvent.k(arg1, arg2);
                    return i2;
                case 51:
                    arg2 = api.io.sentry.protocol.User$a.$allocate();
                    ((api.io.sentry.protocol.User$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).p0(arg4, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.User.class);
                    api.io.sentry.SentryBaseEvent.y(arg1, arg2);
                    return i2;
                case 52:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).w0();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    arg2 = api.io.sentry.util.CollectionUtils.d(arg2);
                    api.io.sentry.SentryBaseEvent.q(arg1, arg2);
                    return i2;
                case 53:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).P();
                    api.io.sentry.SentryBaseEvent.e(arg1, arg2);
                    return i2;
                case 54:
                    arg2 = api.io.sentry.protocol.SdkVersion$a.$allocate();
                    ((api.io.sentry.protocol.SdkVersion$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).p0(arg4, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.SdkVersion.class);
                    api.io.sentry.SentryBaseEvent.m(arg1, arg2);
                    return i2;
                case 55:
                    arg2 = api.io.sentry.Breadcrumb$a.$allocate();
                    ((api.io.sentry.Breadcrumb$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).C0(arg4, arg2);
                    api.io.sentry.SentryBaseEvent.g(arg1, arg2);
                    return i2;
                case 56:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).P();
                    api.io.sentry.SentryBaseEvent.u(arg1, arg2);
                    return i2;
                case 57:
                    arg2 = api.io.sentry.protocol.Contexts$a.$allocate();
                    ((api.io.sentry.protocol.Contexts$a) arg2).$init();
                    arg2 = ((api.io.sentry.protocol.Contexts$a) arg2).b(arg3, arg4);
                    arg1 = api.io.sentry.SentryBaseEvent.c(arg1);
                    ((api.java.util.AbstractMap) arg1).putAll(arg2);
                    return i2;
                case 58:
                    arg2 = ((api.io.sentry.ObjectReader) arg3).P();
                    api.io.sentry.SentryBaseEvent.A(arg1, arg2);
                    return i2;
                case 59:
                    arg2 = api.io.sentry.protocol.DebugMeta$a.$allocate();
                    ((api.io.sentry.protocol.DebugMeta$a) arg2).$init();
                    arg2 = ((api.io.sentry.ObjectReader) arg3).p0(arg4, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.protocol.DebugMeta.class);
                    api.io.sentry.SentryBaseEvent.i(arg1, arg2);
                    return i2;
            }
        }
    }
}
