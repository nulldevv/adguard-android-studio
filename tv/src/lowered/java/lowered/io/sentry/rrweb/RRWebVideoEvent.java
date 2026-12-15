package lowered.io.sentry.rrweb;

/** RRWebVideoEvent.java (io.sentry.rrweb.i) */
public final class RRWebVideoEvent {
    public String j;
    public int k;
    public long l;
    public long m;
    public String n;
    public String o;
    public int p;
    public int q;
    public int r;
    public String s;
    public int t;
    public int u;
    public int v;
    /** Ljava/util/Map; */
    public Object w;
    /** Ljava/util/Map; */
    public Object x;
    /** Ljava/util/Map; */
    public Object y;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.Custom;
        ((api.io.sentry.rrweb.RRWebEvent) self).$init(o0);
        o0 = "h264";
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).n = o0;
        o0 = "mp4";
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).o = o0;
        o0 = "constant";
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).s = o0;
        o0 = "video";
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).j = o0;
        return;
    }

    /** g(Lio/sentry/rrweb/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).j = arg2;
        return arg2;
    }

    /** h(Lio/sentry/rrweb/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).s = arg2;
        return arg2;
    }

    /** i(Lio/sentry/rrweb/i;I)I */
    public static int i(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).k = arg2;
        return arg2;
    }

    /** j(Lio/sentry/rrweb/i;I)I */
    public static int j(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).u = arg2;
        return arg2;
    }

    /** k(Lio/sentry/rrweb/i;I)I */
    public static int k(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).v = arg2;
        return arg2;
    }

    /** l(Lio/sentry/rrweb/i;J)J */
    public static long l(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).l = arg2;
        return arg2;
    }

    /** m(Lio/sentry/rrweb/i;J)J */
    public static long m(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).m = arg2;
        return arg2;
    }

    /** n(Lio/sentry/rrweb/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).o = arg2;
        return arg2;
    }

    /** o(Lio/sentry/rrweb/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).n = arg2;
        return arg2;
    }

    /** p(Lio/sentry/rrweb/i;I)I */
    public static int p(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).p = arg2;
        return arg2;
    }

    /** q(Lio/sentry/rrweb/i;I)I */
    public static int q(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).q = arg2;
        return arg2;
    }

    /** r(Lio/sentry/rrweb/i;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).r = arg2;
        return arg2;
    }

    /** s(Lio/sentry/rrweb/i;I)I */
    public static int s(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).t = arg2;
        return arg2;
    }

    /** t(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "tag";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "payload";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebVideoEvent) self).u(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).y;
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
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).y;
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

    /** u(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "segmentId";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).k;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "size";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).l;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "duration";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).m;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "encoding";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "container";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).o;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "height";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).p;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "width";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).q;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "frameCount";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).r;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "frameRate";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).t;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "frameRateType";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).s;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "left";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).u;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "top";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).v;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).x;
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
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).x;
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

    /** A(I)V */
    public static void A(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).u = arg1;
        return;
    }

    /** B(Ljava/util/Map;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).x = arg1;
        return;
    }

    /** C(I)V */
    public static void C(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).k = arg1;
        return;
    }

    /** D(J)V */
    public static void D(Object self, long arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).l = arg1;
        return;
    }

    /** E(I)V */
    public static void E(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).v = arg1;
        return;
    }

    /** F(Ljava/util/Map;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).w = arg1;
        return;
    }

    /** G(I)V */
    public static void G(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).q = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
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
                    if (arg1 == null) { block = 23; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.rrweb.RRWebVideoEvent.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 23; continue;
                case 5:
                    i2 = ((api.io.sentry.rrweb.RRWebEvent) self).$parent$$equals(arg1);
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.rrweb.RRWebVideoEvent.class);
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).k;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).k;
                    if (i2 != i3) { block = 21; continue; }
                case 8:
                    l2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).l;
                    l4 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).l;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 21; continue; }
                case 9:
                    l2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).m;
                    l4 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).m;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 21; continue; }
                case 10:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).p;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).p;
                    if (i2 != i3) { block = 21; continue; }
                case 11:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).q;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).q;
                    if (i2 != i3) { block = 21; continue; }
                case 12:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).r;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).r;
                    if (i2 != i3) { block = 21; continue; }
                case 13:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).t;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).t;
                    if (i2 != i3) { block = 21; continue; }
                case 14:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).u;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).u;
                    if (i2 != i3) { block = 21; continue; }
                case 15:
                    i2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).v;
                    i3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).v;
                    if (i2 != i3) { block = 21; continue; }
                case 16:
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).j;
                    o3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 21; continue; }
                case 17:
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).n;
                    o3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).n;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 21; continue; }
                case 18:
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).o;
                    o3 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).o;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).s;
                    arg1 = ((api.io.sentry.rrweb.RRWebVideoEvent) arg1).s;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i0 = i1;
                case 22:
                    return i0;
                case 23:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0;
        long l4 = 0L, l5 = 0L;
        i0 = ((api.io.sentry.rrweb.RRWebEvent) self).$parent$$hashCode();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).j;
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).k;
        o3 = api.java.lang.Integer.valueOf(i0);
        l4 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).l;
        o4 = api.java.lang.Long.valueOf(l4);
        l5 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).m;
        o5 = api.java.lang.Long.valueOf(l5);
        o6 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).n;
        o7 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).o;
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).p;
        o8 = api.java.lang.Integer.valueOf(i0);
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).q;
        o9 = api.java.lang.Integer.valueOf(i0);
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).r;
        o10 = api.java.lang.Integer.valueOf(i0);
        o11 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).s;
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).t;
        o12 = api.java.lang.Integer.valueOf(i0);
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).u;
        o13 = api.java.lang.Integer.valueOf(i0);
        i0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).v;
        o14 = api.java.lang.Integer.valueOf(i0);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7, (api.java.lang.Object) o8, (api.java.lang.Object) o9, (api.java.lang.Object) o10, (api.java.lang.Object) o11, (api.java.lang.Object) o12, (api.java.lang.Object) o13, (api.java.lang.Object) o14};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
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
                    ((api.io.sentry.rrweb.RRWebVideoEvent) self).t(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).w;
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
                    o2 = ((api.io.sentry.rrweb.RRWebVideoEvent) self).w;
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

    /** v(Ljava/util/Map;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).y = arg1;
        return;
    }

    /** w(J)V */
    public static void w(Object self, long arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).m = arg1;
        return;
    }

    /** x(I)V */
    public static void x(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).r = arg1;
        return;
    }

    /** y(I)V */
    public static void y(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).t = arg1;
        return;
    }

    /** z(I)V */
    public static void z(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebVideoEvent) self).p = arg1;
        return;
    }
}
