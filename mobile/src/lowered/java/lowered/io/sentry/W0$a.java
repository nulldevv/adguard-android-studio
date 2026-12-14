package lowered.io.sentry;

/** io.sentry.W0$a */
public final class W0$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.W0$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/W0; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.W0.$allocate();
                    ((api.io.sentry.W0) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 43; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -112372011: block = 22; continue;
                        case -84607876: block = 19; continue;
                        case 3355: block = 16; continue;
                        case 3373707: block = 13; continue;
                        case 1270300245: block = 10; continue;
                        case 1566648660: block = 7; continue;
                        case 1902256621: block = 4; continue;
                    }
                case 3:
                    block = 25; continue;
                case 4:
                    o3 = "relative_cpu_start_ms";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 25; continue;
                case 6:
                    i4 = 6;
                    block = 25; continue;
                case 7:
                    o3 = "relative_cpu_end_ms";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 25; continue;
                case 9:
                    i4 = 5;
                    block = 25; continue;
                case 10:
                    o3 = "trace_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 25; continue;
                case 12:
                    i4 = 4;
                    block = 25; continue;
                case 13:
                    o3 = "name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 25; continue;
                case 15:
                    i4 = 3;
                    block = 25; continue;
                case 16:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 25; continue;
                case 18:
                    i4 = 2;
                    block = 25; continue;
                case 19:
                    o3 = "relative_end_ns";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 25; continue;
                case 21:
                    i4 = 1;
                    block = 25; continue;
                case 22:
                    o3 = "relative_start_ns";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i4 = 0;
                    o4 = null;
                case 25:
                    switch (i4) {
                        case 0: block = 41; continue;
                        case 1: block = 39; continue;
                        case 2: block = 37; continue;
                        case 3: block = 35; continue;
                        case 4: block = 33; continue;
                        case 5: block = 31; continue;
                        case 6: block = 29; continue;
                    }
                case 26:
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 28:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 29:
                    o2 = ((api.io.sentry.M0) arg1).F();
                    if (o2 == null) { block = 1; continue; }
                case 30:
                    api.io.sentry.W0.f(o0, o2);
                    block = 1; continue;
                case 31:
                    o2 = ((api.io.sentry.M0) arg1).F();
                    if (o2 == null) { block = 1; continue; }
                case 32:
                    api.io.sentry.W0.g(o0, o2);
                    block = 1; continue;
                case 33:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 34:
                    api.io.sentry.W0.b(o0, o2);
                    block = 1; continue;
                case 35:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 36:
                    api.io.sentry.W0.c(o0, o2);
                    block = 1; continue;
                case 37:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 38:
                    api.io.sentry.W0.a(o0, o2);
                    block = 1; continue;
                case 39:
                    o2 = ((api.io.sentry.M0) arg1).F();
                    if (o2 == null) { block = 1; continue; }
                case 40:
                    api.io.sentry.W0.e(o0, o2);
                    block = 1; continue;
                case 41:
                    o2 = ((api.io.sentry.M0) arg1).F();
                    if (o2 == null) { block = 1; continue; }
                case 42:
                    api.io.sentry.W0.d(o0, o2);
                    block = 1; continue;
                case 43:
                    ((api.io.sentry.W0) o0).l(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
