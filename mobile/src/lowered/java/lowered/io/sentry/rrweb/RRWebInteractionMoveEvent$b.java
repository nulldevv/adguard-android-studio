package lowered.io.sentry.rrweb;

/** RRWebInteractionMoveEvent.java (io.sentry.rrweb.f$b) */
public final class RRWebInteractionMoveEvent$b {
    public int e;
    public float i;
    public float j;
    public long k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/rrweb/f$b;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/rrweb/f$b;F)F */
    public static float b(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) arg1).i = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** c(Lio/sentry/rrweb/f$b;F)F */
    public static float c(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) arg1).j = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** d(Lio/sentry/rrweb/f$b;J)J */
    public static long d(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) arg1).k = arg2;
        return arg2;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).k;
        return l0;
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).e = arg1;
        return;
    }

    /** g(J)V */
    public static void g(Object self, long arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).k = arg1;
        return;
    }

    /** h(Ljava/util/Map;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).l = arg1;
        return;
    }

    /** i(F)V */
    public static void i(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).i = Float.intBitsToFloat(bits1);
        return;
    }

    /** j(F)V */
    public static void j(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).j = Float.intBitsToFloat(bits1);
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).e;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "x";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = Float.floatToRawIntBits(((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).i);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.io.sentry.ObjectWriter) o0).b(Double.longBitsToDouble(l1));
                    o0 = "y";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = Float.floatToRawIntBits(((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).j);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.io.sentry.ObjectWriter) o0).b(Double.longBitsToDouble(l1));
                    o0 = "timeOffset";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).k;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b) self).l;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
