package lowered.io.sentry.protocol;

/** io.sentry.protocol.q$a */
public final class q$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.q$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/q; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.q.$allocate();
                    ((api.io.sentry.protocol.q) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 32; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1562235024: block = 19; continue;
                        case -1068784020: block = 16; continue;
                        case 3575610: block = 13; continue;
                        case 111972721: block = 10; continue;
                        case 1225089881: block = 7; continue;
                        case 2055832509: block = 4; continue;
                    }
                case 3:
                    block = 22; continue;
                case 4:
                    o3 = "stacktrace";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 22; continue;
                case 6:
                    i4 = 5;
                    block = 22; continue;
                case 7:
                    o3 = "mechanism";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 22; continue;
                case 9:
                    i4 = 4;
                    block = 22; continue;
                case 10:
                    o3 = "value";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    i4 = 3;
                    block = 22; continue;
                case 13:
                    o3 = "type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    i4 = 2;
                    block = 22; continue;
                case 16:
                    o3 = "module";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 22; continue;
                case 18:
                    i4 = 1;
                    block = 22; continue;
                case 19:
                    o3 = "thread_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i4 = 0;
                    o4 = null;
                case 22:
                    switch (i4) {
                        case 0: block = 31; continue;
                        case 1: block = 30; continue;
                        case 2: block = 29; continue;
                        case 3: block = 28; continue;
                        case 4: block = 27; continue;
                        case 5: block = 26; continue;
                    }
                case 23:
                    if (o1 != null) { block = 25; continue; }
                case 24:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 25:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 26:
                    o2 = api.io.sentry.protocol.w$a.$allocate();
                    ((api.io.sentry.protocol.w$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.w.class);
                    api.io.sentry.protocol.q.e(o0, o2);
                    block = 1; continue;
                case 27:
                    o2 = api.io.sentry.protocol.i$a.$allocate();
                    ((api.io.sentry.protocol.i$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.i.class);
                    api.io.sentry.protocol.q.f(o0, o2);
                    block = 1; continue;
                case 28:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.q.b(o0, o2);
                    block = 1; continue;
                case 29:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.q.a(o0, o2);
                    block = 1; continue;
                case 30:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.q.c(o0, o2);
                    block = 1; continue;
                case 31:
                    o2 = ((api.io.sentry.M0) arg1).F();
                    api.io.sentry.protocol.q.d(o0, o2);
                    block = 1; continue;
                case 32:
                    ((api.io.sentry.M0) arg1).k();
                    ((api.io.sentry.protocol.q) o0).q(o1);
                    return o0;
            }
        }
    }
}
