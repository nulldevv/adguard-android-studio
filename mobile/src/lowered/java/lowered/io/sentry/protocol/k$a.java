package lowered.io.sentry.protocol;

/** io.sentry.protocol.k$a */
public final class k$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.k$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/k; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.k.$allocate();
                    ((api.io.sentry.protocol.k) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 28; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case 107876: block = 16; continue;
                        case 108114: block = 13; continue;
                        case 114251: block = 10; continue;
                        case 3552281: block = 7; continue;
                        case 94851343: block = 4; continue;
                    }
                case 3:
                    block = 19; continue;
                case 4:
                    o3 = "count";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i4 = 4;
                    block = 19; continue;
                case 7:
                    o3 = "tags";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    i4 = 3;
                    block = 19; continue;
                case 10:
                    o3 = "sum";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i4 = 2;
                    block = 19; continue;
                case 13:
                    o3 = "min";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    i4 = 1;
                    block = 19; continue;
                case 16:
                    o3 = "max";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i4 = 0;
                    o4 = null;
                case 19:
                    switch (i4) {
                        case 0: block = 27; continue;
                        case 1: block = 26; continue;
                        case 2: block = 25; continue;
                        case 3: block = 24; continue;
                        case 4: block = 23; continue;
                    }
                case 20:
                    if (o1 != null) { block = 22; continue; }
                case 21:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 22:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 23:
                    i2 = ((api.io.sentry.M0) arg1).e0();
                    ((api.io.sentry.protocol.k) o0).b(i2);
                    block = 1; continue;
                case 24:
                    o2 = ((api.io.sentry.M0) arg1).y0();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map.class);
                    o2 = api.io.sentry.util.b.d(o2);
                    api.io.sentry.protocol.k.a(o0, o2);
                    block = 1; continue;
                case 25:
                    l2 = Double.doubleToRawLongBits(((api.io.sentry.M0) arg1).O());
                    ((api.io.sentry.protocol.k) o0).e(Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 26:
                    l2 = Double.doubleToRawLongBits(((api.io.sentry.M0) arg1).O());
                    ((api.io.sentry.protocol.k) o0).d(Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 27:
                    l2 = Double.doubleToRawLongBits(((api.io.sentry.M0) arg1).O());
                    ((api.io.sentry.protocol.k) o0).c(Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 28:
                    ((api.io.sentry.protocol.k) o0).f(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
