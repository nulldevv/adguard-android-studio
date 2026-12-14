package lowered.io.sentry;

/** io.sentry.a2 */
public final class a2 {
    /** Lio/sentry/E2; */
    public Object A;
    /** Lio/sentry/h2; */
    public Object B;
    public String C;
    /** Ljava/util/List; */
    public Object D;
    /** Ljava/util/Map; */
    public Object E;
    /** Ljava/util/Map; */
    public Object F;
    /** Ljava/util/Date; */
    public Object w;
    /** Lio/sentry/protocol/j; */
    public Object x;
    public String y;
    /** Lio/sentry/E2; */
    public Object z;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.protocol.r.$allocate();
        ((api.io.sentry.protocol.r) o0).$init();
        o1 = api.io.sentry.j.c();
        ((api.io.sentry.a2) self).$init(o0, o1);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Ljava/util/Date;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.u1) self).$init(arg1);
        ((api.io.sentry.a2) self).w = arg2;
        return;
    }

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).$init();
        ((api.io.sentry.u1) self).q = arg1;
        return;
    }

    /** g0(Lio/sentry/a2;Ljava/util/Date;)Ljava/util/Date; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).w = arg2;
        return arg2;
    }

    /** h0(Lio/sentry/a2;Lio/sentry/protocol/j;)Lio/sentry/protocol/j; */
    public static Object h0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).x = arg2;
        return arg2;
    }

    /** i0(Lio/sentry/a2;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).y = arg2;
        return arg2;
    }

    /** j0(Lio/sentry/a2;Lio/sentry/E2;)Lio/sentry/E2; */
    public static Object j0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).z = arg2;
        return arg2;
    }

    /** k0(Lio/sentry/a2;Lio/sentry/E2;)Lio/sentry/E2; */
    public static Object k0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).A = arg2;
        return arg2;
    }

    /** l0(Lio/sentry/a2;Lio/sentry/h2;)Lio/sentry/h2; */
    public static Object l0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).B = arg2;
        return arg2;
    }

    /** m0(Lio/sentry/a2;Ljava/lang/String;)Ljava/lang/String; */
    public static Object m0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).C = arg2;
        return arg2;
    }

    /** n0(Lio/sentry/a2;Ljava/util/List;)Ljava/util/List; */
    public static Object n0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).D = arg2;
        return arg2;
    }

    /** o0(Lio/sentry/a2;Ljava/util/Map;)Ljava/util/Map; */
    public static Object o0(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.a2) arg1).F = arg2;
        return arg2;
    }

    /** A0(Ljava/util/List;)V */
    public static void A0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.io.sentry.a2) self).D = o0;
                    return;
            }
        }
    }

    /** B0(Lio/sentry/h2;)V */
    public static void B0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).B = arg1;
        return;
    }

    /** C0(Lio/sentry/protocol/j;)V */
    public static void C0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).x = arg1;
        return;
    }

    /** D0(Ljava/util/Map;)V */
    public static void D0(Object self, Object arg1) throws Throwable {
        arg1 = api.io.sentry.util.b.e(arg1);
        ((api.io.sentry.a2) self).F = arg1;
        return;
    }

    /** E0(Ljava/util/List;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.E2.$allocate();
        ((api.io.sentry.E2) o0).$init(arg1);
        ((api.io.sentry.a2) self).z = o0;
        return;
    }

    /** F0(Ljava/util/Date;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).w = arg1;
        return;
    }

    /** G0(Ljava/lang/String;)V */
    public static void G0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).C = arg1;
        return;
    }

    /** H0(Ljava/util/Map;)V */
    public static void H0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.a2) self).E = arg1;
        return;
    }

    /** p0()Ljava/util/List; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.a2) self).A;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.io.sentry.E2) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** q0()Ljava/util/List; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.a2) self).D;
        return o0;
    }

    /** r0()Lio/sentry/h2; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.a2) self).B;
        return o0;
    }

    /** s0()Ljava/util/Map; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.a2) self).F;
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.N0) arg1).m();
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).w;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.a2) self).x;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "message";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).x;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 2:
                    o0 = ((api.io.sentry.a2) self).y;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "logger";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).y;
                    ((api.io.sentry.N0) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.a2) self).z;
                    o1 = "values";
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.io.sentry.E2) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = "threads";
                    ((api.io.sentry.N0) arg1).n(o0);
                    ((api.io.sentry.N0) arg1).m();
                    o0 = ((api.io.sentry.N0) arg1).n(o1);
                    o2 = ((api.io.sentry.a2) self).z;
                    o2 = ((api.io.sentry.E2) o2).a();
                    ((api.io.sentry.N0) o0).g(arg2, o2);
                    ((api.io.sentry.N0) arg1).k();
                case 7:
                    o0 = ((api.io.sentry.a2) self).A;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.io.sentry.E2) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "exception";
                    ((api.io.sentry.N0) arg1).n(o0);
                    ((api.io.sentry.N0) arg1).m();
                    o0 = ((api.io.sentry.N0) arg1).n(o1);
                    o1 = ((api.io.sentry.a2) self).A;
                    o1 = ((api.io.sentry.E2) o1).a();
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                    ((api.io.sentry.N0) arg1).k();
                case 10:
                    o0 = ((api.io.sentry.a2) self).B;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "level";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).B;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 12:
                    o0 = ((api.io.sentry.a2) self).C;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "transaction";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).C;
                    ((api.io.sentry.N0) o0).c(o1);
                case 14:
                    o0 = ((api.io.sentry.a2) self).D;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "fingerprint";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).D;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 16:
                    o0 = ((api.io.sentry.a2) self).F;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "modules";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.a2) self).F;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 18:
                    o0 = api.io.sentry.u1$b.$allocate();
                    ((api.io.sentry.u1$b) o0).$init();
                    ((api.io.sentry.u1$b) o0).a(self, arg1, arg2);
                    o0 = ((api.io.sentry.a2) self).E;
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.a2) self).E;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.N0) arg1).n(o1);
                    ((api.io.sentry.N0) arg1).g(arg2, o2);
                    block = 20; continue;
                case 22:
                    ((api.io.sentry.N0) arg1).k();
                    return;
            }
        }
    }

    /** t0()Ljava/util/List; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.a2) self).z;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.E2) o0).a();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** u0()Ljava/util/Date; */
    public static Object u0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.a2) self).w;
        o0 = ((api.java.util.Date) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
        return o0;
    }

    /** v0()Ljava/lang/String; */
    public static Object v0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.a2) self).C;
        return o0;
    }

    /** w0()Lio/sentry/protocol/q; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.a2) self).A;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.io.sentry.E2) o0).a();
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.q.class);
                    o2 = ((api.io.sentry.protocol.q) o1).g();
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    o2 = ((api.io.sentry.protocol.q) o1).g();
                    o2 = ((api.io.sentry.protocol.i) o2).h();
                    if (o2 == null) { block = 2; continue; }
                case 5:
                    o2 = ((api.io.sentry.protocol.q) o1).g();
                    o2 = ((api.io.sentry.protocol.i) o2).h();
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 != 0) { block = 2; continue; }
                case 6:
                    return o1;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.a2) self).w0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.a2) self).A;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.E2) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** z0(Ljava/util/List;)V */
    public static void z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.E2.$allocate();
        ((api.io.sentry.E2) o0).$init(arg1);
        ((api.io.sentry.a2) self).A = o0;
        return;
    }
}
