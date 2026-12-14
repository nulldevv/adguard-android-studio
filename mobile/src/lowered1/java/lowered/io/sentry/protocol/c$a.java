package lowered.io.sentry.protocol;

/** io.sentry.protocol.c$a */
public final class c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.c$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/c; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.c.$allocate();
                    ((api.io.sentry.protocol.c) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                case 1:
                    o1 = ((api.io.sentry.M0) arg1).peek();
                    o2 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o1 != o2) { block = 39; continue; }
                case 2:
                    o1 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = -1;
                    switch (i2) {
                        case -1335157162: block = 25; continue;
                        case -340323263: block = 22; continue;
                        case 3556: block = 19; continue;
                        case 96801: block = 16; continue;
                        case 102572: block = 13; continue;
                        case 110620997: block = 10; continue;
                        case 150940456: block = 7; continue;
                        case 1550962648: block = 4; continue;
                    }
                case 3:
                    block = 28; continue;
                case 4:
                    o2 = "runtime";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 28; continue;
                case 6:
                    i3 = 7;
                    block = 28; continue;
                case 7:
                    o2 = "browser";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 28; continue;
                case 9:
                    i3 = 6;
                    block = 28; continue;
                case 10:
                    o2 = "trace";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 28; continue;
                case 12:
                    i3 = 5;
                    block = 28; continue;
                case 13:
                    o2 = "gpu";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 28; continue;
                case 15:
                    i3 = 4;
                    block = 28; continue;
                case 16:
                    o2 = "app";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 28; continue;
                case 18:
                    i3 = 3;
                    block = 28; continue;
                case 19:
                    o2 = "os";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    i3 = 2;
                    block = 28; continue;
                case 22:
                    o2 = "response";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    i3 = 1;
                    block = 28; continue;
                case 25:
                    o2 = "device";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i3 = 0;
                    o3 = null;
                case 28:
                    switch (i3) {
                        case 0: block = 38; continue;
                        case 1: block = 37; continue;
                        case 2: block = 36; continue;
                        case 3: block = 35; continue;
                        case 4: block = 34; continue;
                        case 5: block = 33; continue;
                        case 6: block = 32; continue;
                        case 7: block = 31; continue;
                    }
                case 29:
                    o2 = ((api.io.sentry.M0) arg1).y0();
                    if (o2 == null) { block = 1; continue; }
                case 30:
                    ((api.java.util.AbstractMap) o0).put(o1, o2);
                    block = 1; continue;
                case 31:
                    o1 = api.io.sentry.protocol.t$a.$allocate();
                    ((api.io.sentry.protocol.t$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.t$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).l(o1);
                    block = 1; continue;
                case 32:
                    o1 = api.io.sentry.protocol.b$a.$allocate();
                    ((api.io.sentry.protocol.b$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.b$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).g(o1);
                    block = 1; continue;
                case 33:
                    o1 = api.io.sentry.L2$a.$allocate();
                    ((api.io.sentry.L2$a) o1).$init();
                    o1 = ((api.io.sentry.L2$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).m(o1);
                    block = 1; continue;
                case 34:
                    o1 = api.io.sentry.protocol.g$a.$allocate();
                    ((api.io.sentry.protocol.g$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.g$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).i(o1);
                    block = 1; continue;
                case 35:
                    o1 = api.io.sentry.protocol.a$a.$allocate();
                    ((api.io.sentry.protocol.a$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.a$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).f(o1);
                    block = 1; continue;
                case 36:
                    o1 = api.io.sentry.protocol.l$a.$allocate();
                    ((api.io.sentry.protocol.l$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.l$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).j(o1);
                    block = 1; continue;
                case 37:
                    o1 = api.io.sentry.protocol.n$a.$allocate();
                    ((api.io.sentry.protocol.n$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.n$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).k(o1);
                    block = 1; continue;
                case 38:
                    o1 = api.io.sentry.protocol.e$a.$allocate();
                    ((api.io.sentry.protocol.e$a) o1).$init();
                    o1 = ((api.io.sentry.protocol.e$a) o1).b(arg1, arg2);
                    ((api.io.sentry.protocol.c) o0).h(o1);
                    block = 1; continue;
                case 39:
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
