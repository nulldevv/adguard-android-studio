package lowered.io.sentry.protocol;

/** io.sentry.protocol.v$a */
public final class v$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.v$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/v; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.v.$allocate();
                    ((api.io.sentry.protocol.v) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 76; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -1443345323: block = 52; continue;
                        case -1184392185: block = 49; continue;
                        case -1113875953: block = 46; continue;
                        case -1102671691: block = 43; continue;
                        case -1068784020: block = 40; continue;
                        case -1052618729: block = 37; continue;
                        case -887523944: block = 34; continue;
                        case -807062458: block = 31; continue;
                        case -734768633: block = 28; continue;
                        case -330260936: block = 25; continue;
                        case 3327275: block = 22; continue;
                        case 94842689: block = 19; continue;
                        case 410194178: block = 16; continue;
                        case 1116694660: block = 13; continue;
                        case 1380938712: block = 10; continue;
                        case 1713445842: block = 7; continue;
                        case 1874684019: block = 4; continue;
                    }
                case 3:
                    block = 55; continue;
                case 4:
                    o3 = "platform";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 55; continue;
                case 6:
                    i4 = 16;
                    block = 55; continue;
                case 7:
                    o3 = "abs_path";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 55; continue;
                case 9:
                    i4 = 15;
                    block = 55; continue;
                case 10:
                    o3 = "function";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 55; continue;
                case 12:
                    i4 = 14;
                    block = 55; continue;
                case 13:
                    o3 = "context_line";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 55; continue;
                case 15:
                    i4 = 13;
                    block = 55; continue;
                case 16:
                    o3 = "instruction_addr";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 55; continue;
                case 18:
                    i4 = 12;
                    block = 55; continue;
                case 19:
                    o3 = "colno";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 55; continue;
                case 21:
                    i4 = 11;
                    block = 55; continue;
                case 22:
                    o3 = "lock";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 55; continue;
                case 24:
                    i4 = 10;
                    block = 55; continue;
                case 25:
                    o3 = "symbol_addr";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 55; continue;
                case 27:
                    i4 = 9;
                    block = 55; continue;
                case 28:
                    o3 = "filename";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 55; continue;
                case 30:
                    i4 = 8;
                    block = 55; continue;
                case 31:
                    o3 = "package";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 55; continue;
                case 33:
                    i4 = 7;
                    block = 55; continue;
                case 34:
                    o3 = "symbol";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 55; continue;
                case 36:
                    i4 = 6;
                    block = 55; continue;
                case 37:
                    o3 = "native";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 39; continue; }
                case 38:
                    block = 55; continue;
                case 39:
                    i4 = 5;
                    block = 55; continue;
                case 40:
                    o3 = "module";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    block = 55; continue;
                case 42:
                    i4 = 4;
                    block = 55; continue;
                case 43:
                    o3 = "lineno";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 45; continue; }
                case 44:
                    block = 55; continue;
                case 45:
                    i4 = 3;
                    block = 55; continue;
                case 46:
                    o3 = "raw_function";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 48; continue; }
                case 47:
                    block = 55; continue;
                case 48:
                    i4 = 2;
                    block = 55; continue;
                case 49:
                    o3 = "in_app";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 51; continue; }
                case 50:
                    block = 55; continue;
                case 51:
                    i4 = 1;
                    block = 55; continue;
                case 52:
                    o3 = "image_addr";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 54; continue; }
                case 53:
                    block = 55; continue;
                case 54:
                    i4 = 0;
                    o4 = null;
                case 55:
                    switch (i4) {
                        case 0: block = 75; continue;
                        case 1: block = 74; continue;
                        case 2: block = 73; continue;
                        case 3: block = 72; continue;
                        case 4: block = 71; continue;
                        case 5: block = 70; continue;
                        case 6: block = 69; continue;
                        case 7: block = 68; continue;
                        case 8: block = 67; continue;
                        case 9: block = 66; continue;
                        case 10: block = 65; continue;
                        case 11: block = 64; continue;
                        case 12: block = 63; continue;
                        case 13: block = 62; continue;
                        case 14: block = 61; continue;
                        case 15: block = 60; continue;
                        case 16: block = 59; continue;
                    }
                case 56:
                    if (o1 != null) { block = 58; continue; }
                case 57:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 58:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 59:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.b(o0, o2);
                    block = 1; continue;
                case 60:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.m(o0, o2);
                    block = 1; continue;
                case 61:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.c(o0, o2);
                    block = 1; continue;
                case 62:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.n(o0, o2);
                    block = 1; continue;
                case 63:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.f(o0, o2);
                    block = 1; continue;
                case 64:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.v.l(o0, o2);
                    block = 1; continue;
                case 65:
                    o2 = api.io.sentry.i2$a.$allocate();
                    ((api.io.sentry.i2$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.i2.class);
                    api.io.sentry.protocol.v.i(o0, o2);
                    block = 1; continue;
                case 66:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.e(o0, o2);
                    block = 1; continue;
                case 67:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.a(o0, o2);
                    block = 1; continue;
                case 68:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.p(o0, o2);
                    block = 1; continue;
                case 69:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.h(o0, o2);
                    block = 1; continue;
                case 70:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    api.io.sentry.protocol.v.q(o0, o2);
                    block = 1; continue;
                case 71:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.j(o0, o2);
                    block = 1; continue;
                case 72:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.v.k(o0, o2);
                    block = 1; continue;
                case 73:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.g(o0, o2);
                    block = 1; continue;
                case 74:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    api.io.sentry.protocol.v.o(o0, o2);
                    block = 1; continue;
                case 75:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.v.d(o0, o2);
                    block = 1; continue;
                case 76:
                    ((api.io.sentry.protocol.v) o0).B(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
