package lowered.io.sentry.rrweb;

/** RRWebMetaEvent.java (io.sentry.rrweb.g) */
public final class RRWebMetaEvent {
    public String j;
    public int k;
    public int l;
    /** Ljava/util/Map; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.Meta;
        ((api.io.sentry.rrweb.RRWebEvent) self).$init(o0);
        o0 = "";
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).j = o0;
        return;
    }

    /** g(Lio/sentry/rrweb/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).j = arg2;
        return arg2;
    }

    /** h(Lio/sentry/rrweb/g;I)I */
    public static int h(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).k = arg2;
        return arg2;
    }

    /** i(Lio/sentry/rrweb/g;I)I */
    public static int i(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).l = arg2;
        return arg2;
    }

    /** j(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "href";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "height";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).k;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = "width";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).l;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).m;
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
                    o2 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).m;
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
                    if (arg1 == null) { block = 13; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.rrweb.RRWebMetaEvent.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    i2 = ((api.io.sentry.rrweb.RRWebEvent) self).$parent$$equals(arg1);
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.rrweb.RRWebMetaEvent.class);
                    i2 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).k;
                    i3 = ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).k;
                    if (i2 != i3) { block = 11; continue; }
                case 8:
                    i2 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).l;
                    i3 = ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).l;
                    if (i2 != i3) { block = 11; continue; }
                case 9:
                    o2 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).j;
                    arg1 = ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).j;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    return i0;
                case 13:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = ((api.io.sentry.rrweb.RRWebEvent) self).$parent$$hashCode();
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).j;
        i2 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).k;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = ((api.io.sentry.rrweb.RRWebMetaEvent) self).l;
        o3 = api.java.lang.Integer.valueOf(i3);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** k(Ljava/util/Map;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).n = arg1;
        return;
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).k = arg1;
        return;
    }

    /** m(Ljava/util/Map;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).m = arg1;
        return;
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).l = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.io.sentry.ObjectWriter) arg1).l();
        o0 = api.io.sentry.rrweb.RRWebEvent$b.$allocate();
        ((api.io.sentry.rrweb.RRWebEvent$b) o0).$init();
        ((api.io.sentry.rrweb.RRWebEvent$b) o0).a(self, arg1, arg2);
        o0 = "data";
        ((api.io.sentry.ObjectWriter) arg1).n(o0);
        ((api.io.sentry.rrweb.RRWebMetaEvent) self).j(arg1, arg2);
        ((api.io.sentry.ObjectWriter) arg1).j();
        return;
    }
}
