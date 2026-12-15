package lowered.io.sentry.protocol;

/** Device.java (io.sentry.protocol.e$a) */
public final class Device$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.Device$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/e; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.protocol.Device.$allocate();
                    ((api.io.sentry.protocol.Device) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o2 != o3) { block = 146; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -2076227591: block = 103; continue;
                        case -2012489734: block = 100; continue;
                        case -1981332476: block = 97; continue;
                        case -1969347631: block = 94; continue;
                        case -1613589672: block = 91; continue;
                        case -1608004830: block = 88; continue;
                        case -1439500848: block = 85; continue;
                        case -1410521534: block = 82; continue;
                        case -1281860764: block = 79; continue;
                        case -1097462182: block = 76; continue;
                        case -1012222381: block = 73; continue;
                        case -877252910: block = 70; continue;
                        case -619038223: block = 67; continue;
                        case -568274923: block = 64; continue;
                        case -417046774: block = 61; continue;
                        case -136523212: block = 58; continue;
                        case 3355: block = 55; continue;
                        case 3373707: block = 52; continue;
                        case 59142220: block = 49; continue;
                        case 93076189: block = 46; continue;
                        case 93997959: block = 43; continue;
                        case 104069929: block = 40; continue;
                        case 115746789: block = 37; continue;
                        case 244497903: block = 34; continue;
                        case 731866107: block = 31; continue;
                        case 817830969: block = 28; continue;
                        case 823882553: block = 25; continue;
                        case 897428293: block = 22; continue;
                        case 1331465768: block = 19; continue;
                        case 1418777727: block = 16; continue;
                        case 1436115569: block = 13; continue;
                        case 1450613660: block = 10; continue;
                        case 1524159400: block = 7; continue;
                        case 1556284978: block = 4; continue;
                    }
                case 3:
                    block = 106; continue;
                case 4:
                    o3 = "screen_height_pixels";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 106; continue;
                case 6:
                    i4 = 33;
                    block = 106; continue;
                case 7:
                    o3 = "free_storage";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 106; continue;
                case 9:
                    i4 = 32;
                    block = 106; continue;
                case 10:
                    o3 = "external_free_storage";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 106; continue;
                case 12:
                    i4 = 31;
                    block = 106; continue;
                case 13:
                    o3 = "charging";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 106; continue;
                case 15:
                    i4 = 30;
                    block = 106; continue;
                case 16:
                    o3 = "memory_size";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 106; continue;
                case 18:
                    i4 = 29;
                    block = 106; continue;
                case 19:
                    o3 = "usable_memory";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 106; continue;
                case 21:
                    i4 = 28;
                    block = 106; continue;
                case 22:
                    o3 = "storage_size";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 106; continue;
                case 24:
                    i4 = 27;
                    block = 106; continue;
                case 25:
                    o3 = "external_storage_size";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 106; continue;
                case 27:
                    i4 = 26;
                    block = 106; continue;
                case 28:
                    o3 = "screen_width_pixels";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 106; continue;
                case 30:
                    i4 = 25;
                    block = 106; continue;
                case 31:
                    o3 = "connection_type";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 106; continue;
                case 33:
                    i4 = 24;
                    block = 106; continue;
                case 34:
                    o3 = "processor_frequency";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 106; continue;
                case 36:
                    i4 = 23;
                    block = 106; continue;
                case 37:
                    o3 = "cpu_description";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 39; continue; }
                case 38:
                    block = 106; continue;
                case 39:
                    i4 = 22;
                    block = 106; continue;
                case 40:
                    o3 = "model";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    block = 106; continue;
                case 42:
                    i4 = 21;
                    block = 106; continue;
                case 43:
                    o3 = "brand";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 45; continue; }
                case 44:
                    block = 106; continue;
                case 45:
                    i4 = 20;
                    block = 106; continue;
                case 46:
                    o3 = "archs";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 48; continue; }
                case 47:
                    block = 106; continue;
                case 48:
                    i4 = 19;
                    block = 106; continue;
                case 49:
                    o3 = "low_memory";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 51; continue; }
                case 50:
                    block = 106; continue;
                case 51:
                    i4 = 18;
                    block = 106; continue;
                case 52:
                    o3 = "name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 54; continue; }
                case 53:
                    block = 106; continue;
                case 54:
                    i4 = 17;
                    block = 106; continue;
                case 55:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 57; continue; }
                case 56:
                    block = 106; continue;
                case 57:
                    i4 = 16;
                    block = 106; continue;
                case 58:
                    o3 = "free_memory";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 60; continue; }
                case 59:
                    block = 106; continue;
                case 60:
                    i4 = 15;
                    block = 106; continue;
                case 61:
                    o3 = "screen_dpi";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 63; continue; }
                case 62:
                    block = 106; continue;
                case 63:
                    i4 = 14;
                    block = 106; continue;
                case 64:
                    o3 = "screen_density";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 66; continue; }
                case 65:
                    block = 106; continue;
                case 66:
                    i4 = 13;
                    block = 106; continue;
                case 67:
                    o3 = "model_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 69; continue; }
                case 68:
                    block = 106; continue;
                case 69:
                    i4 = 12;
                    block = 106; continue;
                case 70:
                    o3 = "battery_level";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 72; continue; }
                case 71:
                    block = 106; continue;
                case 72:
                    i4 = 11;
                    block = 106; continue;
                case 73:
                    o3 = "online";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 75; continue; }
                case 74:
                    block = 106; continue;
                case 75:
                    i4 = 10;
                    block = 106; continue;
                case 76:
                    o3 = "locale";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 78; continue; }
                case 77:
                    block = 106; continue;
                case 78:
                    i4 = 9;
                    block = 106; continue;
                case 79:
                    o3 = "family";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 81; continue; }
                case 80:
                    block = 106; continue;
                case 81:
                    i4 = 8;
                    block = 106; continue;
                case 82:
                    o3 = "battery_temperature";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 84; continue; }
                case 83:
                    block = 106; continue;
                case 84:
                    i4 = 7;
                    block = 106; continue;
                case 85:
                    o3 = "orientation";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 87; continue; }
                case 86:
                    block = 106; continue;
                case 87:
                    i4 = 6;
                    block = 106; continue;
                case 88:
                    o3 = "processor_count";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 90; continue; }
                case 89:
                    block = 106; continue;
                case 90:
                    i4 = 5;
                    block = 106; continue;
                case 91:
                    o3 = "language";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 93; continue; }
                case 92:
                    block = 106; continue;
                case 93:
                    i4 = 4;
                    block = 106; continue;
                case 94:
                    o3 = "manufacturer";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 96; continue; }
                case 95:
                    block = 106; continue;
                case 96:
                    i4 = 3;
                    block = 106; continue;
                case 97:
                    o3 = "simulator";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 99; continue; }
                case 98:
                    block = 106; continue;
                case 99:
                    i4 = 2;
                    block = 106; continue;
                case 100:
                    o3 = "boot_time";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 102; continue; }
                case 101:
                    block = 106; continue;
                case 102:
                    i4 = 1;
                    block = 106; continue;
                case 103:
                    o3 = "timezone";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 105; continue; }
                case 104:
                    block = 106; continue;
                case 105:
                    i4 = 0;
                    o4 = null;
                case 106:
                    switch (i4) {
                        case 0: block = 145; continue;
                        case 1: block = 143; continue;
                        case 2: block = 142; continue;
                        case 3: block = 141; continue;
                        case 4: block = 140; continue;
                        case 5: block = 139; continue;
                        case 6: block = 138; continue;
                        case 7: block = 137; continue;
                        case 8: block = 136; continue;
                        case 9: block = 135; continue;
                        case 10: block = 134; continue;
                        case 11: block = 133; continue;
                        case 12: block = 132; continue;
                        case 13: block = 131; continue;
                        case 14: block = 130; continue;
                        case 15: block = 129; continue;
                        case 16: block = 128; continue;
                        case 17: block = 127; continue;
                        case 18: block = 126; continue;
                        case 19: block = 124; continue;
                        case 20: block = 123; continue;
                        case 21: block = 122; continue;
                        case 22: block = 121; continue;
                        case 23: block = 120; continue;
                        case 24: block = 119; continue;
                        case 25: block = 118; continue;
                        case 26: block = 117; continue;
                        case 27: block = 116; continue;
                        case 28: block = 115; continue;
                        case 29: block = 114; continue;
                        case 30: block = 113; continue;
                        case 31: block = 112; continue;
                        case 32: block = 111; continue;
                        case 33: block = 110; continue;
                    }
                case 107:
                    if (o1 != null) { block = 109; continue; }
                case 108:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 109:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 110:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    api.io.sentry.protocol.Device.o(o0, o2);
                    block = 1; continue;
                case 111:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.j(o0, o2);
                    block = 1; continue;
                case 112:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.l(o0, o2);
                    block = 1; continue;
                case 113:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.Device.G(o0, o2);
                    block = 1; continue;
                case 114:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.e(o0, o2);
                    block = 1; continue;
                case 115:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.g(o0, o2);
                    block = 1; continue;
                case 116:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.i(o0, o2);
                    block = 1; continue;
                case 117:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.k(o0, o2);
                    block = 1; continue;
                case 118:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    api.io.sentry.protocol.Device.m(o0, o2);
                    block = 1; continue;
                case 119:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.v(o0, o2);
                    block = 1; continue;
                case 120:
                    o2 = ((api.io.sentry.ObjectReader) arg1).Y();
                    api.io.sentry.protocol.Device.A(o0, o2);
                    block = 1; continue;
                case 121:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.B(o0, o2);
                    block = 1; continue;
                case 122:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.C(o0, o2);
                    block = 1; continue;
                case 123:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.n(o0, o2);
                    block = 1; continue;
                case 124:
                    o2 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 1; continue; }
                case 125:
                    i3 = ((api.java.util.List) o2).size();
                    o3 = new api.java.lang.String[i3];
                    ((api.java.util.List) o2).toArray(o3);
                    api.io.sentry.protocol.Device.E(o0, o3);
                    block = 1; continue;
                case 126:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.Device.h(o0, o2);
                    block = 1; continue;
                case 127:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.a(o0, o2);
                    block = 1; continue;
                case 128:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.t(o0, o2);
                    block = 1; continue;
                case 129:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    api.io.sentry.protocol.Device.f(o0, o2);
                    block = 1; continue;
                case 130:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    api.io.sentry.protocol.Device.q(o0, o2);
                    block = 1; continue;
                case 131:
                    o2 = ((api.io.sentry.ObjectReader) arg1).o0();
                    api.io.sentry.protocol.Device.p(o0, o2);
                    block = 1; continue;
                case 132:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.D(o0, o2);
                    block = 1; continue;
                case 133:
                    o2 = ((api.io.sentry.ObjectReader) arg1).o0();
                    api.io.sentry.protocol.Device.F(o0, o2);
                    block = 1; continue;
                case 134:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.Device.H(o0, o2);
                    block = 1; continue;
                case 135:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.x(o0, o2);
                    block = 1; continue;
                case 136:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.y(o0, o2);
                    block = 1; continue;
                case 137:
                    o2 = ((api.io.sentry.ObjectReader) arg1).o0();
                    api.io.sentry.protocol.Device.w(o0, o2);
                    block = 1; continue;
                case 138:
                    o2 = api.io.sentry.protocol.Device$b$a.$allocate();
                    ((api.io.sentry.protocol.Device$b$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.Device$b.class);
                    api.io.sentry.protocol.Device.b(o0, o2);
                    block = 1; continue;
                case 139:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    api.io.sentry.protocol.Device.z(o0, o2);
                    block = 1; continue;
                case 140:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.u(o0, o2);
                    block = 1; continue;
                case 141:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    api.io.sentry.protocol.Device.c(o0, o2);
                    block = 1; continue;
                case 142:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    api.io.sentry.protocol.Device.d(o0, o2);
                    block = 1; continue;
                case 143:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.STRING;
                    if (o2 != o3) { block = 1; continue; }
                case 144:
                    o2 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    api.io.sentry.protocol.Device.r(o0, o2);
                    block = 1; continue;
                case 145:
                    o2 = ((api.io.sentry.ObjectReader) arg1).L(arg2);
                    api.io.sentry.protocol.Device.s(o0, o2);
                    block = 1; continue;
                case 146:
                    ((api.io.sentry.protocol.Device) o0).s0(o1);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }
}
