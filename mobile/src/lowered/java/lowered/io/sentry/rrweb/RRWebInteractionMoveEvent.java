package lowered.io.sentry.rrweb;

/** RRWebInteractionMoveEvent.java (io.sentry.rrweb.f) */
public final class RRWebInteractionMoveEvent {
    public int k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$b.TouchMove;
        ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent) self).$init(o0);
        return;
    }

    /** i(Lio/sentry/rrweb/f;Ljava/util/List;)Ljava/util/List; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) arg1).l = arg2;
        return arg2;
    }

    /** j(Lio/sentry/rrweb/f;I)I */
    public static int j(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) arg1).k = arg2;
        return arg2;
    }

    /** k(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c.$allocate();
                    ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c) o0).$init();
                    ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$c) o0).a(self, arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "positions";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 3:
                    o0 = "pointerId";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).k;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).n;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).n;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 5; continue;
                case 7:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).n = arg1;
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).k = arg1;
        return;
    }

    /** n(Ljava/util/List;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).l = arg1;
        return;
    }

    /** o(Ljava/util/Map;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).m = arg1;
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
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebEvent$b.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).$init();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).a(self, arg1, arg2);
                    o0 = "data";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).k(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).m;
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
                    o2 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) self).m;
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
