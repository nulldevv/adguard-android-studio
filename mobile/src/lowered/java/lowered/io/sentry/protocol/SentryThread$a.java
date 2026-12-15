package lowered.io.sentry.protocol;

/** SentryThread.java (io.sentry.protocol.x$a) */
public final class SentryThread$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SentryThread$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/x; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.SentryThread.$allocate();
                    ((api.io.sentry.protocol.SentryThread) o0).$init();
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o2 != o3) { block = 49; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1339353468: block = 31; continue;
                        case -1165461084: block = 28; continue;
                        case -502917346: block = 25; continue;
                        case 3355: block = 22; continue;
                        case 3343801: block = 19; continue;
                        case 3373707: block = 16; continue;
                        case 109757585: block = 13; continue;
                        case 1025385094: block = 10; continue;
                        case 1126940025: block = 7; continue;
                        case 2055832509: block = 4; continue;
                    }
                case 3:
                    block = 34; continue;
                case 4:
                    o3 = "stacktrace";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 34; continue;
                case 6:
                    i4 = 9;
                    block = 34; continue;
                case 7:
                    o3 = "current";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 34; continue;
                case 9:
                    i4 = 8;
                    block = 34; continue;
                case 10:
                    o3 = "crashed";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 34; continue;
                case 12:
                    i4 = 7;
                    block = 34; continue;
                case 13:
                    o3 = "state";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 34; continue;
                case 15:
                    i4 = 6;
                    block = 34; continue;
                case 16:
                    o3 = "name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 34; continue;
                case 18:
                    i4 = 5;
                    block = 34; continue;
                case 19:
                    o3 = "main";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 34; continue;
                case 21:
                    i4 = 4;
                    block = 34; continue;
                case 22:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 34; continue;
                case 24:
                    i4 = 3;
                    block = 34; continue;
                case 25:
                    o3 = "held_locks";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 34; continue;
                case 27:
                    i4 = 2;
                    block = 34; continue;
                case 28:
                    o3 = "priority";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 34; continue;
                case 30:
                    i4 = 1;
                    block = 34; continue;
                case 31:
                    o3 = "daemon";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i4 = 0;
                    o4 = null;
                case 34:
                    switch (i4) {
                        case 0: block = 48; continue;
                        case 1: block = 47; continue;
                        case 2: block = 45; continue;
                        case 3: block = 44; continue;
                        case 4: block = 43; continue;
                        case 5: block = 42; continue;
                        case 6: block = 41; continue;
                        case 7: block = 40; continue;
                        case 8: block = 39; continue;
                        case 9: block = 38; continue;
                    }
                case 35:
                    if (o1 != null) { block = 37; continue; }
                case 36:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 37:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 38:
                    o2 = api.io.sentry.protocol.SentryStackTrace$a.$allocate();
                    ((api.io.sentry.protocol.SentryStackTrace$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.SentryStackTrace.class);
                    api.io.sentry.protocol.SentryThread.i(o0, o2);
                    block = 1; continue;
                case 39:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.SentryThread.f(o0, o2);
                    block = 1; continue;
                case 40:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.SentryThread.e(o0, o2);
                    block = 1; continue;
                case 41:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.SentryThread.d(o0, o2);
                    block = 1; continue;
                case 42:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.SentryThread.c(o0, o2);
                    block = 1; continue;
                case 43:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.SentryThread.h(o0, o2);
                    block = 1; continue;
                case 44:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.SentryThread.a(o0, o2);
                    block = 1; continue;
                case 45:
                    o2 = api.io.sentry.SentryLockReason$a.$allocate();
                    ((api.io.sentry.SentryLockReason$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).S(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 46:
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init(o2);
                    api.io.sentry.protocol.SentryThread.j(o0, o3);
                    block = 1; continue;
                case 47:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    api.io.sentry.protocol.SentryThread.b(o0, o2);
                    block = 1; continue;
                case 48:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.SentryThread.g(o0, o2);
                    block = 1; continue;
                case 49:
                    ((api.io.sentry.protocol.SentryThread) o0).A(o1);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }
}
