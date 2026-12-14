package lowered.io.sentry.protocol;

/** io.sentry.protocol.j$a */
public final class j$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.j$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/j; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.protocol.j.$allocate();
                    ((api.io.sentry.protocol.j) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 21; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -995427962: block = 10; continue;
                        case 954925063: block = 7; continue;
                        case 1811591356: block = 4; continue;
                    }
                case 3:
                    block = 13; continue;
                case 4:
                    o3 = "formatted";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i4 = 2;
                    block = 13; continue;
                case 7:
                    o3 = "message";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i4 = 1;
                    block = 13; continue;
                case 10:
                    o3 = "params";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i4 = 0;
                    o4 = null;
                case 13:
                    switch (i4) {
                        case 0: block = 19; continue;
                        case 1: block = 18; continue;
                        case 2: block = 17; continue;
                    }
                case 14:
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 16:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 17:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.j.a(o0, o2);
                    block = 1; continue;
                case 18:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.j.b(o0, o2);
                    block = 1; continue;
                case 19:
                    o2 = ((api.io.sentry.M0) arg1).y0();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 1; continue; }
                case 20:
                    api.io.sentry.protocol.j.c(o0, o2);
                    block = 1; continue;
                case 21:
                    ((api.io.sentry.protocol.j) o0).e(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
