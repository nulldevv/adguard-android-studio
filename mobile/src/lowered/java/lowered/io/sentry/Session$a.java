package lowered.io.sentry;

/** Session.java (io.sentry.F2$a) */
public final class Session$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Exception; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Missing required field \"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        o1 = api.io.sentry.SentryLevel.ERROR;
        ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
        return o0;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.Session$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/F2; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o25 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                case 1:
                    o2 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o18 = o15;
                    o15 = "release";
                    o19 = o14;
                    o14 = "status";
                    o20 = o13;
                    o13 = "errors";
                    o21 = o12;
                    o12 = "started";
                    if (o2 != o0) { block = 83; continue; }
                case 2:
                    o0 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o0).$hashCode();
                    i2 = ((api.java.lang.String) o0).$hashCode();
                    i22 = 3;
                    i23 = 2;
                    i24 = 1;
                    i25 = 0;
                    o25 = null;
                    i26 = -1;
                    switch (i2) {
                        case -1992012396: block = 34; continue;
                        case -1897185151: block = 31; continue;
                        case -1294635157: block = 28; continue;
                        case -892481550: block = 25; continue;
                        case 99455: block = 22; continue;
                        case 113759: block = 19; continue;
                        case 113870: block = 16; continue;
                        case 3237136: block = 13; continue;
                        case 55126294: block = 10; continue;
                        case 93152418: block = 7; continue;
                        case 213717026: block = 4; continue;
                    }
                case 3:
                    i2 = i26;
                    block = 37; continue;
                case 4:
                    o2 = "abnormal_mechanism";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    i2 = 10;
                    block = 37; continue;
                case 7:
                    o2 = "attrs";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    i2 = 9;
                    block = 37; continue;
                case 10:
                    o2 = "timestamp";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 3; continue;
                case 12:
                    i2 = 8;
                    block = 37; continue;
                case 13:
                    o2 = "init";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 3; continue;
                case 15:
                    i2 = 7;
                    block = 37; continue;
                case 16:
                    o2 = "sid";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 3; continue;
                case 18:
                    i2 = 6;
                    block = 37; continue;
                case 19:
                    o2 = "seq";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    block = 3; continue;
                case 21:
                    i2 = 5;
                    block = 37; continue;
                case 22:
                    o2 = "did";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 24; continue; }
                case 23:
                    block = 3; continue;
                case 24:
                    i2 = 4;
                    block = 37; continue;
                case 25:
                    i2 = ((api.java.lang.String) o0).$equals(o14);
                    if (i2 != 0) { block = 27; continue; }
                case 26:
                    block = 3; continue;
                case 27:
                    i2 = i22;
                    block = 37; continue;
                case 28:
                    i2 = ((api.java.lang.String) o0).$equals(o13);
                    if (i2 != 0) { block = 30; continue; }
                case 29:
                    block = 3; continue;
                case 30:
                    i2 = i23;
                    block = 37; continue;
                case 31:
                    i2 = ((api.java.lang.String) o0).$equals(o12);
                    if (i2 != 0) { block = 33; continue; }
                case 32:
                    block = 3; continue;
                case 33:
                    i2 = i24;
                    block = 37; continue;
                case 34:
                    o2 = "duration";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 != 0) { block = 36; continue; }
                case 35:
                    block = 3; continue;
                case 36:
                    i2 = i25;
                case 37:
                    switch (i2) {
                        case 0: block = 81; continue;
                        case 1: block = 80; continue;
                        case 2: block = 79; continue;
                        case 3: block = 77; continue;
                        case 4: block = 76; continue;
                        case 5: block = 75; continue;
                        case 6: block = 69; continue;
                        case 7: block = 68; continue;
                        case 8: block = 67; continue;
                        case 9: block = 44; continue;
                        case 10: block = 43; continue;
                    }
                case 38:
                    if (o7 != null) { block = 40; continue; }
                case 39:
                    o7 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o7).$init();
                case 40:
                    o2 = arg1;
                    ((api.io.sentry.ObjectReader) o2).T(o1, o7, o0);
                case 41:
                    o15 = o18;
                    o14 = o19;
                    o13 = o20;
                case 42:
                    o12 = o21;
                    block = 82; continue;
                case 43:
                    o2 = arg1;
                    o17 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 41; continue;
                case 44:
                    o2 = arg1;
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o14 = o19;
                    o13 = o20;
                case 45:
                    o0 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o12 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o0 != o12) { block = 66; continue; }
                case 46:
                    o0 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o0).$hashCode();
                    i12 = ((api.java.lang.String) o0).$hashCode();
                    switch (i12) {
                        case -85904877: block = 57; continue;
                        case 1090594823: block = 54; continue;
                        case 1480014044: block = 51; continue;
                        case 1917799825: block = 48; continue;
                    }
                case 47:
                    i0 = i26;
                    block = 60; continue;
                case 48:
                    o12 = "user_agent";
                    i0 = ((api.java.lang.String) o0).$equals(o12);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 47; continue;
                case 50:
                    i0 = i22;
                    block = 60; continue;
                case 51:
                    o12 = "ip_address";
                    i0 = ((api.java.lang.String) o0).$equals(o12);
                    if (i0 != 0) { block = 53; continue; }
                case 52:
                    block = 47; continue;
                case 53:
                    i0 = i23;
                    block = 60; continue;
                case 54:
                    i0 = ((api.java.lang.String) o0).$equals(o15);
                    if (i0 != 0) { block = 56; continue; }
                case 55:
                    block = 47; continue;
                case 56:
                    i0 = i24;
                    block = 60; continue;
                case 57:
                    o12 = "environment";
                    i0 = ((api.java.lang.String) o0).$equals(o12);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    block = 47; continue;
                case 59:
                    i0 = i25;
                case 60:
                    switch (i0) {
                        case 0: block = 65; continue;
                        case 1: block = 64; continue;
                        case 2: block = 63; continue;
                        case 3: block = 62; continue;
                    }
                case 61:
                    ((api.io.sentry.ObjectReader) arg1).x();
                    block = 45; continue;
                case 62:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o14 = o0;
                    block = 45; continue;
                case 63:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o13 = o0;
                    block = 45; continue;
                case 64:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o16 = o0;
                    block = 45; continue;
                case 65:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o18 = o0;
                    block = 45; continue;
                case 66:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    o15 = o18;
                    block = 42; continue;
                case 67:
                    o2 = arg1;
                    o6 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 41; continue;
                case 68:
                    o2 = arg1;
                    o10 = ((api.io.sentry.ObjectReader) arg1).h0();
                    block = 41; continue;
                case 69:
                    o2 = arg1;
                case 70:
                    try {
                        o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 73; continue;
                    }
                case 71:
                    try {
                        o9 = api.java.util.UUID.fromString(o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 74; continue;
                    }
                case 72:
                    block = 41; continue;
                case 73:
                    i0 = 0;
                    o0 = null;
                case 74:
                    o12 = api.io.sentry.SentryLevel.ERROR;
                    o13 = "%s sid is not valid.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o1).c(o12, o13, o0);
                    block = 41; continue;
                case 75:
                    o2 = arg1;
                    o11 = ((api.io.sentry.ObjectReader) arg1).F();
                    block = 41; continue;
                case 76:
                    o2 = arg1;
                    o8 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 41; continue;
                case 77:
                    o2 = arg1;
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    o0 = api.io.sentry.util.StringUtils.d(o0);
                    if (o0 == null) { block = 41; continue; }
                case 78:
                    o4 = api.io.sentry.Session$b.valueOf(o0);
                    block = 41; continue;
                case 79:
                    o2 = arg1;
                    o3 = ((api.io.sentry.ObjectReader) arg1).z();
                    block = 41; continue;
                case 80:
                    o2 = arg1;
                    o5 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 41; continue;
                case 81:
                    o2 = arg1;
                    o12 = ((api.io.sentry.ObjectReader) arg1).Y();
                    o15 = o18;
                    o14 = o19;
                    o13 = o20;
                case 82:
                    o0 = self;
                    block = 1; continue;
                case 83:
                    o2 = arg1;
                    if (o4 == null) { block = 91; continue; }
                case 84:
                    if (o5 == null) { block = 90; continue; }
                case 85:
                    if (o3 == null) { block = 89; continue; }
                case 86:
                    if (o16 == null) { block = 88; continue; }
                case 87:
                    o0 = api.io.sentry.Session.$allocate();
                    i1 = ((api.java.lang.Integer) o3).intValue();
                    o3 = o0;
                    o15 = o7;
                    i7 = i1;
                    o12 = o21;
                    o13 = o20;
                    o14 = o19;
                    o1 = o15;
                    o15 = o18;
                    ((api.io.sentry.Session) o3).$init(o4, o5, o6, i7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17);
                    ((api.io.sentry.Session) o0).o(o1);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
                case 88:
                    o0 = self;
                    o1 = ((api.io.sentry.Session$a) o0).c(o15, o1);
                    throw (Throwable) o1;
                case 89:
                    o0 = self;
                    o1 = ((api.io.sentry.Session$a) o0).c(o13, o1);
                    throw (Throwable) o1;
                case 90:
                    o0 = self;
                    o1 = ((api.io.sentry.Session$a) o0).c(o12, o1);
                    throw (Throwable) o1;
                case 91:
                    o0 = self;
                    o1 = ((api.io.sentry.Session$a) o0).c(o14, o1);
                    throw (Throwable) o1;
            }
        }
    }
}
