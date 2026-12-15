package lowered.io.sentry;

/** ProfilingTraceData.java (io.sentry.V0$b) */
public final class ProfilingTraceData$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.ProfilingTraceData$b) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/V0; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.ProfilingTraceData.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.ProfilingTraceData) o0).$init(o1);
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o2 != o3) { block = 138; continue; }
                case 2:
                    o2 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -2133529830: block = 79; continue;
                        case -1981468849: block = 76; continue;
                        case -1430655860: block = 73; continue;
                        case -1172160413: block = 70; continue;
                        case -1102636175: block = 67; continue;
                        case -716656436: block = 64; continue;
                        case -591076352: block = 61; continue;
                        case -512511455: block = 58; continue;
                        case -478065584: block = 55; continue;
                        case -362243017: block = 52; continue;
                        case -332426004: block = 49; continue;
                        case -212264198: block = 46; continue;
                        case -102985484: block = 43; continue;
                        case -102670958: block = 40; continue;
                        case -85904877: block = 37; continue;
                        case 55126294: block = 34; continue;
                        case 508853068: block = 31; continue;
                        case 796476189: block = 28; continue;
                        case 839674195: block = 25; continue;
                        case 1010584092: block = 22; continue;
                        case 1052553990: block = 19; continue;
                        case 1163928186: block = 16; continue;
                        case 1270300245: block = 13; continue;
                        case 1874684019: block = 10; continue;
                        case 1953158756: block = 7; continue;
                        case 1954122069: block = 4; continue;
                    }
                case 3:
                    block = 82; continue;
                case 4:
                    o3 = "transactions";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 82; continue;
                case 6:
                    i4 = 25;
                    block = 82; continue;
                case 7:
                    o3 = "sampled_profile";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 82; continue;
                case 9:
                    i4 = 24;
                    block = 82; continue;
                case 10:
                    o3 = "platform";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 82; continue;
                case 12:
                    i4 = 23;
                    block = 82; continue;
                case 13:
                    o3 = "trace_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 82; continue;
                case 15:
                    i4 = 22;
                    block = 82; continue;
                case 16:
                    o3 = "truncation_reason";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 82; continue;
                case 18:
                    i4 = 21;
                    block = 82; continue;
                case 19:
                    o3 = "device_os_version";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 82; continue;
                case 21:
                    i4 = 20;
                    block = 82; continue;
                case 22:
                    o3 = "transaction_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 82; continue;
                case 24:
                    i4 = 19;
                    block = 82; continue;
                case 25:
                    o3 = "architecture";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 82; continue;
                case 27:
                    i4 = 18;
                    block = 82; continue;
                case 28:
                    o3 = "device_os_name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 82; continue;
                case 30:
                    i4 = 17;
                    block = 82; continue;
                case 31:
                    o3 = "transaction_name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 82; continue;
                case 33:
                    i4 = 16;
                    block = 82; continue;
                case 34:
                    o3 = "timestamp";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 82; continue;
                case 36:
                    i4 = 15;
                    block = 82; continue;
                case 37:
                    o3 = "environment";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 39; continue; }
                case 38:
                    block = 82; continue;
                case 39:
                    i4 = 14;
                    block = 82; continue;
                case 40:
                    o3 = "version_name";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    block = 82; continue;
                case 42:
                    i4 = 13;
                    block = 82; continue;
                case 43:
                    o3 = "version_code";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 45; continue; }
                case 44:
                    block = 82; continue;
                case 45:
                    i4 = 12;
                    block = 82; continue;
                case 46:
                    o3 = "device_cpu_frequencies";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 48; continue; }
                case 47:
                    block = 82; continue;
                case 48:
                    i4 = 11;
                    block = 82; continue;
                case 49:
                    o3 = "device_physical_memory_bytes";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 51; continue; }
                case 50:
                    block = 82; continue;
                case 51:
                    i4 = 10;
                    block = 82; continue;
                case 52:
                    o3 = "measurements";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 54; continue; }
                case 53:
                    block = 82; continue;
                case 54:
                    i4 = 9;
                    block = 82; continue;
                case 55:
                    o3 = "duration_ns";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 57; continue; }
                case 56:
                    block = 82; continue;
                case 57:
                    i4 = 8;
                    block = 82; continue;
                case 58:
                    o3 = "device_is_emulator";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 60; continue; }
                case 59:
                    block = 82; continue;
                case 60:
                    i4 = 7;
                    block = 82; continue;
                case 61:
                    o3 = "device_model";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 63; continue; }
                case 62:
                    block = 82; continue;
                case 63:
                    i4 = 6;
                    block = 82; continue;
                case 64:
                    o3 = "device_os_build_number";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 66; continue; }
                case 65:
                    block = 82; continue;
                case 66:
                    i4 = 5;
                    block = 82; continue;
                case 67:
                    o3 = "profile_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 69; continue; }
                case 68:
                    block = 82; continue;
                case 69:
                    i4 = 4;
                    block = 82; continue;
                case 70:
                    o3 = "device_locale";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 72; continue; }
                case 71:
                    block = 82; continue;
                case 72:
                    i4 = 3;
                    block = 82; continue;
                case 73:
                    o3 = "build_id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 75; continue; }
                case 74:
                    block = 82; continue;
                case 75:
                    i4 = 2;
                    block = 82; continue;
                case 76:
                    o3 = "android_api_level";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 78; continue; }
                case 77:
                    block = 82; continue;
                case 78:
                    i4 = 1;
                    block = 82; continue;
                case 79:
                    o3 = "device_manufacturer";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 81; continue; }
                case 80:
                    block = 82; continue;
                case 81:
                    i4 = 0;
                    o4 = null;
                case 82:
                    switch (i4) {
                        case 0: block = 136; continue;
                        case 1: block = 134; continue;
                        case 2: block = 132; continue;
                        case 3: block = 130; continue;
                        case 4: block = 128; continue;
                        case 5: block = 126; continue;
                        case 6: block = 124; continue;
                        case 7: block = 122; continue;
                        case 8: block = 120; continue;
                        case 9: block = 118; continue;
                        case 10: block = 116; continue;
                        case 11: block = 114; continue;
                        case 12: block = 112; continue;
                        case 13: block = 110; continue;
                        case 14: block = 108; continue;
                        case 15: block = 106; continue;
                        case 16: block = 104; continue;
                        case 17: block = 102; continue;
                        case 18: block = 100; continue;
                        case 19: block = 98; continue;
                        case 20: block = 96; continue;
                        case 21: block = 94; continue;
                        case 22: block = 92; continue;
                        case 23: block = 90; continue;
                        case 24: block = 88; continue;
                        case 25: block = 86; continue;
                    }
                case 83:
                    if (o1 != null) { block = 85; continue; }
                case 84:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 85:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 86:
                    o2 = api.io.sentry.ProfilingTransactionData$a.$allocate();
                    ((api.io.sentry.ProfilingTransactionData$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 87:
                    o3 = api.io.sentry.ProfilingTraceData.k(o0);
                    ((api.java.util.List) o3).addAll(o2);
                    block = 1; continue;
                case 88:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 89:
                    api.io.sentry.ProfilingTraceData.t(o0, o2);
                    block = 1; continue;
                case 90:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 91:
                    api.io.sentry.ProfilingTraceData.e(o0, o2);
                    block = 1; continue;
                case 92:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 93:
                    api.io.sentry.ProfilingTraceData.m(o0, o2);
                    block = 1; continue;
                case 94:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 95:
                    api.io.sentry.ProfilingTraceData.q(o0, o2);
                    block = 1; continue;
                case 96:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 97:
                    api.io.sentry.ProfilingTraceData.y(o0, o2);
                    block = 1; continue;
                case 98:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 99:
                    api.io.sentry.ProfilingTraceData.l(o0, o2);
                    block = 1; continue;
                case 100:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 101:
                    api.io.sentry.ProfilingTraceData.A(o0, o2);
                    block = 1; continue;
                case 102:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 103:
                    api.io.sentry.ProfilingTraceData.x(o0, o2);
                    block = 1; continue;
                case 104:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 105:
                    api.io.sentry.ProfilingTraceData.g(o0, o2);
                    block = 1; continue;
                case 106:
                    o2 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    if (o2 == null) { block = 1; continue; }
                case 107:
                    api.io.sentry.ProfilingTraceData.s(o0, o2);
                    block = 1; continue;
                case 108:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 109:
                    api.io.sentry.ProfilingTraceData.p(o0, o2);
                    block = 1; continue;
                case 110:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 111:
                    api.io.sentry.ProfilingTraceData.j(o0, o2);
                    block = 1; continue;
                case 112:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 113:
                    api.io.sentry.ProfilingTraceData.i(o0, o2);
                    block = 1; continue;
                case 114:
                    o2 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 1; continue; }
                case 115:
                    api.io.sentry.ProfilingTraceData.b(o0, o2);
                    block = 1; continue;
                case 116:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 117:
                    api.io.sentry.ProfilingTraceData.d(o0, o2);
                    block = 1; continue;
                case 118:
                    o2 = api.io.sentry.profilemeasurements.ProfileMeasurement$a.$allocate();
                    ((api.io.sentry.profilemeasurements.ProfileMeasurement$a) o2).$init();
                    o2 = ((api.io.sentry.ObjectReader) arg1).S(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 119:
                    o3 = api.io.sentry.ProfilingTraceData.r(o0);
                    ((api.java.util.Map) o3).putAll(o2);
                    block = 1; continue;
                case 120:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 121:
                    api.io.sentry.ProfilingTraceData.h(o0, o2);
                    block = 1; continue;
                case 122:
                    o2 = ((api.io.sentry.ObjectReader) arg1).h0();
                    if (o2 == null) { block = 1; continue; }
                case 123:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    api.io.sentry.ProfilingTraceData.z(o0, i2);
                    block = 1; continue;
                case 124:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 125:
                    api.io.sentry.ProfilingTraceData.v(o0, o2);
                    block = 1; continue;
                case 126:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 127:
                    api.io.sentry.ProfilingTraceData.w(o0, o2);
                    block = 1; continue;
                case 128:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 129:
                    api.io.sentry.ProfilingTraceData.o(o0, o2);
                    block = 1; continue;
                case 130:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 131:
                    api.io.sentry.ProfilingTraceData.n(o0, o2);
                    block = 1; continue;
                case 132:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 133:
                    api.io.sentry.ProfilingTraceData.f(o0, o2);
                    block = 1; continue;
                case 134:
                    o2 = ((api.io.sentry.ObjectReader) arg1).z();
                    if (o2 == null) { block = 1; continue; }
                case 135:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    api.io.sentry.ProfilingTraceData.c(o0, i2);
                    block = 1; continue;
                case 136:
                    o2 = ((api.io.sentry.ObjectReader) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 137:
                    api.io.sentry.ProfilingTraceData.u(o0, o2);
                    block = 1; continue;
                case 138:
                    ((api.io.sentry.ProfilingTraceData) o0).H(o1);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }
}
