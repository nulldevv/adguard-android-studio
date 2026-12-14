package lowered.io.sentry.rrweb;

/** io.sentry.rrweb.i$a */
public final class i$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.i$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/i; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.rrweb.i.$allocate();
                    ((api.io.sentry.rrweb.i) o0).$init();
                    o1 = api.io.sentry.rrweb.b$a.$allocate();
                    ((api.io.sentry.rrweb.b$a) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.io.sentry.M0) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o3 != o4) { block = 8; continue; }
                case 2:
                    o3 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    o4 = "data";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 7; continue; }
                case 3:
                    i4 = ((api.io.sentry.rrweb.b$a) o1).a(o0, o3, arg1, arg2);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    ((api.io.sentry.rrweb.i$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.i) o0).F(o2);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/i;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.M0) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o1 != o2) { block = 11; continue; }
                case 2:
                    o1 = ((api.io.sentry.M0) arg2).a0();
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
                    ((api.io.sentry.M0) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 7:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = "";
                case 9:
                    api.io.sentry.rrweb.i.g(arg1, o1);
                    block = 1; continue;
                case 10:
                    ((api.io.sentry.rrweb.i$a) self).d(arg1, arg2, arg3);
                    block = 1; continue;
                case 11:
                    ((api.io.sentry.rrweb.i) arg1).v(o0);
                    ((api.io.sentry.M0) arg2).k();
                    return;
            }
        }
    }

    /** d(Lio/sentry/rrweb/i;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.M0) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o1 != o2) { block = 86; continue; }
                case 2:
                    o1 = ((api.io.sentry.M0) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    switch (i2) {
                        case -1992012396: block = 37; continue;
                        case -1627805778: block = 34; continue;
                        case -1221029593: block = 31; continue;
                        case -410956671: block = 28; continue;
                        case -296512606: block = 25; continue;
                        case 115029: block = 22; continue;
                        case 3317767: block = 19; continue;
                        case 3530753: block = 16; continue;
                        case 113126854: block = 13; continue;
                        case 545057773: block = 10; continue;
                        case 1711222099: block = 7; continue;
                        case 2135109831: block = 4; continue;
                    }
                case 3:
                    block = 40; continue;
                case 4:
                    o2 = "frameRateType";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 40; continue;
                case 6:
                    i4 = 11;
                    block = 40; continue;
                case 7:
                    o2 = "encoding";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 40; continue;
                case 9:
                    i4 = 10;
                    block = 40; continue;
                case 10:
                    o2 = "frameRate";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 40; continue;
                case 12:
                    i4 = 9;
                    block = 40; continue;
                case 13:
                    o2 = "width";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 40; continue;
                case 15:
                    i4 = 8;
                    block = 40; continue;
                case 16:
                    o2 = "size";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 40; continue;
                case 18:
                    i4 = 7;
                    block = 40; continue;
                case 19:
                    o2 = "left";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    block = 40; continue;
                case 21:
                    i4 = 6;
                    block = 40; continue;
                case 22:
                    o2 = "top";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 24; continue; }
                case 23:
                    block = 40; continue;
                case 24:
                    i4 = 5;
                    block = 40; continue;
                case 25:
                    o2 = "frameCount";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 27; continue; }
                case 26:
                    block = 40; continue;
                case 27:
                    i4 = 4;
                    block = 40; continue;
                case 28:
                    o2 = "container";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 30; continue; }
                case 29:
                    block = 40; continue;
                case 30:
                    i4 = 3;
                    block = 40; continue;
                case 31:
                    o2 = "height";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 33; continue; }
                case 32:
                    block = 40; continue;
                case 33:
                    i4 = 2;
                    block = 40; continue;
                case 34:
                    o2 = "segmentId";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 36; continue; }
                case 35:
                    block = 40; continue;
                case 36:
                    i4 = 1;
                    block = 40; continue;
                case 37:
                    o2 = "duration";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    i4 = i3;
                case 40:
                    o2 = "";
                    switch (i4) {
                        case 0: block = 85; continue;
                        case 1: block = 84; continue;
                        case 2: block = 80; continue;
                        case 3: block = 76; continue;
                        case 4: block = 72; continue;
                        case 5: block = 68; continue;
                        case 6: block = 64; continue;
                        case 7: block = 60; continue;
                        case 8: block = 56; continue;
                        case 9: block = 52; continue;
                        case 10: block = 48; continue;
                        case 11: block = 44; continue;
                    }
                case 41:
                    if (o0 != null) { block = 43; continue; }
                case 42:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 43:
                    ((api.io.sentry.M0) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 44:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    if (o1 != null) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    o2 = o1;
                case 47:
                    api.io.sentry.rrweb.i.h(arg1, o2);
                    block = 1; continue;
                case 48:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    if (o1 != null) { block = 50; continue; }
                case 49:
                    block = 51; continue;
                case 50:
                    o2 = o1;
                case 51:
                    api.io.sentry.rrweb.i.o(arg1, o2);
                    block = 1; continue;
                case 52:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 54; continue; }
                case 53:
                    block = 55; continue;
                case 54:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 55:
                    api.io.sentry.rrweb.i.s(arg1, i3);
                    block = 1; continue;
                case 56:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 58; continue; }
                case 57:
                    block = 59; continue;
                case 58:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 59:
                    api.io.sentry.rrweb.i.q(arg1, i3);
                    block = 1; continue;
                case 60:
                    o1 = ((api.io.sentry.M0) arg2).F();
                    if (o1 != null) { block = 62; continue; }
                case 61:
                    l1 = 0L;
                    block = 63; continue;
                case 62:
                    l1 = ((api.java.lang.Long) o1).longValue();
                case 63:
                    api.io.sentry.rrweb.i.l(arg1, l1);
                    block = 1; continue;
                case 64:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 66; continue; }
                case 65:
                    block = 67; continue;
                case 66:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 67:
                    api.io.sentry.rrweb.i.j(arg1, i3);
                    block = 1; continue;
                case 68:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 70; continue; }
                case 69:
                    block = 71; continue;
                case 70:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 71:
                    api.io.sentry.rrweb.i.k(arg1, i3);
                    block = 1; continue;
                case 72:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 74; continue; }
                case 73:
                    block = 75; continue;
                case 74:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 75:
                    api.io.sentry.rrweb.i.r(arg1, i3);
                    block = 1; continue;
                case 76:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    if (o1 != null) { block = 78; continue; }
                case 77:
                    block = 79; continue;
                case 78:
                    o2 = o1;
                case 79:
                    api.io.sentry.rrweb.i.n(arg1, o2);
                    block = 1; continue;
                case 80:
                    o1 = ((api.io.sentry.M0) arg2).z();
                    if (o1 != null) { block = 82; continue; }
                case 81:
                    block = 83; continue;
                case 82:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 83:
                    api.io.sentry.rrweb.i.p(arg1, i3);
                    block = 1; continue;
                case 84:
                    i1 = ((api.io.sentry.M0) arg2).e0();
                    api.io.sentry.rrweb.i.i(arg1, i1);
                    block = 1; continue;
                case 85:
                    l1 = ((api.io.sentry.M0) arg2).B0();
                    api.io.sentry.rrweb.i.m(arg1, l1);
                    block = 1; continue;
                case 86:
                    ((api.io.sentry.rrweb.i) arg1).B(o0);
                    ((api.io.sentry.M0) arg2).k();
                    return;
            }
        }
    }
}
