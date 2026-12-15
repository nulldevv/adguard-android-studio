package lowered.io.sentry.rrweb;

/** RRWebInteractionMoveEvent.java (io.sentry.rrweb.f$a) */
public final class RRWebInteractionMoveEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/f; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebInteractionMoveEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) o0).$init();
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
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) o0).o(o2);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/f;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$a) o0).$init();
                    ((api.io.sentry.ObjectReader) arg2).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg2).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o2 != o3) { block = 10; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg2).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    o3 = "pointerId";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 3:
                    o3 = "positions";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 8; continue; }
                case 4:
                    i3 = ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$a) o0).a(arg1, o2, arg2, arg3);
                    if (i3 != 0) { block = 1; continue; }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 7:
                    ((api.io.sentry.ObjectReader) arg2).T(arg3, o1, o2);
                    block = 1; continue;
                case 8:
                    o2 = api.io.sentry.rrweb.RRWebInteractionMoveEvent$b$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$b$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg2).H0(arg3, o2);
                    api.io.sentry.rrweb.RRWebInteractionMoveEvent.i(arg1, o2);
                    block = 1; continue;
                case 9:
                    i2 = ((api.io.sentry.ObjectReader) arg2).e0();
                    api.io.sentry.rrweb.RRWebInteractionMoveEvent.j(arg1, i2);
                    block = 1; continue;
                case 10:
                    ((api.io.sentry.rrweb.RRWebInteractionMoveEvent) arg1).l(o1);
                    ((api.io.sentry.ObjectReader) arg2).k();
                    return;
            }
        }
    }
}
