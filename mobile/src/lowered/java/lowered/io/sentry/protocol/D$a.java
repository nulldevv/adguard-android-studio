package lowered.io.sentry.protocol;

/** io.sentry.protocol.D$a */
public final class D$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.D$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/D; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.D.$allocate();
                    ((api.io.sentry.protocol.D) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 52; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1784982718: block = 34; continue;
                        case -1618432855: block = 31; continue;
                        case -1221029593: block = 28; continue;
                        case 120: block = 25; continue;
                        case 121: block = 22; continue;
                        case 114586: block = 19; continue;
                        case 3575610: block = 16; continue;
                        case 92909918: block = 13; continue;
                        case 113126854: block = 10; continue;
                        case 1659526655: block = 7; continue;
                        case 1941332754: block = 4; continue;
                    }
                case 3:
                    block = 37; continue;
                case 4:
                    o3 = "visibility";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 37; continue;
                case 6:
                    i4 = 10;
                    block = 37; continue;
                case 7:
                    o3 = "children";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 37; continue;
                case 9:
                    i4 = 9;
                    block = 37; continue;
                case 10:
                    o3 = "width";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 37; continue;
                case 12:
                    i4 = 8;
                    block = 37; continue;
                case 13:
                    o3 = "alpha";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 37; continue;
                case 15:
                    i4 = 7;
                    block = 37; continue;
                case 16:
                    o3 = "type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 37; continue;
                case 18:
                    i4 = 6;
                    block = 37; continue;
                case 19:
                    o3 = "tag";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 37; continue;
                case 21:
                    i4 = 5;
                    block = 37; continue;
                case 22:
                    o3 = "y";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 37; continue;
                case 24:
                    i4 = 4;
                    block = 37; continue;
                case 25:
                    o3 = "x";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 37; continue;
                case 27:
                    i4 = 3;
                    block = 37; continue;
                case 28:
                    o3 = "height";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 37; continue;
                case 30:
                    i4 = 2;
                    block = 37; continue;
                case 31:
                    o3 = "identifier";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 37; continue;
                case 33:
                    i4 = 1;
                    block = 37; continue;
                case 34:
                    o3 = "rendering_system";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    i4 = 0;
                    o4 = null;
                case 37:
                    switch (i4) {
                        case 0: block = 51; continue;
                        case 1: block = 50; continue;
                        case 2: block = 49; continue;
                        case 3: block = 48; continue;
                        case 4: block = 47; continue;
                        case 5: block = 46; continue;
                        case 6: block = 45; continue;
                        case 7: block = 44; continue;
                        case 8: block = 43; continue;
                        case 9: block = 42; continue;
                        case 10: block = 41; continue;
                    }
                case 38:
                    if (o1 != null) { block = 40; continue; }
                case 39:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 40:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 41:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.D.j(o0, o2);
                    block = 1; continue;
                case 42:
                    o2 = ((api.io.sentry.M0) arg1).H0(arg2, self);
                    api.io.sentry.protocol.D.b(o0, o2);
                    block = 1; continue;
                case 43:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    api.io.sentry.protocol.D.f(o0, o2);
                    block = 1; continue;
                case 44:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    api.io.sentry.protocol.D.k(o0, o2);
                    block = 1; continue;
                case 45:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.D.c(o0, o2);
                    block = 1; continue;
                case 46:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.D.e(o0, o2);
                    block = 1; continue;
                case 47:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    api.io.sentry.protocol.D.i(o0, o2);
                    block = 1; continue;
                case 48:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    api.io.sentry.protocol.D.h(o0, o2);
                    block = 1; continue;
                case 49:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    api.io.sentry.protocol.D.g(o0, o2);
                    block = 1; continue;
                case 50:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.D.d(o0, o2);
                    block = 1; continue;
                case 51:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.D.a(o0, o2);
                    block = 1; continue;
                case 52:
                    ((api.io.sentry.M0) arg1).k();
                    ((api.io.sentry.protocol.D) o0).q(o1);
                    return o0;
            }
        }
    }
}
