package lowered.io.sentry.protocol;

/** io.sentry.protocol.g$a */
public final class g$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.g$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/g; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.protocol.g.$allocate();
                    ((api.io.sentry.protocol.g) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 44; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1421884745: block = 28; continue;
                        case -1085970574: block = 25; continue;
                        case -1009234244: block = 22; continue;
                        case 3355: block = 19; continue;
                        case 3373707: block = 16; continue;
                        case 59480866: block = 13; continue;
                        case 351608024: block = 10; continue;
                        case 967446079: block = 7; continue;
                        case 1418777727: block = 4; continue;
                    }
                case 3:
                    block = 31; continue;
                case 4:
                    o3 = "memory_size";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 31; continue;
                case 6:
                    i4 = 8;
                    block = 31; continue;
                case 7:
                    o3 = "api_type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 31; continue;
                case 9:
                    i4 = 7;
                    block = 31; continue;
                case 10:
                    o3 = "version";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 31; continue;
                case 12:
                    i4 = 6;
                    block = 31; continue;
                case 13:
                    o3 = "vendor_name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 31; continue;
                case 15:
                    i4 = 5;
                    block = 31; continue;
                case 16:
                    o3 = "name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 31; continue;
                case 18:
                    i4 = 4;
                    block = 31; continue;
                case 19:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 31; continue;
                case 21:
                    i4 = 3;
                    block = 31; continue;
                case 22:
                    o3 = "multi_threaded_rendering";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    i4 = 2;
                    block = 31; continue;
                case 25:
                    o3 = "vendor_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 31; continue;
                case 27:
                    i4 = 1;
                    block = 31; continue;
                case 28:
                    o3 = "npot_support";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i4 = 0;
                    o4 = null;
                case 31:
                    switch (i4) {
                        case 0: block = 43; continue;
                        case 1: block = 42; continue;
                        case 2: block = 41; continue;
                        case 3: block = 40; continue;
                        case 4: block = 39; continue;
                        case 5: block = 38; continue;
                        case 6: block = 37; continue;
                        case 7: block = 36; continue;
                        case 8: block = 35; continue;
                    }
                case 32:
                    if (o1 != null) { block = 34; continue; }
                case 33:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 34:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 35:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.g.e(o0, o2);
                    block = 1; continue;
                case 36:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.f(o0, o2);
                    block = 1; continue;
                case 37:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.h(o0, o2);
                    block = 1; continue;
                case 38:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.d(o0, o2);
                    block = 1; continue;
                case 39:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.a(o0, o2);
                    block = 1; continue;
                case 40:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.g.b(o0, o2);
                    block = 1; continue;
                case 41:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    api.io.sentry.protocol.g.g(o0, o2);
                    block = 1; continue;
                case 42:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.c(o0, o2);
                    block = 1; continue;
                case 43:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.g.i(o0, o2);
                    block = 1; continue;
                case 44:
                    ((api.io.sentry.protocol.g) o0).j(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
