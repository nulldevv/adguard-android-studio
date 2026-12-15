package lowered.io.sentry.rrweb;

/** RRWebInteractionEvent.java (io.sentry.rrweb.e) */
public final class RRWebInteractionEvent {
    /** Lio/sentry/rrweb/e$b; */
    public Object k;
    public int l;
    public float m;
    public float n;
    public int o;
    public int p;
    /** Ljava/util/Map; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.MouseInteraction;
        ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent) self).$init(o0);
        i0 = 2;
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).o = i0;
        return;
    }

    /** i(Lio/sentry/rrweb/e;Lio/sentry/rrweb/e$b;)Lio/sentry/rrweb/e$b; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).k = arg2;
        return arg2;
    }

    /** j(Lio/sentry/rrweb/e;I)I */
    public static int j(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).l = arg2;
        return arg2;
    }

    /** k(Lio/sentry/rrweb/e;F)F */
    public static float k(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).m = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** l(Lio/sentry/rrweb/e;F)F */
    public static float l(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).n = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** m(Lio/sentry/rrweb/e;I)I */
    public static int m(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).o = arg2;
        return arg2;
    }

    /** n(Lio/sentry/rrweb/e;I)I */
    public static int n(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).p = arg2;
        return arg2;
    }

    /** o(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c.$allocate();
                    ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c) o0).$init();
                    ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c) o0).a(self, arg1, arg2);
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).l;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "x";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = Float.floatToRawIntBits(((api.io.sentry.rrweb.RRWebInteractionEvent) self).m);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.io.sentry.ObjectWriter) o0).b(Double.longBitsToDouble(l1));
                    o0 = "y";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = Float.floatToRawIntBits(((api.io.sentry.rrweb.RRWebInteractionEvent) self).n);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.io.sentry.ObjectWriter) o0).b(Double.longBitsToDouble(l1));
                    o0 = "pointerType";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).o;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "pointerId";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).p;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).r;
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
                    o2 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).r;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).r = arg1;
        return;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).l = arg1;
        return;
    }

    /** r(Lio/sentry/rrweb/e$b;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).k = arg1;
        return;
    }

    /** s(I)V */
    public static void s(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).p = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = api.io.sentry.rrweb.RRWebEvent$b.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).$init();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).a(self, arg1, arg2);
                    o0 = "data";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) self).o(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).q;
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
                    o2 = ((api.io.sentry.rrweb.RRWebInteractionEvent) self).q;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** t(Ljava/util/Map;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).q = arg1;
        return;
    }

    /** u(F)V */
    public static void u(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).m = Float.intBitsToFloat(bits1);
        return;
    }

    /** v(F)V */
    public static void v(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.io.sentry.rrweb.RRWebInteractionEvent) self).n = Float.intBitsToFloat(bits1);
        return;
    }
}
