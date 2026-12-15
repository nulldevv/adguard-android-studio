package lowered.io.sentry;

/** JsonObjectReader.java (io.sentry.n0) */
public final class JsonObjectReader {
    /** Lio/sentry/vendor/gson/stream/a; */
    public Object e;

    /** <init>(Ljava/io/Reader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.vendor.gson.stream.JsonReader.$allocate();
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).$init(arg1);
        ((api.io.sentry.JsonObjectReader) self).e = o0;
        return;
    }

    /** B(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.JsonObjectReader) self).v();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.io.sentry.JsonObjectReader) self).m();
                    i1 = ((api.io.sentry.JsonObjectReader) self).n();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.io.sentry.JsonObjectReader) self).a0();
                    o2 = ((api.io.sentry.JsonObjectReader) self).H0(arg1, arg2);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.Map) o0).put(o1, o2);
                case 5:
                    o1 = ((api.io.sentry.JsonObjectReader) self).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                    if (o1 == o2) { block = 3; continue; }
                case 6:
                    o1 = ((api.io.sentry.JsonObjectReader) self).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 == o2) { block = 3; continue; }
                case 7:
                    ((api.io.sentry.JsonObjectReader) self).k();
                    return o0;
            }
        }
    }

    /** B0()J */
    public static long B0(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).B0();
        return l0;
    }

    /** F()Ljava/lang/Long; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).B0();
                    o0 = api.java.lang.Long.valueOf(l0);
                    return o0;
            }
        }
    }

    /** H0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/List; */
    public static Object H0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).l0();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).f();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.io.sentry.JsonObjectReader) self).e;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).K();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    try {
                        o1 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                        ((api.java.util.List) o0).add(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Failed to deserialize object in list.";
                    ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                case 6:
                    o1 = ((api.io.sentry.JsonObjectReader) self).e;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                    if (o1 == o2) { block = 3; continue; }
                case 7:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).v();
                    return o0;
            }
        }
    }

    /** L(Lio/sentry/ILogger;)Ljava/util/TimeZone; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).l0();
                    return o2;
                case 2:
                    try {
                        o0 = ((api.io.sentry.JsonObjectReader) self).e;
                        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).s();
                        arg1 = api.java.util.TimeZone.getTimeZone(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error when deserializing TimeZone";
                    ((api.io.sentry.ILogger) arg1).b(o1, o3, o0);
                    return o2;
            }
        }
    }

    /** M()F */
    public static float M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.vendor.gson.stream.JsonReader) o0).O());
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(i0);
    }

    /** O()D */
    public static double O(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.vendor.gson.stream.JsonReader) o0).O());
        return Double.longBitsToDouble(l0);
    }

    /** P()Ljava/lang/String; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).s();
                    return o0;
            }
        }
    }

    /** S(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/util/Map; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).l0();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).m();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.io.sentry.JsonObjectReader) self).e;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).K();
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    try {
                        o1 = ((api.io.sentry.JsonObjectReader) self).e;
                        o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).a0();
                        o2 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                        ((api.java.util.Map) o0).put(o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Failed to deserialize object in map.";
                    ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                case 6:
                    o1 = ((api.io.sentry.JsonObjectReader) self).e;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                    if (o1 == o2) { block = 3; continue; }
                case 7:
                    o1 = ((api.io.sentry.JsonObjectReader) self).e;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o1).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 == o2) { block = 3; continue; }
                case 8:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).k();
                    return o0;
            }
        }
    }

    /** T(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V */
    public static void T(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.JsonObjectReader) self).y0();
                        ((api.java.util.Map) arg2).put(arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error deserializing unknown key: %s";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg1).a(o0, arg2, o1, arg3);
                case 3:
                    return;
            }
        }
    }

    /** Y()Ljava/lang/Double; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    l0 = Double.doubleToRawLongBits(((api.io.sentry.vendor.gson.stream.JsonReader) o0).O());
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return o0;
            }
        }
    }

    /** a0()Ljava/lang/String; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).a0();
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).close();
        return;
    }

    /** d0(Lio/sentry/ILogger;)Ljava/util/Date; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).l0();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).s();
                    arg1 = api.io.sentry.ObjectReader.F0(o0, arg1);
                    return arg1;
            }
        }
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).e0();
        return i0;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).f();
        return;
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).h(arg1);
        return;
    }

    /** h0()Ljava/lang/Boolean; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).X();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).v();
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).k();
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).m();
        return;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).K();
        return i0;
    }

    /** o0()Ljava/lang/Float; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.io.sentry.JsonObjectReader) self).M());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return o0;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).X();
        return i0;
    }

    /** peek()Lio/sentry/vendor/gson/stream/b; */
    public static Object peek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
        return o0;
    }

    /** q0(Lio/sentry/ILogger;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object q0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) arg1).l0();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.io.sentry.JsonDeserializer) arg2).a(self, arg1);
                    return arg1;
            }
        }
    }

    /** s()Ljava/lang/String; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).s();
        return o0;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
        return;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.JsonObjectReader) self).e;
        ((api.io.sentry.vendor.gson.stream.JsonReader) o0).x();
        return;
    }

    /** y0()Ljava/lang/Object; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.JsonObjectDeserializer.$allocate();
        ((api.io.sentry.JsonObjectDeserializer) o0).$init();
        o0 = ((api.io.sentry.JsonObjectDeserializer) o0).e(self);
        return o0;
    }

    /** z()Ljava/lang/Integer; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).peek();
                    o1 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l0();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.JsonObjectReader) self).e;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).e0();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
            }
        }
    }
}
