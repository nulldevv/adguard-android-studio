package lowered.io.sentry;

/** io.sentry.r2 */
public final class r2 {
    public int A;
    /** Ljava/util/Date; */
    public Object B;
    /** Ljava/util/Date; */
    public Object C;
    /** Ljava/util/List; */
    public Object D;
    /** Ljava/util/List; */
    public Object E;
    /** Ljava/util/List; */
    public Object F;
    /** Ljava/util/Map; */
    public Object G;
    /** Ljava/io/File; */
    public Object w;
    public String x;
    /** Lio/sentry/r2$b; */
    public Object y;
    /** Lio/sentry/protocol/r; */
    public Object z;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.io.sentry.u1) self).$init();
        o0 = api.io.sentry.protocol.r.$allocate();
        ((api.io.sentry.protocol.r) o0).$init();
        ((api.io.sentry.r2) self).z = o0;
        o0 = "replay_event";
        ((api.io.sentry.r2) self).x = o0;
        o0 = api.io.sentry.r2$b.SESSION;
        ((api.io.sentry.r2) self).y = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.r2) self).E = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.r2) self).F = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.io.sentry.r2) self).D = o0;
        o0 = api.io.sentry.j.c();
        ((api.io.sentry.r2) self).B = o0;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 15; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.r2.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.r2.class);
                    i2 = ((api.io.sentry.r2) self).A;
                    i3 = ((api.io.sentry.r2) arg1).A;
                    if (i2 != i3) { block = 13; continue; }
                case 6:
                    o2 = ((api.io.sentry.r2) self).x;
                    o3 = ((api.io.sentry.r2) arg1).x;
                    i2 = api.io.sentry.util.p.a(o2, o3);
                    if (i2 == 0) { block = 13; continue; }
                case 7:
                    o2 = ((api.io.sentry.r2) self).y;
                    o3 = ((api.io.sentry.r2) arg1).y;
                    if (o2 != o3) { block = 13; continue; }
                case 8:
                    o2 = ((api.io.sentry.r2) self).z;
                    o3 = ((api.io.sentry.r2) arg1).z;
                    i2 = api.io.sentry.util.p.a(o2, o3);
                    if (i2 == 0) { block = 13; continue; }
                case 9:
                    o2 = ((api.io.sentry.r2) self).D;
                    o3 = ((api.io.sentry.r2) arg1).D;
                    i2 = api.io.sentry.util.p.a(o2, o3);
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    o2 = ((api.io.sentry.r2) self).E;
                    o3 = ((api.io.sentry.r2) arg1).E;
                    i2 = api.io.sentry.util.p.a(o2, o3);
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.io.sentry.r2) self).F;
                    arg1 = ((api.io.sentry.r2) arg1).F;
                    iA1 = api.io.sentry.util.p.a(o2, arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = i1;
                case 14:
                    return i0;
                case 15:
                    return i1;
            }
        }
    }

    /** g0()Ljava/util/Date; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.r2) self).B;
        return o0;
    }

    /** h0()Ljava/io/File; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.r2) self).w;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0;
        o0 = ((api.io.sentry.r2) self).x;
        o1 = ((api.io.sentry.r2) self).y;
        o2 = ((api.io.sentry.r2) self).z;
        i3 = ((api.io.sentry.r2) self).A;
        o3 = api.java.lang.Integer.valueOf(i3);
        o4 = ((api.io.sentry.r2) self).D;
        o5 = ((api.io.sentry.r2) self).E;
        o6 = ((api.io.sentry.r2) self).F;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6};
        i0 = api.io.sentry.util.p.b(o0);
        return i0;
    }

    /** i0(Ljava/util/List;)V */
    public static void i0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).E = arg1;
        return;
    }

    /** j0(Lio/sentry/protocol/r;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).z = arg1;
        return;
    }

    /** k0(Ljava/util/Date;)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).C = arg1;
        return;
    }

    /** l0(Lio/sentry/r2$b;)V */
    public static void l0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).y = arg1;
        return;
    }

    /** m0(I)V */
    public static void m0(Object self, int arg1) throws Throwable {
        ((api.io.sentry.r2) self).A = arg1;
        return;
    }

    /** n0(Ljava/util/Date;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).B = arg1;
        return;
    }

    /** o0(Ljava/util/List;)V */
    public static void o0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).F = arg1;
        return;
    }

    /** p0(Ljava/lang/String;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).x = arg1;
        return;
    }

    /** q0(Ljava/util/Map;)V */
    public static void q0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).G = arg1;
        return;
    }

    /** r0(Ljava/util/List;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).D = arg1;
        return;
    }

    /** s0(Ljava/io/File;)V */
    public static void s0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.r2) self).w = arg1;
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
                    ((api.io.sentry.N0) arg1).l();
                    o0 = "type";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).x;
                    ((api.io.sentry.N0) o0).c(o1);
                    o0 = "replay_type";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).y;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                    o0 = "segment_id";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    i1 = ((api.io.sentry.r2) self).A;
                    l1 = (long) i1;
                    ((api.io.sentry.N0) o0).a(l1);
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).B;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.r2) self).z;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "replay_id";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).z;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 2:
                    o0 = ((api.io.sentry.r2) self).C;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "replay_start_timestamp";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).C;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.r2) self).D;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "urls";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).D;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 6:
                    o0 = ((api.io.sentry.r2) self).E;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "error_ids";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).E;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.r2) self).F;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "trace_ids";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.r2) self).F;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 10:
                    o0 = api.io.sentry.u1$b.$allocate();
                    ((api.io.sentry.u1$b) o0).$init();
                    ((api.io.sentry.u1$b) o0).a(self, arg1, arg2);
                    o0 = ((api.io.sentry.r2) self).G;
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.r2) self).G;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.N0) arg1).n(o1);
                    ((api.io.sentry.N0) o1).g(arg2, o2);
                    block = 12; continue;
                case 14:
                    ((api.io.sentry.N0) arg1).j();
                    return;
            }
        }
    }
}
