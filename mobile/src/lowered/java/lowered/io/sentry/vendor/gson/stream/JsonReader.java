package lowered.io.sentry.vendor.gson.stream;

/** JsonReader.java (io.sentry.vendor.gson.stream.a) */
public final class JsonReader {
    /** Ljava/io/Reader; */
    public Object e;
    public boolean i;
    /** [C */
    public char[] j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public long p;
    public int q;
    public String r;
    /** [I */
    public int[] s;
    public int t;
    /** [Ljava/lang/String; */
    public String[] u;
    /** [I */
    public int[] v;

    /** <init>(Ljava/io/Reader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i = i0;
                    i1 = 1024;
                    o1 = new char[i1];
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).j = o1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).l = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    i1 = 32;
                    o2 = new int[i1];
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).s = o2;
                    i3 = 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i3;
                    i3 = 6;
                    ((int[]) o2)[i0] = i3;
                    o0 = new api.java.lang.String[i1];
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).u = o0;
                    o0 = new int[i1];
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).v = o0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).e = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "in == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** B0()J */
    public static long B0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 15;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p;
                    return l0;
                case 4:
                    i1 = 16;
                    o3 = "Expected a long but was ";
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    ((api.java.lang.String) o0).$init(o1, i4, i5);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    i0 = i0 + i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    block = 19; continue;
                case 6:
                    i1 = 10;
                    i4 = 8;
                    if (i0 == i4) { block = 11; continue; }
                case 7:
                    i5 = 9;
                    if (i0 == i5) { block = 11; continue; }
                case 8:
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s0();
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    block = 17; continue;
                case 13:
                    if (i0 != i4) { block = 15; continue; }
                case 14:
                    i0 = 39;
                    block = 16; continue;
                case 15:
                    i0 = 34;
                case 16:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                case 17:
                    try {
                        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                        l0 = api.java.lang.Long.parseLong(o0);
                        ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                        o4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                        i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                        i5 = i5 + -1;
                        i6 = ((int[]) o4)[i5];
                        i6 = i6 + 1;
                        ((int[]) o4)[i5] = i6;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    return l0;
                case 19:
                    i0 = 11;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    l4 = (long) Double.longBitsToDouble(l0);
                    l6 = Double.doubleToRawLongBits((double) l4);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l0));
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return l4;
                case 21:
                    o0 = api.java.lang.NumberFormatException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.NumberFormatException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** D(I)Z */
    public static int D(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).n;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 - i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i1;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    i1 = i1 - i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).l = i1;
                    api.java.lang.System.arraycopy(o0, i2, o0, i3, i1);
                    block = 3; continue;
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).l = i3;
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i3;
                case 4:
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).e;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i4 = i4 - i2;
                    i1 = ((api.java.io.Reader) o1).read(o0, i2, i4);
                    i2 = -1;
                    if (i1 == i2) { block = 12; continue; }
                case 5:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i2 = i2 + i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).l = i2;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i4 = 1;
                    if (i1 != 0) { block = 10; continue; }
                case 6:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).n;
                    if (i1 != 0) { block = 10; continue; }
                case 7:
                    if (i2 <= 0) { block = 10; continue; }
                case 8:
                    i5 = ((char[]) o0)[i3];
                    i6 = 65279;
                    if (i5 != i6) { block = 10; continue; }
                case 9:
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i5 = i5 + i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i5;
                    i1 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i1;
                    arg1 = arg1 + 1;
                case 10:
                    if (i2 < arg1) { block = 4; continue; }
                case 11:
                    return i4;
                case 12:
                    return i3;
            }
        }
    }

    /** E0()I */
    public static int E0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l1 = 0L, l4 = 0L, l11 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).j;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    i8 = i6;
                    i9 = i8;
                    i13 = i9;
                    i10 = i7;
                    l11 = 0L;
                case 1:
                    i14 = i2 + i8;
                    i15 = 2;
                    if (i14 != i3) { block = 7; continue; }
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i8 != i2) { block = 4; continue; }
                case 3:
                    return i6;
                case 4:
                    i2 = i8 + 1;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).D(i2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 37; continue;
                case 6:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).l;
                case 7:
                    i14 = i2 + i8;
                    i14 = ((char[]) o1)[i14];
                    i6 = 43;
                    i5 = 5;
                    if (i14 == i6) { block = 67; continue; }
                case 8:
                    i6 = 69;
                    if (i14 == i6) { block = 62; continue; }
                case 9:
                    i6 = 101;
                    if (i14 == i6) { block = 62; continue; }
                case 10:
                    i6 = 45;
                    if (i14 == i6) { block = 57; continue; }
                case 11:
                    i6 = 46;
                    i4 = 3;
                    if (i14 == i6) { block = 54; continue; }
                case 12:
                    i6 = 48;
                    if (i14 < i6) { block = 36; continue; }
                case 13:
                    i6 = 57;
                    if (i14 <= i6) { block = 15; continue; }
                case 14:
                    block = 36; continue;
                case 15:
                    if (i9 == i7) { block = 35; continue; }
                case 16:
                    if (i9 != 0) { block = 18; continue; }
                case 17:
                    block = 35; continue;
                case 18:
                    if (i9 != i15) { block = 30; continue; }
                case 19:
                    l16 = 0L;
                    i4 = Long.compare(l11, l16);
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    i4 = 0;
                    o4 = null;
                    return i4;
                case 21:
                    l4 = 10L;
                    l4 = l4 * l11;
                    i14 = i14 + -48;
                    l14 = (long) i14;
                    l4 = l4 - l14;
                    l14 = -922337203685477580L;
                    i6 = Long.compare(l11, l14);
                    if (i6 > 0) { block = 26; continue; }
                case 22:
                    if (i6 != 0) { block = 25; continue; }
                case 23:
                    i6 = Long.compare(l4, l11);
                    if (i6 >= 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i6 = 0;
                    o6 = null;
                    block = 27; continue;
                case 26:
                    i6 = i7;
                case 27:
                    i10 = i10 & i6;
                    l11 = l4;
                case 28:
                    i6 = 0;
                    o6 = null;
                case 29:
                    l16 = 0L;
                    block = 69; continue;
                case 30:
                    if (i9 != i4) { block = 32; continue; }
                case 31:
                    i6 = 0;
                    o6 = null;
                    i9 = 4;
                    block = 29; continue;
                case 32:
                    if (i9 == i5) { block = 34; continue; }
                case 33:
                    i4 = 6;
                    if (i9 != i4) { block = 28; continue; }
                case 34:
                    i6 = 0;
                    o6 = null;
                    i9 = 7;
                    block = 29; continue;
                case 35:
                    i14 = i14 + -48;
                    i4 = -i14;
                    l11 = (long) i4;
                    i9 = i15;
                    block = 28; continue;
                case 36:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).N(i14);
                    if (i1 != 0) { block = 53; continue; }
                case 37:
                    if (i9 != i15) { block = 47; continue; }
                case 38:
                    if (i10 == 0) { block = 47; continue; }
                case 39:
                    l1 = -9223372036854775808L;
                    i1 = Long.compare(l11, l1);
                    if (i1 != 0) { block = 41; continue; }
                case 40:
                    if (i13 == 0) { block = 47; continue; }
                case 41:
                    l16 = 0L;
                    i1 = Long.compare(l11, l16);
                    if (i1 != 0) { block = 43; continue; }
                case 42:
                    if (i13 != 0) { block = 47; continue; }
                case 43:
                    if (i13 == 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    l11 = -l11;
                case 46:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).p = l11;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) o0).k;
                    i1 = i1 + i8;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).k = i1;
                    i1 = 15;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).o = i1;
                    return i1;
                case 47:
                    if (i9 == i15) { block = 52; continue; }
                case 48:
                    i1 = 4;
                    if (i9 == i1) { block = 52; continue; }
                case 49:
                    i1 = 7;
                    if (i9 != i1) { block = 51; continue; }
                case 50:
                    block = 52; continue;
                case 51:
                    i6 = 0;
                    o6 = null;
                    return i6;
                case 52:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).q = i8;
                    i1 = 16;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) o0).o = i1;
                    return i1;
                case 53:
                    i6 = 0;
                    o6 = null;
                    return i6;
                case 54:
                    i6 = 0;
                    o6 = null;
                    l16 = 0L;
                    if (i9 != i15) { block = 56; continue; }
                case 55:
                    i9 = i4;
                    block = 69; continue;
                case 56:
                    return i6;
                case 57:
                    i4 = 6;
                    i6 = 0;
                    o6 = null;
                    l16 = 0L;
                    if (i9 != 0) { block = 59; continue; }
                case 58:
                    i9 = i7;
                    i13 = i9;
                    block = 69; continue;
                case 59:
                    if (i9 != i5) { block = 61; continue; }
                case 60:
                    block = 55; continue;
                case 61:
                    return i6;
                case 62:
                    i6 = 0;
                    o6 = null;
                    l16 = 0L;
                    if (i9 == i15) { block = 66; continue; }
                case 63:
                    i4 = 4;
                    if (i9 != i4) { block = 65; continue; }
                case 64:
                    block = 66; continue;
                case 65:
                    return i6;
                case 66:
                    i9 = i5;
                    block = 69; continue;
                case 67:
                    i4 = 6;
                    i6 = 0;
                    o6 = null;
                    l16 = 0L;
                    if (i9 != i5) { block = 70; continue; }
                case 68:
                    block = 55; continue;
                case 69:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 70:
                    return i6;
            }
        }
    }

    /** I0(I)V */
    public static void I0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i0 = i0 * 2;
                    o1 = api.java.util.Arrays.copyOf$3(o1, i0);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).s = o1;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    o1 = api.java.util.Arrays.copyOf$3(o1, i0);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).v = o1;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).u;
                    o0 = api.java.util.Arrays.copyOf(o1, i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).u = o0;
                case 2:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i2;
                    ((int[]) o0)[i1] = arg1;
                    return;
            }
        }
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** N(C)Z */
    public static int N(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    if (arg1 == i0) { block = 16; continue; }
                case 1:
                    i0 = 10;
                    if (arg1 == i0) { block = 16; continue; }
                case 2:
                    i0 = 12;
                    if (arg1 == i0) { block = 16; continue; }
                case 3:
                    i0 = 13;
                    if (arg1 == i0) { block = 16; continue; }
                case 4:
                    i0 = 32;
                    if (arg1 == i0) { block = 16; continue; }
                case 5:
                    i0 = 35;
                    if (arg1 == i0) { block = 15; continue; }
                case 6:
                    i0 = 44;
                    if (arg1 == i0) { block = 16; continue; }
                case 7:
                    i0 = 47;
                    if (arg1 == i0) { block = 15; continue; }
                case 8:
                    i0 = 61;
                    if (arg1 == i0) { block = 15; continue; }
                case 9:
                    i0 = 123;
                    if (arg1 == i0) { block = 16; continue; }
                case 10:
                    i0 = 125;
                    if (arg1 == i0) { block = 16; continue; }
                case 11:
                    i0 = 58;
                    if (arg1 == i0) { block = 16; continue; }
                case 12:
                    i0 = 59;
                    if (arg1 == i0) { block = 15; continue; }
                case 13:
                    switch (arg1) {
                        case 91: block = 16; continue;
                        case 92: block = 15; continue;
                        case 93: block = 16; continue;
                    }
                case 14:
                    arg1 = 1;
                    return arg1;
                case 15:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                case 16:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** O()D */
    public static double O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 15;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p;
                    l0 = Double.doubleToRawLongBits((double) l0);
                    return Double.longBitsToDouble(l0);
                case 4:
                    i1 = 16;
                    i3 = 11;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    ((api.java.lang.String) o0).$init(o1, i4, i5);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    i0 = i0 + i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    block = 18; continue;
                case 6:
                    i1 = 8;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i4 = 9;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    i1 = 10;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s0();
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    block = 18; continue;
                case 11:
                    if (i0 != i3) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a double but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    i0 = 39;
                    block = 17; continue;
                case 16:
                    i0 = 34;
                case 17:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                case 18:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i3;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).i;
                    if (i3 != 0) { block = 23; continue; }
                case 19:
                    i3 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l0));
                    if (i3 != 0) { block = 22; continue; }
                case 20:
                    i3 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(l0));
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    o2 = api.io.sentry.vendor.gson.stream.MalformedJsonException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "JSON forbids NaN and infinities: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(Double.longBitsToDouble(l0));
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.io.sentry.vendor.gson.stream.MalformedJsonException) o2).$init(o0);
                    throw (Throwable) o2;
                case 23:
                    i3 = 0;
                    o3 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i3 = i3 + -1;
                    i4 = ((int[]) o2)[i3];
                    i4 = i4 + 1;
                    ((int[]) o2)[i3] = i4;
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** P0()C */
    public static int P0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    o2 = "Unterminated escape sequence";
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o2);
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i4 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    i0 = ((char[]) o0)[i1];
                    i5 = 10;
                    if (i0 == i5) { block = 40; continue; }
                case 5:
                    i3 = 34;
                    if (i0 == i3) { block = 41; continue; }
                case 6:
                    i3 = 39;
                    if (i0 == i3) { block = 41; continue; }
                case 7:
                    i3 = 47;
                    if (i0 == i3) { block = 41; continue; }
                case 8:
                    i3 = 92;
                    if (i0 == i3) { block = 41; continue; }
                case 9:
                    i3 = 98;
                    if (i0 == i3) { block = 39; continue; }
                case 10:
                    i3 = 102;
                    if (i0 == i3) { block = 38; continue; }
                case 11:
                    i4 = 110;
                    if (i0 == i4) { block = 37; continue; }
                case 12:
                    i4 = 114;
                    if (i0 == i4) { block = 36; continue; }
                case 13:
                    i4 = 116;
                    if (i0 == i4) { block = 35; continue; }
                case 14:
                    i4 = 117;
                    if (i0 != i4) { block = 34; continue; }
                case 15:
                    i1 = i1 + 5;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i4 = 4;
                    if (i1 <= i0) { block = 19; continue; }
                case 16:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i4);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o2);
                    throw (Throwable) o0;
                case 19:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i0 + 4;
                    i2 = 0;
                    o2 = null;
                case 20:
                    if (i0 >= i1) { block = 33; continue; }
                case 21:
                    o5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i5 = ((char[]) o5)[i0];
                    i2 = i2 << 4;
                    i2 = (char) i2;
                    i6 = 48;
                    if (i5 < i6) { block = 25; continue; }
                case 22:
                    i6 = 57;
                    if (i5 > i6) { block = 25; continue; }
                case 23:
                    i5 = i5 + -48;
                case 24:
                    i2 = i2 + i5;
                    i2 = (char) i2;
                    block = 31; continue;
                case 25:
                    i6 = 97;
                    if (i5 < i6) { block = 28; continue; }
                case 26:
                    if (i5 > i3) { block = 28; continue; }
                case 27:
                    i5 = i5 + -87;
                    block = 24; continue;
                case 28:
                    i6 = 65;
                    if (i5 < i6) { block = 32; continue; }
                case 29:
                    i6 = 70;
                    if (i5 > i6) { block = 32; continue; }
                case 30:
                    i5 = i5 + -55;
                    block = 24; continue;
                case 31:
                    i0 = i0 + 1;
                    block = 20; continue;
                case 32:
                    o0 = api.java.lang.NumberFormatException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\\u";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.java.lang.String.$allocate();
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    ((api.java.lang.String) o2).$init(o3, i5, i4);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.NumberFormatException) o0).$init(o1);
                    throw (Throwable) o0;
                case 33:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 + i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    return i2;
                case 34:
                    o0 = "Invalid escape sequence";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 35:
                    i0 = 9;
                    return i0;
                case 36:
                    i0 = 13;
                    return i0;
                case 37:
                    return i5;
                case 38:
                    i0 = 12;
                    return i0;
                case 39:
                    i0 = 8;
                    return i0;
                case 40:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i1 = i1 + i3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i4;
                case 41:
                    return i0;
            }
        }
    }

    /** Q0(C)V */
    public static void Q0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                case 1:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                case 2:
                    i3 = 1;
                    if (i1 >= i2) { block = 10; continue; }
                case 3:
                    i4 = i1 + 1;
                    i1 = ((char[]) o0)[i1];
                    if (i1 != arg1) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    return;
                case 5:
                    i5 = 92;
                    if (i1 != i5) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).P0();
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    block = 2; continue;
                case 7:
                    i5 = 10;
                    if (i1 != i5) { block = 9; continue; }
                case 8:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i1 = i1 + i3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i4;
                case 9:
                    i1 = i4;
                    block = 2; continue;
                case 10:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i3);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 1; continue;
                case 12:
                    oA1 = "Unterminated string";
                    oA1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(oA1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** R()Ljava/lang/String; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
        i0 = i0 + 1;
        i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
        i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).n;
        i1 = i1 - i2;
        i1 = i1 + 1;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = " at line ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i0);
        o0 = " column ";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(i1);
        o0 = " path ";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).getPath();
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }

    /** R0(Ljava/lang/String;)Z */
    public static int R0(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                case 1:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 + i0;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i2) { block = 5; continue; }
                case 2:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    return i3;
                case 5:
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((char[]) o1)[i2];
                    i4 = 10;
                    i5 = 1;
                    if (i1 != i4) { block = 7; continue; }
                case 6:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i1 = i1 + i5;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i1;
                    i2 = i2 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i2;
                    block = 9; continue;
                case 7:
                    if (i3 >= i0) { block = 11; continue; }
                case 8:
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = i2 + i3;
                    i1 = ((char[]) o1)[i2];
                    i2 = ((api.java.lang.String) arg1).charAt(i3);
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 + i5;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    block = 1; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 11:
                    return i5;
            }
        }
    }

    /** S0()V */
    public static void S0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i2 = 1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i2);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i3;
                    i0 = ((char[]) o0)[i1];
                    i1 = 10;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i0 = i0 + i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i3;
                    block = 5; continue;
                case 4:
                    i1 = 13;
                    if (i0 != i1) { block = 0; continue; }
                case 5:
                    return;
            }
        }
    }

    /** T0()V */
    public static void T0(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = i1 + i0;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    if (i2 >= i3) { block = 19; continue; }
                case 2:
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = i1 + i0;
                    i1 = ((char[]) o2)[i1];
                    i2 = 9;
                    if (i1 == i2) { block = 18; continue; }
                case 3:
                    i2 = 10;
                    if (i1 == i2) { block = 18; continue; }
                case 4:
                    i2 = 12;
                    if (i1 == i2) { block = 18; continue; }
                case 5:
                    i2 = 13;
                    if (i1 == i2) { block = 18; continue; }
                case 6:
                    i2 = 32;
                    if (i1 == i2) { block = 18; continue; }
                case 7:
                    i2 = 35;
                    if (i1 == i2) { block = 17; continue; }
                case 8:
                    i2 = 44;
                    if (i1 == i2) { block = 18; continue; }
                case 9:
                    i2 = 47;
                    if (i1 == i2) { block = 17; continue; }
                case 10:
                    i2 = 61;
                    if (i1 == i2) { block = 17; continue; }
                case 11:
                    i2 = 123;
                    if (i1 == i2) { block = 18; continue; }
                case 12:
                    i2 = 125;
                    if (i1 == i2) { block = 18; continue; }
                case 13:
                    i2 = 58;
                    if (i1 == i2) { block = 18; continue; }
                case 14:
                    i2 = 59;
                    if (i1 == i2) { block = 17; continue; }
                case 15:
                    switch (i1) {
                        case 91: block = 18; continue;
                        case 92: block = 17; continue;
                        case 93: block = 18; continue;
                    }
                case 16:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 17:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                case 18:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 + i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    return;
                case 19:
                    i1 = i1 + i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    i0 = 1;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i0);
                    if (i0 != 0) { block = 0; continue; }
                case 20:
                    return;
            }
        }
    }

    /** U0(Ljava/lang/String;)Ljava/io/IOException; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.vendor.gson.stream.MalformedJsonException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.io.sentry.vendor.gson.stream.MalformedJsonException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** X()Z */
    public static int X(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 5;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 - i3;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + i3;
                    ((int[]) o0)[i1] = i2;
                    return i3;
                case 4:
                    i1 = 6;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 - i3;
                    i4 = ((int[]) o0)[i1];
                    i4 = i4 + i3;
                    ((int[]) o0)[i1] = i4;
                    return i2;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a boolean but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a0()Ljava/lang/String; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 14;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s0();
                    block = 8; continue;
                case 4:
                    i1 = 12;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 39;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    block = 8; continue;
                case 6:
                    i1 = 13;
                    if (i0 != i1) { block = 9; continue; }
                case 7:
                    i0 = 34;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                case 8:
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i1;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).u;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i2 + -1;
                    ((Object[]) o1)[i2] = o0;
                    return o0;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a name but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
        o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
        i2 = 8;
        ((int[]) o1)[i0] = i2;
        i0 = 1;
        ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i0;
        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).e;
        ((api.java.io.Reader) o0).close();
        return;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 15;
                    i2 = 0;
                    o2 = null;
                    o3 = "Expected an int but was ";
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p;
                    i4 = (int) l0;
                    l5 = (long) i4;
                    i0 = Long.compare(l0, l5);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return i4;
                case 5:
                    o0 = api.java.lang.NumberFormatException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    l2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p;
                    ((api.java.lang.StringBuilder) o1).append(l2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.NumberFormatException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    i1 = 16;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    ((api.java.lang.String) o0).$init(o1, i4, i5);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    i0 = i0 + i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    block = 21; continue;
                case 8:
                    i1 = 10;
                    i4 = 8;
                    if (i0 == i4) { block = 13; continue; }
                case 9:
                    i5 = 9;
                    if (i0 == i5) { block = 13; continue; }
                case 10:
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    if (i0 != i1) { block = 15; continue; }
                case 14:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s0();
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    block = 19; continue;
                case 15:
                    if (i0 != i4) { block = 17; continue; }
                case 16:
                    i0 = 39;
                    block = 18; continue;
                case 17:
                    i0 = 34;
                case 18:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                case 19:
                    try {
                        o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                        i0 = api.java.lang.Integer.parseInt(o0);
                        ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                        o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                        i4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                        i4 = i4 + -1;
                        i5 = ((int[]) o1)[i4];
                        i5 = i5 + 1;
                        ((int[]) o1)[i4] = i5;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    return i0;
                case 21:
                    i0 = 11;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    i4 = (int) Double.longBitsToDouble(l0);
                    l5 = Double.doubleToRawLongBits((double) i4);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l5), Double.longBitsToDouble(l0));
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i2;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return i4;
                case 23:
                    o0 = api.java.lang.NumberFormatException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.NumberFormatException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).I0(i0);
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i2 - i0;
                    i0 = 0;
                    o0 = null;
                    ((int[]) o1)[i2] = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected BEGIN_ARRAY but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f0(Z)I */
    public static int f0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                case 1:
                    i3 = 1;
                    if (i1 != i2) { block = 7; continue; }
                case 2:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i3);
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = -1;
                    return arg1;
                case 5:
                    oA1 = api.java.io.EOFException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "End of input";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.EOFException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                case 7:
                    i4 = i1 + 1;
                    i5 = ((char[]) o0)[i1];
                    i6 = 10;
                    if (i5 != i6) { block = 9; continue; }
                case 8:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i1 = i1 + i3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i4;
                    block = 27; continue;
                case 9:
                    i6 = 32;
                    if (i5 == i6) { block = 27; continue; }
                case 10:
                    i6 = 13;
                    if (i5 == i6) { block = 27; continue; }
                case 11:
                    i6 = 9;
                    if (i5 != i6) { block = 13; continue; }
                case 12:
                    block = 27; continue;
                case 13:
                    i6 = 47;
                    if (i5 != i6) { block = 24; continue; }
                case 14:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    i7 = 2;
                    if (i4 != i2) { block = 17; continue; }
                case 15:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i7);
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = i2 + i3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i2;
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    return i5;
                case 17:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((char[]) o0)[i1];
                    i3 = 42;
                    if (i2 == i3) { block = 21; continue; }
                case 18:
                    if (i2 == i6) { block = 20; continue; }
                case 19:
                    return i5;
                case 20:
                    i1 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).S0();
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    block = 1; continue;
                case 21:
                    i1 = i1 + 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    o1 = "*/";
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R0(o1);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 + i7;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    block = 1; continue;
                case 23:
                    oA1 = "Unterminated comment";
                    oA1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(oA1);
                    throw (Throwable) oA1;
                case 24:
                    i1 = 35;
                    if (i5 != i1) { block = 26; continue; }
                case 25:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).S0();
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    block = 1; continue;
                case 26:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i4;
                    return i5;
                case 27:
                    i1 = i4;
                    block = 1; continue;
            }
        }
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 36;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 12; continue; }
                case 2:
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
                    i3 = ((int[]) o3)[i2];
                    i4 = 1;
                    if (i3 == i4) { block = 10; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 10; continue; }
                case 4:
                    i4 = 3;
                    if (i3 == i4) { block = 8; continue; }
                case 5:
                    i4 = 4;
                    if (i3 == i4) { block = 8; continue; }
                case 6:
                    i4 = 5;
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i3 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).u;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 11; continue;
                case 10:
                    i3 = 91;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i3 = ((int[]) o3)[i2];
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    i3 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.io.sentry.vendor.gson.stream.JsonReader) self).i = arg1;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "Use JsonReader.setLenient(true) to accept malformed JSON";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i0 + -1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i2;
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).u;
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i2] = o4;
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i0 = i0 - i1;
                    i1 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    ((int[]) o2)[i0] = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected END_OBJECT but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** l0()V */
    public static void l0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 7;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected null but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).I0(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected BEGIN_OBJECT but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i0);
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i0 + -1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    i2 = i0 + 4;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    i4 = 5;
                    if (i2 <= i3) { block = 3; continue; }
                case 1:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i4);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((char[]) o2)[i1];
                    i3 = 41;
                    if (i1 != i3) { block = 10; continue; }
                case 4:
                    i1 = ((char[]) o2)[i0];
                    i3 = 93;
                    if (i1 != i3) { block = 10; continue; }
                case 5:
                    i1 = i0 + 1;
                    i1 = ((char[]) o2)[i1];
                    i3 = 125;
                    if (i1 != i3) { block = 10; continue; }
                case 6:
                    i1 = i0 + 2;
                    i1 = ((char[]) o2)[i1];
                    i3 = 39;
                    if (i1 != i3) { block = 10; continue; }
                case 7:
                    i0 = i0 + 3;
                    i0 = ((char[]) o2)[i0];
                    i1 = 10;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 + i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                case 10:
                    return;
            }
        }
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i1 + -1;
                    i2 = ((int[]) o0)[i2];
                    i3 = 39;
                    i4 = 34;
                    i5 = 8;
                    i6 = 3;
                    i7 = 93;
                    i8 = 7;
                    i9 = 59;
                    i10 = 44;
                    i11 = 4;
                    i12 = 2;
                    i13 = 1;
                    if (i2 != i13) { block = 2; continue; }
                case 1:
                    i1 = i1 - i13;
                    ((int[]) o0)[i1] = i12;
                    block = 29; continue;
                case 2:
                    if (i2 != i12) { block = 9; continue; }
                case 3:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i13);
                    if (i0 == i10) { block = 29; continue; }
                case 4:
                    if (i0 == i9) { block = 8; continue; }
                case 5:
                    if (i0 != i7) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i11;
                    return i11;
                case 7:
                    o0 = "Unterminated array";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 8:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    block = 29; continue;
                case 9:
                    i14 = 5;
                    if (i2 == i6) { block = 55; continue; }
                case 10:
                    if (i2 != i14) { block = 12; continue; }
                case 11:
                    block = 55; continue;
                case 12:
                    if (i2 != i11) { block = 20; continue; }
                case 13:
                    i1 = i1 - i13;
                    ((int[]) o0)[i1] = i14;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i13);
                    i1 = 58;
                    if (i0 == i1) { block = 29; continue; }
                case 14:
                    i1 = 61;
                    if (i0 != i1) { block = 19; continue; }
                case 15:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    if (i0 < i1) { block = 17; continue; }
                case 16:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i13);
                    if (i0 == 0) { block = 29; continue; }
                case 17:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = ((char[]) o0)[i1];
                    i14 = 62;
                    if (i0 != i14) { block = 29; continue; }
                case 18:
                    i1 = i1 + i13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                    block = 29; continue;
                case 19:
                    o0 = "Expected \':\'";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 20:
                    i0 = 6;
                    if (i2 != i0) { block = 24; continue; }
                case 21:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).i;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n();
                case 23:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i1 - i13;
                    ((int[]) o0)[i1] = i8;
                    block = 29; continue;
                case 24:
                    if (i2 != i8) { block = 28; continue; }
                case 25:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i0);
                    i1 = -1;
                    if (i0 != i1) { block = 27; continue; }
                case 26:
                    i0 = 17;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
                case 27:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 - i13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    block = 29; continue;
                case 28:
                    if (i2 == i5) { block = 54; continue; }
                case 29:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i13);
                    if (i0 == i4) { block = 53; continue; }
                case 30:
                    if (i0 == i3) { block = 52; continue; }
                case 31:
                    if (i0 == i10) { block = 47; continue; }
                case 32:
                    if (i0 == i9) { block = 47; continue; }
                case 33:
                    i1 = 91;
                    if (i0 == i1) { block = 46; continue; }
                case 34:
                    if (i0 == i7) { block = 44; continue; }
                case 35:
                    i1 = 123;
                    if (i0 == i1) { block = 43; continue; }
                case 36:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 - i13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).x0();
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    return i0;
                case 38:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).E0();
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    return i0;
                case 40:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = ((char[]) o0)[i1];
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).N(i0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = 10;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
                case 42:
                    o0 = "Expected value";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 43:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i13;
                    return i13;
                case 44:
                    if (i2 != i13) { block = 47; continue; }
                case 45:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i11;
                    return i11;
                case 46:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i6;
                    return i6;
                case 47:
                    if (i2 == i13) { block = 51; continue; }
                case 48:
                    if (i2 != i12) { block = 50; continue; }
                case 49:
                    block = 51; continue;
                case 50:
                    o0 = "Unexpected value";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 51:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 - i13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i8;
                    return i8;
                case 52:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i5;
                    return i5;
                case 53:
                    i0 = 9;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
                case 54:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "JsonReader is closed";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 55:
                    i1 = i1 - i13;
                    ((int[]) o0)[i1] = i11;
                    i0 = 125;
                    if (i2 != i14) { block = 62; continue; }
                case 56:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i13);
                    if (i1 == i10) { block = 62; continue; }
                case 57:
                    if (i1 == i9) { block = 61; continue; }
                case 58:
                    if (i1 != i0) { block = 60; continue; }
                case 59:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i12;
                    return i12;
                case 60:
                    o0 = "Unterminated object";
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o0);
                    throw (Throwable) o0;
                case 61:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                case 62:
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).f0(i13);
                    if (i1 == i4) { block = 72; continue; }
                case 63:
                    if (i1 == i3) { block = 71; continue; }
                case 64:
                    o3 = "Expected name";
                    if (i1 == i0) { block = 68; continue; }
                case 65:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 - i13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    i0 = (char) i1;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).N(i0);
                    if (i0 == 0) { block = 67; continue; }
                case 66:
                    i0 = 14;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
                case 67:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o3);
                    throw (Throwable) o0;
                case 68:
                    if (i2 == i14) { block = 70; continue; }
                case 69:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i12;
                    return i12;
                case 70:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(o3);
                    throw (Throwable) o0;
                case 71:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    i0 = 12;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
                case 72:
                    i0 = 13;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return i0;
            }
        }
    }

    /** p0(C)Ljava/lang/String; */
    public static Object p0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                case 2:
                    i4 = i3;
                    i3 = i2;
                case 3:
                    i5 = 16;
                    i6 = 1;
                    if (i2 >= i4) { block = 15; continue; }
                case 4:
                    i7 = i2 + 1;
                    i2 = ((char[]) o0)[i2];
                    if (i2 != arg1) { block = 8; continue; }
                case 5:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i7;
                    i7 = i7 - i3;
                    i7 = i7 - i6;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    oA1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) oA1).$init(o0, i3, i7);
                    return oA1;
                case 7:
                    ((api.java.lang.StringBuilder) o1).append$2(o0, i3, i7);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return oA1;
                case 8:
                    i8 = 92;
                    if (i2 != i8) { block = 12; continue; }
                case 9:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i7;
                    i7 = i7 - i3;
                    i2 = i7 + -1;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i7 = i7 * 2;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i4 = api.java.lang.Math.max(i7, i5);
                    ((api.java.lang.StringBuilder) o1).$init(i4);
                case 11:
                    ((api.java.lang.StringBuilder) o1).append$2(o0, i3, i2);
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).P0();
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    block = 2; continue;
                case 12:
                    i5 = 10;
                    if (i2 != i5) { block = 14; continue; }
                case 13:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).m;
                    i2 = i2 + i6;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).m = i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).n = i7;
                case 14:
                    i2 = i7;
                    block = 3; continue;
                case 15:
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    i1 = i2 - i3;
                    i1 = i1 * 2;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    i1 = api.java.lang.Math.max(i1, i5);
                    ((api.java.lang.StringBuilder) o4).$init(i1);
                    o1 = o4;
                case 17:
                    i4 = i2 - i3;
                    ((api.java.lang.StringBuilder) o1).append$2(o0, i3, i4);
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i2;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i6);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    oA1 = "Unterminated string";
                    oA1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).U0(oA1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** peek()Lio/sentry/vendor/gson/stream/b; */
    public static Object peek(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    switch (i0) {
                        case 1: block = 13; continue;
                        case 2: block = 12; continue;
                        case 3: block = 11; continue;
                        case 4: block = 10; continue;
                        case 5: block = 9; continue;
                        case 6: block = 9; continue;
                        case 7: block = 8; continue;
                        case 8: block = 7; continue;
                        case 9: block = 7; continue;
                        case 10: block = 7; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 6; continue;
                        case 14: block = 6; continue;
                        case 15: block = 5; continue;
                        case 16: block = 5; continue;
                        case 17: block = 4; continue;
                    }
                case 3:
                    o0 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_DOCUMENT;
                    return o0;
                case 5:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NUMBER;
                    return o0;
                case 6:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    return o0;
                case 7:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.STRING;
                    return o0;
                case 8:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.NULL;
                    return o0;
                case 9:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BOOLEAN;
                    return o0;
                case 10:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_ARRAY;
                    return o0;
                case 11:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_ARRAY;
                    return o0;
                case 12:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.END_OBJECT;
                    return o0;
                case 13:
                    o0 = api.io.sentry.vendor.gson.stream.JsonToken.BEGIN_OBJECT;
                    return o0;
            }
        }
    }

    /** s()Ljava/lang/String; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 10;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).s0();
                    block = 14; continue;
                case 4:
                    i1 = 8;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 39;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    block = 14; continue;
                case 6:
                    i1 = 9;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    i0 = 34;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p0(i0);
                    block = 14; continue;
                case 8:
                    i1 = 11;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).r;
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).r = o1;
                    block = 14; continue;
                case 10:
                    i1 = 15;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    l0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p;
                    o0 = api.java.lang.Long.$toString(l0);
                    block = 14; continue;
                case 12:
                    i1 = 16;
                    if (i0 != i1) { block = 15; continue; }
                case 13:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    ((api.java.lang.String) o0).$init(o1, i2, i3);
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    i1 = i1 + i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i1;
                case 14:
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i1;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i2 + -1;
                    i3 = ((int[]) o1)[i2];
                    i3 = i3 + 1;
                    ((int[]) o1)[i2] = i3;
                    return o0;
                case 15:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a string but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s0()Ljava/lang/String; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = i1;
                case 2:
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i4 = i3 + i2;
                    i5 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    if (i4 >= i5) { block = 19; continue; }
                case 3:
                    o4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i3 = i3 + i2;
                    i3 = ((char[]) o4)[i3];
                    i4 = 9;
                    if (i3 == i4) { block = 22; continue; }
                case 4:
                    i4 = 10;
                    if (i3 == i4) { block = 22; continue; }
                case 5:
                    i4 = 12;
                    if (i3 == i4) { block = 22; continue; }
                case 6:
                    i4 = 13;
                    if (i3 == i4) { block = 22; continue; }
                case 7:
                    i4 = 32;
                    if (i3 == i4) { block = 22; continue; }
                case 8:
                    i4 = 35;
                    if (i3 == i4) { block = 18; continue; }
                case 9:
                    i4 = 44;
                    if (i3 == i4) { block = 22; continue; }
                case 10:
                    i4 = 47;
                    if (i3 == i4) { block = 18; continue; }
                case 11:
                    i4 = 61;
                    if (i3 == i4) { block = 18; continue; }
                case 12:
                    i4 = 123;
                    if (i3 == i4) { block = 22; continue; }
                case 13:
                    i4 = 125;
                    if (i3 == i4) { block = 22; continue; }
                case 14:
                    i4 = 58;
                    if (i3 == i4) { block = 22; continue; }
                case 15:
                    i4 = 59;
                    if (i3 == i4) { block = 18; continue; }
                case 16:
                    switch (i3) {
                        case 91: block = 22; continue;
                        case 92: block = 18; continue;
                        case 93: block = 22; continue;
                    }
                case 17:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 18:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).i();
                    block = 22; continue;
                case 19:
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i3) { block = 23; continue; }
                case 20:
                    i3 = i2 + 1;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i3);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    block = 2; continue;
                case 22:
                    i1 = i2;
                    block = 26; continue;
                case 23:
                    if (o0 != null) { block = 25; continue; }
                case 24:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i3 = 16;
                    i3 = api.java.lang.Math.max(i2, i3);
                    ((api.java.lang.StringBuilder) o0).$init(i3);
                case 25:
                    o3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i4 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    ((api.java.lang.StringBuilder) o0).append$2(o3, i4, i2);
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = i3 + i2;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i3;
                    i2 = 1;
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i2);
                    if (i2 != 0) { block = 1; continue; }
                case 26:
                    if (o0 != null) { block = 28; continue; }
                case 27:
                    o0 = api.java.lang.String.$allocate();
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    ((api.java.lang.String) o0).$init(o2, i3, i1);
                    block = 29; continue;
                case 28:
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    ((api.java.lang.StringBuilder) o0).append$2(o2, i3, i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 29:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i2 = i2 + i1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i2;
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 2:
                    i1 = 4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i1 = i0 + -1;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i1;
                    o1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i0 = i0 + -2;
                    i2 = ((int[]) o1)[i0];
                    i2 = i2 + 1;
                    ((int[]) o1)[i0] = i2;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected END_ARRAY but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).peek();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).R();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).o;
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).p();
                case 3:
                    i3 = 3;
                    i4 = 1;
                    if (i2 != i3) { block = 6; continue; }
                case 4:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).I0(i4);
                case 5:
                    i1 = i1 + 1;
                    block = 27; continue;
                case 6:
                    if (i2 != i4) { block = 8; continue; }
                case 7:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).I0(i3);
                    block = 5; continue;
                case 8:
                    i3 = 4;
                    if (i2 != i3) { block = 11; continue; }
                case 9:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i2 - i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i2;
                case 10:
                    i1 = i1 + -1;
                    block = 27; continue;
                case 11:
                    i3 = 2;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i2 - i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).t = i2;
                    block = 10; continue;
                case 13:
                    i3 = 14;
                    if (i2 == i3) { block = 26; continue; }
                case 14:
                    i3 = 10;
                    if (i2 != i3) { block = 16; continue; }
                case 15:
                    block = 26; continue;
                case 16:
                    i3 = 8;
                    if (i2 == i3) { block = 25; continue; }
                case 17:
                    i3 = 12;
                    if (i2 != i3) { block = 19; continue; }
                case 18:
                    block = 25; continue;
                case 19:
                    i3 = 9;
                    if (i2 == i3) { block = 24; continue; }
                case 20:
                    i3 = 13;
                    if (i2 != i3) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    i3 = 16;
                    if (i2 != i3) { block = 27; continue; }
                case 23:
                    i2 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i3 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).q;
                    i2 = i2 + i3;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i2;
                    block = 27; continue;
                case 24:
                    i2 = 34;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).Q0(i2);
                    block = 27; continue;
                case 25:
                    i2 = 39;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).Q0(i2);
                    block = 27; continue;
                case 26:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).T0();
                case 27:
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i0;
                    if (i1 != 0) { block = 1; continue; }
                case 28:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).v;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).t;
                    i2 = i1 + -1;
                    i3 = ((int[]) o0)[i2];
                    i3 = i3 + i4;
                    ((int[]) o0)[i2] = i3;
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).u;
                    i1 = i1 - i4;
                    o2 = "null";
                    ((Object[]) o0)[i1] = o2;
                    return;
            }
        }
    }

    /** x0()I */
    public static int x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = ((char[]) o0)[i1];
                    i1 = 116;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 84;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    i1 = 102;
                    if (i0 == i1) { block = 11; continue; }
                case 4:
                    i1 = 70;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i1 = 110;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 78;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    return i2;
                case 10:
                    o0 = "null";
                    o1 = "NULL";
                    i3 = 7;
                    block = 13; continue;
                case 11:
                    o0 = "false";
                    o1 = "FALSE";
                    i3 = 6;
                    block = 13; continue;
                case 12:
                    o0 = "true";
                    o1 = "TRUE";
                    i3 = 5;
                case 13:
                    i4 = ((api.java.lang.String) o0).length();
                    i5 = 1;
                case 14:
                    if (i5 >= i4) { block = 22; continue; }
                case 15:
                    i6 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i6 = i6 + i5;
                    i7 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    if (i6 < i7) { block = 18; continue; }
                case 16:
                    i6 = i5 + 1;
                    i6 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i6);
                    if (i6 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o6 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i7 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i7 = i7 + i5;
                    i6 = ((char[]) o6)[i7];
                    i7 = ((api.java.lang.String) o0).charAt(i5);
                    if (i6 == i7) { block = 21; continue; }
                case 19:
                    i7 = ((api.java.lang.String) o1).charAt(i5);
                    if (i6 == i7) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    i5 = i5 + 1;
                    block = 14; continue;
                case 22:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 + i4;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).l;
                    if (i0 < i1) { block = 24; continue; }
                case 23:
                    i0 = i4 + 1;
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).D(i0);
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    o0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).j;
                    i1 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i1 = i1 + i4;
                    i0 = ((char[]) o0)[i1];
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).N(i0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    i0 = ((api.io.sentry.vendor.gson.stream.JsonReader) self).k;
                    i0 = i0 + i4;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).k = i0;
                    ((api.io.sentry.vendor.gson.stream.JsonReader) self).o = i3;
                    return i3;
            }
        }
    }
}
