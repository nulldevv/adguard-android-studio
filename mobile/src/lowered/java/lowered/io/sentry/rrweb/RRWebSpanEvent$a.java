package lowered.io.sentry.rrweb;

/** RRWebSpanEvent.java (io.sentry.rrweb.h$a) */
public final class RRWebSpanEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.RRWebSpanEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebSpanEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o0).$init();
                    o1 = api.io.sentry.rrweb.RRWebEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$a) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o3 != o4) { block = 8; continue; }
                case 2:
                    o3 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    o4 = "data";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 7; continue; }
                case 3:
                    i4 = ((api.io.sentry.rrweb.RRWebEvent$a) o1).a(o0, o3, arg1, arg2);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    ((api.io.sentry.rrweb.RRWebSpanEvent$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) o0).v(o2);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/h;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.ObjectReader) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 != o2) { block = 11; continue; }
                case 2:
                    o1 = ((api.io.sentry.ObjectReader) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    o2 = "payload";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 10; continue; }
                case 3:
                    o2 = "tag";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 6:
                    ((api.io.sentry.ObjectReader) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 7:
                    o1 = ((api.io.sentry.ObjectReader) arg2).P();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = "";
                case 9:
                    api.io.sentry.rrweb.RRWebSpanEvent.g(arg1, o1);
                    block = 1; continue;
                case 10:
                    ((api.io.sentry.rrweb.RRWebSpanEvent$a) self).d(arg1, arg2, arg3);
                    block = 1; continue;
                case 11:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).p(o0);
                    ((api.io.sentry.ObjectReader) arg2).k();
                    return;
            }
        }
    }

    /** d(Lio/sentry/rrweb/h;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.ObjectReader) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 != o2) { block = 29; continue; }
                case 2:
                    o1 = ((api.io.sentry.ObjectReader) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = -1;
                    switch (i2) {
                        case -1724546052: block = 16; continue;
                        case -356088197: block = 13; continue;
                        case -299216172: block = 10; continue;
                        case 3553: block = 7; continue;
                        case 3076010: block = 4; continue;
                    }
                case 3:
                    block = 19; continue;
                case 4:
                    o2 = "data";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i3 = 4;
                    block = 19; continue;
                case 7:
                    o2 = "op";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    i3 = 3;
                    block = 19; continue;
                case 10:
                    o2 = "startTimestamp";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i3 = 2;
                    block = 19; continue;
                case 13:
                    o2 = "endTimestamp";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    i3 = 1;
                    block = 19; continue;
                case 16:
                    o2 = "description";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i3 = 0;
                    o3 = null;
                case 19:
                    switch (i3) {
                        case 0: block = 28; continue;
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                        case 3: block = 25; continue;
                        case 4: block = 23; continue;
                    }
                case 20:
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 22:
                    ((api.io.sentry.ObjectReader) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 23:
                    o1 = ((api.io.sentry.ObjectReader) arg2).y0();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o1 = api.io.sentry.util.CollectionUtils.d(o1);
                    if (o1 == null) { block = 1; continue; }
                case 24:
                    api.io.sentry.rrweb.RRWebSpanEvent.l(arg1, o1);
                    block = 1; continue;
                case 25:
                    o1 = ((api.io.sentry.ObjectReader) arg2).P();
                    api.io.sentry.rrweb.RRWebSpanEvent.h(arg1, o1);
                    block = 1; continue;
                case 26:
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.ObjectReader) arg2).O());
                    api.io.sentry.rrweb.RRWebSpanEvent.j(arg1, Double.longBitsToDouble(l1));
                    block = 1; continue;
                case 27:
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.ObjectReader) arg2).O());
                    api.io.sentry.rrweb.RRWebSpanEvent.k(arg1, Double.longBitsToDouble(l1));
                    block = 1; continue;
                case 28:
                    o1 = ((api.io.sentry.ObjectReader) arg2).P();
                    api.io.sentry.rrweb.RRWebSpanEvent.i(arg1, o1);
                    block = 1; continue;
                case 29:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).t(o0);
                    ((api.io.sentry.ObjectReader) arg2).k();
                    return;
            }
        }
    }
}
