package lowered.io.sentry.vendor.gson.stream;

/** JsonWriter.java (io.sentry.vendor.gson.stream.c) */
public final class JsonWriter {
    /** [Ljava/lang/String; */
    public static String[] q;
    /** [Ljava/lang/String; */
    public static String[] r;
    /** Ljava/io/Writer; */
    public Object e;
    /** [I */
    public int[] i;
    public int j;
    public String k;
    public String l;
    public boolean m;
    public boolean n;
    public String o;
    public boolean p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 128;
                    o0 = new api.java.lang.String[i0];
                    api.io.sentry.vendor.gson.stream.JsonWriter.q = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 31;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o1 = api.io.sentry.vendor.gson.stream.JsonWriter.q;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "\\u%04x";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.io.sentry.vendor.gson.stream.JsonWriter.q;
                    i1 = 34;
                    o2 = "\\\"";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 92;
                    o2 = "\\\\";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 9;
                    o2 = "\\t";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 8;
                    o2 = "\\b";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 10;
                    o2 = "\\n";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 13;
                    o2 = "\\r";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 12;
                    o2 = "\\f";
                    ((Object[]) o0)[i1] = o2;
                    o0 = ((api.arrays.api_java_lang_String$1) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    api.io.sentry.vendor.gson.stream.JsonWriter.r = o0;
                    i1 = 60;
                    o2 = "\\u003c";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 62;
                    o2 = "\\u003e";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 38;
                    o2 = "\\u0026";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 61;
                    o2 = "\\u003d";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 39;
                    o2 = "\\u0027";
                    ((Object[]) o0)[i1] = o2;
                    return;
            }
        }
    }

    /** <init>(Ljava/io/Writer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 32;
                    o0 = new int[i0];
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j = i0;
                    i0 = 6;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).s0(i0);
                    o0 = ":";
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l = o0;
                    i0 = 1;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).p = i0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "out == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** D()Lio/sentry/vendor/gson/stream/c; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 2;
        i1 = 93;
        i2 = 1;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).v(i2, i0, i1);
        return o0;
    }

    /** E0(Ljava/lang/String;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).k = arg1;
                    arg1 = ":";
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l = arg1;
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).k = arg1;
                    arg1 = ": ";
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l = arg1;
                case 3:
                    return;
            }
        }
    }

    /** I0(Ljava/lang/String;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).n;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.vendor.gson.stream.JsonWriter.r;
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.vendor.gson.stream.JsonWriter.q;
                case 3:
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i2 = 34;
                    ((api.java.io.Writer) o1).write(i2);
                    i1 = ((api.java.lang.String) arg1).length();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 4:
                    if (i3 >= i1) { block = 16; continue; }
                case 5:
                    i5 = ((api.java.lang.String) arg1).charAt(i3);
                    i6 = 128;
                    if (i5 >= i6) { block = 8; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i5];
                    if (o5 != null) { block = 12; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    i6 = 8232;
                    if (i5 != i6) { block = 10; continue; }
                case 9:
                    o5 = "\\u2028";
                    block = 12; continue;
                case 10:
                    i6 = 8233;
                    if (i5 != i6) { block = 15; continue; }
                case 11:
                    o5 = "\\u2029";
                case 12:
                    if (i4 >= i3) { block = 14; continue; }
                case 13:
                    o6 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i7 = i3 - i4;
                    ((api.java.io.Writer) o6).write$2(arg1, i4, i7);
                case 14:
                    o4 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) o4).write(o5);
                    i4 = i3 + 1;
                case 15:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 16:
                    if (i4 >= i1) { block = 18; continue; }
                case 17:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i1 = i1 - i4;
                    ((api.java.io.Writer) o0).write$2(arg1, i4, i1);
                case 18:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) arg1).write(i2);
                    return;
            }
        }
    }

    /** K()Lio/sentry/vendor/gson/stream/c; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 5;
        i1 = 125;
        i2 = 3;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).v(i2, i0, i1);
        return o0;
    }

    /** N(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).f0();
                    return arg1;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) o0).append(arg1);
                    return self;
            }
        }
    }

    /** P0(D)Lio/sentry/vendor/gson/stream/c; */
    public static Object P0(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).m;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.java.lang.Double.isNaN(Double.longBitsToDouble(bits1));
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(bits1));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Numeric values must be finite, but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Double.longBitsToDouble(bits1));
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 5:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    oA1 = api.java.lang.Double.$toString(Double.longBitsToDouble(bits1));
                    ((api.java.io.Writer) o0).append(oA1);
                    return self;
            }
        }
    }

    /** Q0(J)Lio/sentry/vendor/gson/stream/c; */
    public static Object Q0(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
        oA1 = api.java.lang.Long.$toString(arg1);
        ((api.java.io.Writer) o0).write(oA1);
        return self;
    }

    /** R(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o = arg1;
                    return self;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "JsonWriter is closed.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "name == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** R0(Ljava/lang/Boolean;)Lio/sentry/vendor/gson/stream/c; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).f0();
                    return arg1;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "true";
                    block = 5; continue;
                case 4:
                    arg1 = "false";
                case 5:
                    ((api.java.io.Writer) o0).write(arg1);
                    return self;
            }
        }
    }

    /** S0(Ljava/lang/Number;)Lio/sentry/vendor/gson/stream/c; */
    public static Object S0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).f0();
                    return arg1;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    o0 = ((api.java.lang.Object) arg1).$toString();
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).m;
                    if (i1 != 0) { block = 8; continue; }
                case 3:
                    o1 = "-Infinity";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o1 = "Infinity";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    o1 = "NaN";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Numeric values must be finite, but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) arg1).append(o0);
                    return self;
            }
        }
    }

    /** T0(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c; */
    public static Object T0(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).f0();
                    return arg1;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).I0(arg1);
                    return self;
            }
        }
    }

    /** U0(Z)Lio/sentry/vendor/gson/stream/c; */
    public static Object U0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "true";
                    block = 3; continue;
                case 2:
                    oA1 = "false";
                case 3:
                    ((api.java.io.Writer) o0).write(oA1);
                    return self;
            }
        }
    }

    /** V0()V */
    public static void V0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).f();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).I0(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o = o0;
                case 2:
                    return;
            }
        }
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i1 = 10;
                    ((api.java.io.Writer) o0).write(i1);
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    i1 = 1;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).k;
                    ((api.java.io.Writer) o2).write(o3);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) o0).close();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    i1 = 1;
                    if (i0 > i1) { block = 4; continue; }
                case 1:
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i;
                    i0 = i0 - i1;
                    i0 = ((int[]) o2)[i0];
                    i1 = 7;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j = i0;
                    return;
                case 4:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Incomplete document";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).p0();
                    i1 = 5;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i1 = 44;
                    ((api.java.io.Writer) o0).write(i1);
                    block = 3; continue;
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).X();
                    i0 = 4;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).x0(i0);
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Nesting problem.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f0()Lio/sentry/vendor/gson/stream/c; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).p;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o = o0;
                    return self;
                case 4:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    o1 = "null";
                    ((api.java.io.Writer) o0).write(o1);
                    return self;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) o0).flush();
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "JsonWriter is closed.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).m = arg1;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).p0();
                    i1 = 1;
                    i2 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    if (i0 == i2) { block = 11; continue; }
                case 2:
                    i1 = 4;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 6;
                    i2 = 7;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    if (i0 != i2) { block = 8; continue; }
                case 5:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).m;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "JSON must have only one top-level value.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Nesting problem.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).x0(i2);
                    block = 13; continue;
                case 10:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l;
                    ((api.java.io.Writer) o0).append(o1);
                    i0 = 5;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).x0(i0);
                    block = 13; continue;
                case 11:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    i1 = 44;
                    ((api.java.io.Writer) o0).append(i1);
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).X();
                    block = 13; continue;
                case 12:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).x0(i2);
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).X();
                case 13:
                    return;
            }
        }
    }

    /** l0(IC)Lio/sentry/vendor/gson/stream/c; */
    public static Object l0(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i();
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).s0(arg1);
        oA1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
        ((api.java.io.Writer) oA1).write(arg2);
        return self;
    }

    /** n()Lio/sentry/vendor/gson/stream/c; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
        i0 = 1;
        i1 = 91;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l0(i0, i1);
        return o0;
    }

    /** p()Lio/sentry/vendor/gson/stream/c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.io.sentry.vendor.gson.stream.JsonWriter) self).V0();
        i0 = 3;
        i1 = 123;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).l0(i0, i1);
        return o0;
    }

    /** p0()I */
    public static int p0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i;
                    i0 = i0 + -1;
                    i0 = ((int[]) o1)[i0];
                    return i0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "JsonWriter is closed.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s0(I)V */
    public static void s0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$3(o1, i0);
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i = o0;
                case 2:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    i2 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j = i2;
                    ((int[]) o0)[i1] = arg1;
                    return;
            }
        }
    }

    /** v(IIC)Lio/sentry/vendor/gson/stream/c; */
    public static Object v(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).p0();
                    if (i0 == arg2) { block = 4; continue; }
                case 1:
                    if (i0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Nesting problem.";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    if (oA1 != null) { block = 8; continue; }
                case 5:
                    arg1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
                    arg1 = arg1 + -1;
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j = arg1;
                    if (i0 != arg2) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.vendor.gson.stream.JsonWriter) self).X();
                case 7:
                    oA1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).e;
                    ((api.java.io.Writer) oA1).write(arg3);
                    return self;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Dangling name: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    oA3 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).o;
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** x0(I)V */
    public static void x0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).i;
        i1 = ((api.io.sentry.vendor.gson.stream.JsonWriter) self).j;
        i1 = i1 + -1;
        ((int[]) o0)[i1] = arg1;
        return;
    }
}
