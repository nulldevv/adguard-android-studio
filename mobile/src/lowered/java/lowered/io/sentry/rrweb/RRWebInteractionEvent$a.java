package lowered.io.sentry.rrweb;

/** RRWebInteractionEvent.java (io.sentry.rrweb.e$a) */
public final class RRWebInteractionEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.RRWebInteractionEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/e; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebInteractionEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o0).$init();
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
                    ((api.io.sentry.rrweb.RRWebInteractionEvent$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) o0).t(o2);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/e;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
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
                    if (o2 != o3) { block = 33; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg2).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case 120: block = 19; continue;
                        case 121: block = 16; continue;
                        case 3355: block = 13; continue;
                        case 3575610: block = 10; continue;
                        case 768858903: block = 7; continue;
                        case 1565043768: block = 4; continue;
                    }
                case 3:
                    block = 22; continue;
                case 4:
                    o3 = "pointerId";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 22; continue;
                case 6:
                    i4 = 5;
                    block = 22; continue;
                case 7:
                    o3 = "pointerType";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 22; continue;
                case 9:
                    i4 = 4;
                    block = 22; continue;
                case 10:
                    o3 = "type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    i4 = 3;
                    block = 22; continue;
                case 13:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    i4 = 2;
                    block = 22; continue;
                case 16:
                    o3 = "y";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 22; continue;
                case 18:
                    i4 = 1;
                    block = 22; continue;
                case 19:
                    o3 = "x";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i4 = 0;
                    o4 = null;
                case 22:
                    switch (i4) {
                        case 0: block = 32; continue;
                        case 1: block = 31; continue;
                        case 2: block = 30; continue;
                        case 3: block = 29; continue;
                        case 4: block = 28; continue;
                        case 5: block = 27; continue;
                    }
                case 23:
                    i3 = ((api.io.sentry.rrweb.RRWebIncrementalSnapshotEvent$a) o0).a(arg1, o2, arg2, arg3);
                    if (i3 != 0) { block = 1; continue; }
                case 24:
                    if (o1 != null) { block = 26; continue; }
                case 25:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 26:
                    ((api.io.sentry.ObjectReader) arg2).T(arg3, o1, o2);
                    block = 1; continue;
                case 27:
                    i2 = ((api.io.sentry.ObjectReader) arg2).e0();
                    api.io.sentry.rrweb.RRWebInteractionEvent.n(arg1, i2);
                    block = 1; continue;
                case 28:
                    i2 = ((api.io.sentry.ObjectReader) arg2).e0();
                    api.io.sentry.rrweb.RRWebInteractionEvent.m(arg1, i2);
                    block = 1; continue;
                case 29:
                    o2 = api.io.sentry.rrweb.RRWebInteractionEvent$b$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebInteractionEvent$b$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg2).q0(arg3, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.rrweb.RRWebInteractionEvent$b.class);
                    api.io.sentry.rrweb.RRWebInteractionEvent.i(arg1, o2);
                    block = 1; continue;
                case 30:
                    i2 = ((api.io.sentry.ObjectReader) arg2).e0();
                    api.io.sentry.rrweb.RRWebInteractionEvent.j(arg1, i2);
                    block = 1; continue;
                case 31:
                    i2 = Float.floatToRawIntBits(((api.io.sentry.ObjectReader) arg2).M());
                    api.io.sentry.rrweb.RRWebInteractionEvent.l(arg1, Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 32:
                    i2 = Float.floatToRawIntBits(((api.io.sentry.ObjectReader) arg2).M());
                    api.io.sentry.rrweb.RRWebInteractionEvent.k(arg1, Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 33:
                    ((api.io.sentry.rrweb.RRWebInteractionEvent) arg1).p(o1);
                    ((api.io.sentry.ObjectReader) arg2).k();
                    return;
            }
        }
    }
}
