package lowered.io.sentry;

/** io.sentry.W2 */
public final class W2 {
    /** Ljava/lang/Double; */
    public static Object c;
    /** Lio/sentry/q2; */
    public Object a;
    /** Lio/sentry/util/s; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 4607182418800017408L;
        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        api.io.sentry.W2.c = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "options are required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.q2.class);
        i0 = 0;
        o0 = null;
        ((api.io.sentry.W2) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/util/s;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.W2) self).a = arg1;
        ((api.io.sentry.W2) self).b = arg2;
        return;
    }

    /** a()Lio/sentry/util/s; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.W2) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.util.u.a();
                case 2:
                    return o0;
            }
        }
    }

    /** b(Lio/sentry/d1;)Lio/sentry/X2; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.d1) arg1).a();
                    o0 = ((api.io.sentry.L2) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.W2) self).a;
                    ((api.io.sentry.q2) o0).getProfilesSampler();
                    o0 = ((api.io.sentry.W2) self).a;
                    o0 = ((api.io.sentry.q2) o0).getProfilesSampleRate();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.io.sentry.W2) self).c(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = ((api.io.sentry.W2) self).a;
                    ((api.io.sentry.q2) o2).getTracesSampler();
                    arg1 = ((api.io.sentry.d1) arg1).a();
                    arg1 = ((api.io.sentry.Y2) arg1).u();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    arg1 = ((api.io.sentry.W2) self).a;
                    arg1 = ((api.io.sentry.q2) arg1).getTracesSampleRate();
                    o2 = ((api.io.sentry.W2) self).a;
                    o2 = ((api.io.sentry.q2) o2).getEnableTracing();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = ((api.java.lang.Boolean) o3).$equals(o2);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.io.sentry.W2.c;
                    block = 11; continue;
                case 10:
                    o2 = o3;
                case 11:
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    arg1 = o2;
                case 13:
                    o2 = ((api.io.sentry.W2) self).a;
                    o2 = ((api.io.sentry.q2) o2).getBackpressureMonitor();
                    i2 = ((api.io.sentry.backpressure.b) o2).a();
                    l4 = Double.doubleToRawLongBits((double) i2);
                    l6 = 4611686018427387904L;
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4)));
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    arg1 = o3;
                    block = 16; continue;
                case 15:
                    l6 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l6));
                case 16:
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    o2 = api.io.sentry.X2.$allocate();
                    i3 = ((api.io.sentry.W2) self).c(arg1);
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.io.sentry.X2) o2).$init(o3, arg1, o1, o0);
                    return o2;
                case 18:
                    arg1 = api.io.sentry.X2.$allocate();
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.io.sentry.X2) arg1).$init(o0, o3, o0, o3);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Double;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    arg1 = ((api.io.sentry.W2) self).a();
                    l2 = Double.doubleToRawLongBits(((api.io.sentry.util.s) arg1).c());
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }
}
