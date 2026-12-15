package lowered.X5;

/** JsonUtf8Reader.java (X5.e) */
public final class JsonUtf8Reader {
    /** LZ8/e; */
    public static Object u;
    /** LZ8/e; */
    public static Object v;
    /** LZ8/e; */
    public static Object w;
    /** LZ8/e; */
    public static Object x;
    /** LZ8/e; */
    public static Object y;
    /** LZ8/d; */
    public Object o;
    /** LZ8/b; */
    public Object p;
    public int q;
    public long r;
    public int s;
    public String t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "\'\\";
        o0 = api.Z8.ByteString.e(o0);
        api.X5.JsonUtf8Reader.u = o0;
        o0 = "\"\\";
        o0 = api.Z8.ByteString.e(o0);
        api.X5.JsonUtf8Reader.v = o0;
        o0 = "{}[]:, \n\t\r\u000c/\\;#=";
        o0 = api.Z8.ByteString.e(o0);
        api.X5.JsonUtf8Reader.w = o0;
        o0 = "\n\r";
        o0 = api.Z8.ByteString.e(o0);
        api.X5.JsonUtf8Reader.x = o0;
        o0 = "*/";
        o0 = api.Z8.ByteString.e(o0);
        api.X5.JsonUtf8Reader.y = o0;
        return;
    }

    /** <init>(LZ8/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.X5.JsonUtf8Reader) self).o = arg1;
                    arg1 = ((api.Z8.BufferedSource) arg1).t();
                    ((api.X5.JsonUtf8Reader) self).p = arg1;
                    iA1 = 6;
                    ((api.X5.JsonReader) self).N(iA1);
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "source == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E0(I)Z */
    public static int E0(Object self, int arg1) throws Throwable {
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
                    ((api.X5.JsonUtf8Reader) self).p0();
                case 16:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** I0(Z)I */
    public static int I0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = i0;
                case 2:
                    o2 = ((api.X5.JsonUtf8Reader) self).o;
                    i3 = i1 + 1;
                    l4 = (long) i3;
                    i2 = ((api.Z8.BufferedSource) o2).l(l4);
                    if (i2 == 0) { block = 22; continue; }
                case 3:
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    l4 = (long) i1;
                    i2 = ((api.Z8.Buffer) o2).K(l4);
                    i4 = 10;
                    if (i2 == i4) { block = 21; continue; }
                case 4:
                    i4 = 32;
                    if (i2 == i4) { block = 21; continue; }
                case 5:
                    i4 = 13;
                    if (i2 == i4) { block = 21; continue; }
                case 6:
                    i4 = 9;
                    if (i2 != i4) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    o3 = ((api.X5.JsonUtf8Reader) self).p;
                    l4 = (long) i1;
                    ((api.Z8.Buffer) o3).skip(l4);
                    i1 = 47;
                    if (i2 != i1) { block = 18; continue; }
                case 9:
                    o3 = ((api.X5.JsonUtf8Reader) self).o;
                    l4 = 2L;
                    i3 = ((api.Z8.BufferedSource) o3).l(l4);
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    o3 = ((api.X5.JsonUtf8Reader) self).p;
                    l4 = 1L;
                    i3 = ((api.Z8.Buffer) o3).K(l4);
                    i4 = 42;
                    if (i3 == i4) { block = 15; continue; }
                case 12:
                    if (i3 == i1) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o1).readByte();
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o1).readByte();
                    ((api.X5.JsonUtf8Reader) self).W0();
                    block = 1; continue;
                case 15:
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o1).readByte();
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = ((api.X5.JsonUtf8Reader) self).V0();
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    block = 1; continue;
                case 17:
                    oA1 = "Unterminated comment";
                    oA1 = ((api.X5.JsonReader) self).l0(oA1);
                    throw (Throwable) oA1;
                case 18:
                    i1 = 35;
                    if (i2 != i1) { block = 20; continue; }
                case 19:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    ((api.X5.JsonUtf8Reader) self).W0();
                    block = 1; continue;
                case 20:
                    return i2;
                case 21:
                    i1 = i3;
                    block = 2; continue;
                case 22:
                    if (arg1 != 0) { block = 24; continue; }
                case 23:
                    arg1 = -1;
                    return arg1;
                case 24:
                    oA1 = api.java.io.EOFException.$allocate();
                    o0 = "End of input";
                    ((api.java.io.EOFException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** K()LX5/c$b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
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
                        case 15: block = 6; continue;
                        case 16: block = 5; continue;
                        case 17: block = 5; continue;
                        case 18: block = 4; continue;
                    }
                case 3:
                    o0 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    o0 = api.X5.JsonReader$b.END_DOCUMENT;
                    return o0;
                case 5:
                    o0 = api.X5.JsonReader$b.NUMBER;
                    return o0;
                case 6:
                    o0 = api.X5.JsonReader$b.NAME;
                    return o0;
                case 7:
                    o0 = api.X5.JsonReader$b.STRING;
                    return o0;
                case 8:
                    o0 = api.X5.JsonReader$b.NULL;
                    return o0;
                case 9:
                    o0 = api.X5.JsonReader$b.BOOLEAN;
                    return o0;
                case 10:
                    o0 = api.X5.JsonReader$b.END_ARRAY;
                    return o0;
                case 11:
                    o0 = api.X5.JsonReader$b.BEGIN_ARRAY;
                    return o0;
                case 12:
                    o0 = api.X5.JsonReader$b.END_OBJECT;
                    return o0;
                case 13:
                    o0 = api.X5.JsonReader$b.BEGIN_OBJECT;
                    return o0;
            }
        }
    }

    /** O()D */
    public static double O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 16;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    l0 = ((api.X5.JsonUtf8Reader) self).r;
                    l0 = Double.doubleToRawLongBits((double) l0);
                    return Double.longBitsToDouble(l0);
                case 4:
                    i1 = 17;
                    o3 = "Expected a double but was ";
                    i4 = 11;
                    o5 = " at path ";
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    i1 = ((api.X5.JsonUtf8Reader) self).s;
                    l6 = (long) i1;
                    o0 = ((api.Z8.Buffer) o0).r(l6);
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    block = 13; continue;
                case 6:
                    i1 = 9;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    o0 = api.X5.JsonUtf8Reader.v;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    block = 13; continue;
                case 8:
                    i1 = 8;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o0 = api.X5.JsonUtf8Reader.u;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    block = 13; continue;
                case 10:
                    i1 = 10;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    o0 = ((api.X5.JsonUtf8Reader) self).Q0();
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    block = 13; continue;
                case 12:
                    if (i0 != i4) { block = 22; continue; }
                case 13:
                    ((api.X5.JsonUtf8Reader) self).q = i4;
                case 14:
                    try {
                        o0 = ((api.X5.JsonUtf8Reader) self).t;
                        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 15:
                    i3 = ((api.X5.JsonReader) self).l;
                    if (i3 != 0) { block = 20; continue; }
                case 16:
                    i3 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l0));
                    if (i3 != 0) { block = 19; continue; }
                case 17:
                    i3 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(l0));
                    if (i3 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o2 = api.X5.JsonEncodingException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "JSON forbids NaN and infinities: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(Double.longBitsToDouble(l0));
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o0 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.X5.JsonEncodingException) o2).$init(o0);
                    throw (Throwable) o2;
                case 20:
                    i3 = 0;
                    o3 = null;
                    ((api.X5.JsonUtf8Reader) self).t = o3;
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o2 = ((api.X5.JsonReader) self).k;
                    i3 = ((api.X5.JsonReader) self).e;
                    i3 = i3 + -1;
                    i4 = ((int[]) o2)[i3];
                    i4 = i4 + 1;
                    ((int[]) o2)[i3] = i4;
                    return Double.longBitsToDouble(l0);
                case 21:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonUtf8Reader) self).t;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 22:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** P0(LZ8/e;)Ljava/lang/String; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.X5.JsonUtf8Reader) self).o;
                    l1 = ((api.Z8.BufferedSource) o1).W(arg1);
                    l3 = -1L;
                    i3 = Long.compare(l1, l3);
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.X5.JsonUtf8Reader) self).p;
                    i3 = ((api.Z8.Buffer) o3).K(l1);
                    i4 = 92;
                    if (i3 != i4) { block = 6; continue; }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                case 5:
                    o3 = ((api.X5.JsonUtf8Reader) self).p;
                    o1 = ((api.Z8.Buffer) o3).r(l1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = ((api.X5.JsonUtf8Reader) self).T0();
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    block = 1; continue;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.X5.JsonUtf8Reader) self).p;
                    arg1 = ((api.Z8.Buffer) arg1).r(l1);
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o0).readByte();
                    return arg1;
                case 8:
                    arg1 = ((api.X5.JsonUtf8Reader) self).p;
                    arg1 = ((api.Z8.Buffer) arg1).r(l1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) arg1).readByte();
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 9:
                    arg1 = "Unterminated string";
                    arg1 = ((api.X5.JsonReader) self).l0(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q0()Ljava/lang/String; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    o1 = api.X5.JsonUtf8Reader.w;
                    l0 = ((api.Z8.BufferedSource) o0).W(o1);
                    l2 = -1L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    o0 = ((api.Z8.Buffer) o2).r(l0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    o0 = ((api.Z8.Buffer) o0).T0();
                case 3:
                    return o0;
            }
        }
    }

    /** R(LX5/c$a;)I */
    public static int R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 12;
                    i2 = -1;
                    if (i0 < i1) { block = 12; continue; }
                case 3:
                    i1 = 15;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    o0 = ((api.X5.JsonUtf8Reader) self).t;
                    iA1 = ((api.X5.JsonUtf8Reader) self).x0(o0, arg1);
                    return iA1;
                case 7:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    o3 = ((api.X5.JsonReader$a) arg1).b;
                    i0 = ((api.Z8.BufferedSource) o0).y(o3);
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    i1 = 0;
                    o1 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i1;
                    o1 = ((api.X5.JsonReader) self).j;
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 + -1;
                    arg1 = ((api.X5.JsonReader$a) arg1).a;
                    arg1 = ((Object[]) arg1)[i0];
                    ((Object[]) o1)[i2] = arg1;
                    return i0;
                case 9:
                    o0 = ((api.X5.JsonReader) self).j;
                    i3 = ((api.X5.JsonReader) self).e;
                    i3 = i3 + -1;
                    o0 = ((Object[]) o0)[i3];
                    o3 = ((api.X5.JsonUtf8Reader) self).a0();
                    iA1 = ((api.X5.JsonUtf8Reader) self).x0(o3, arg1);
                    if (iA1 != i2) { block = 11; continue; }
                case 10:
                    ((api.X5.JsonUtf8Reader) self).q = i1;
                    ((api.X5.JsonUtf8Reader) self).t = o3;
                    o1 = ((api.X5.JsonReader) self).j;
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 + -1;
                    ((Object[]) o1)[i2] = o0;
                case 11:
                    return iA1;
                case 12:
                    return i2;
            }
        }
    }

    /** R0()I */
    public static int R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    l1 = 0L;
                    i0 = ((api.Z8.Buffer) o0).K(l1);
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
                    if (i5 >= i4) { block = 21; continue; }
                case 15:
                    o6 = ((api.X5.JsonUtf8Reader) self).o;
                    i7 = i5 + 1;
                    l8 = (long) i7;
                    i6 = ((api.Z8.BufferedSource) o6).l(l8);
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    return i2;
                case 17:
                    o6 = ((api.X5.JsonUtf8Reader) self).p;
                    l8 = (long) i5;
                    i6 = ((api.Z8.Buffer) o6).K(l8);
                    i8 = ((api.java.lang.String) o0).charAt(i5);
                    if (i6 == i8) { block = 20; continue; }
                case 18:
                    i5 = ((api.java.lang.String) o1).charAt(i5);
                    if (i6 == i5) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i5 = i7;
                    block = 14; continue;
                case 21:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    i1 = i4 + 1;
                    l5 = (long) i1;
                    i0 = ((api.Z8.BufferedSource) o0).l(l5);
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    l5 = (long) i4;
                    i0 = ((api.Z8.Buffer) o0).K(l5);
                    i0 = ((api.X5.JsonUtf8Reader) self).E0(i0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    l1 = (long) i4;
                    ((api.Z8.Buffer) o0).skip(l1);
                    ((api.X5.JsonUtf8Reader) self).q = i3;
                    return i3;
            }
        }
    }

    /** S0()I */
    public static int S0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l8 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    l8 = l1;
                    i5 = i3;
                    i6 = i5;
                    i10 = i6;
                    i7 = i4;
                case 1:
                    o11 = ((api.X5.JsonUtf8Reader) o0).o;
                    i12 = i5 + 1;
                    l13 = (long) i12;
                    i11 = ((api.Z8.BufferedSource) o11).l(l13);
                    i15 = 2;
                    if (i11 != 0) { block = 3; continue; }
                case 2:
                    block = 31; continue;
                case 3:
                    o11 = ((api.X5.JsonUtf8Reader) o0).p;
                    l13 = (long) i5;
                    i11 = ((api.Z8.Buffer) o11).K(l13);
                    i13 = 43;
                    if (i11 == i13) { block = 61; continue; }
                case 4:
                    i13 = 69;
                    if (i11 == i13) { block = 56; continue; }
                case 5:
                    i13 = 101;
                    if (i11 == i13) { block = 56; continue; }
                case 6:
                    i13 = 45;
                    if (i11 == i13) { block = 51; continue; }
                case 7:
                    i13 = 46;
                    i14 = 3;
                    if (i11 == i13) { block = 48; continue; }
                case 8:
                    i13 = 48;
                    if (i11 < i13) { block = 30; continue; }
                case 9:
                    i13 = 57;
                    if (i11 <= i13) { block = 11; continue; }
                case 10:
                    block = 30; continue;
                case 11:
                    if (i6 == i4) { block = 29; continue; }
                case 12:
                    if (i6 != 0) { block = 14; continue; }
                case 13:
                    block = 29; continue;
                case 14:
                    if (i6 != i15) { block = 24; continue; }
                case 15:
                    i5 = Long.compare(l8, l1);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    return i3;
                case 17:
                    l13 = 10L;
                    l13 = l13 * l8;
                    i11 = i11 + -48;
                    l4 = (long) i11;
                    l13 = l13 - l4;
                    l4 = -922337203685477580L;
                    i4 = Long.compare(l8, l4);
                    if (i4 > 0) { block = 22; continue; }
                case 18:
                    if (i4 != 0) { block = 21; continue; }
                case 19:
                    i4 = Long.compare(l13, l8);
                    if (i4 >= 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i4 = i3;
                    block = 23; continue;
                case 22:
                    i4 = 1;
                case 23:
                    i7 = i7 & i4;
                    l8 = l13;
                    block = 63; continue;
                case 24:
                    if (i6 != i14) { block = 26; continue; }
                case 25:
                    i6 = 4;
                    block = 63; continue;
                case 26:
                    i4 = 5;
                    if (i6 == i4) { block = 28; continue; }
                case 27:
                    i4 = 6;
                    if (i6 != i4) { block = 63; continue; }
                case 28:
                    i6 = 7;
                    block = 63; continue;
                case 29:
                    i11 = i11 + -48;
                    i4 = -i11;
                    l8 = (long) i4;
                    i6 = i15;
                    block = 63; continue;
                case 30:
                    i4 = ((api.X5.JsonUtf8Reader) o0).E0(i11);
                    if (i4 != 0) { block = 47; continue; }
                case 31:
                    if (i6 != i15) { block = 41; continue; }
                case 32:
                    if (i7 == 0) { block = 41; continue; }
                case 33:
                    l11 = -9223372036854775808L;
                    i4 = Long.compare(l8, l11);
                    if (i4 != 0) { block = 35; continue; }
                case 34:
                    if (i10 == 0) { block = 41; continue; }
                case 35:
                    i1 = Long.compare(l8, l1);
                    if (i1 != 0) { block = 37; continue; }
                case 36:
                    if (i10 != 0) { block = 41; continue; }
                case 37:
                    if (i10 == 0) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    l8 = -l8;
                case 40:
                    ((api.X5.JsonUtf8Reader) o0).r = l8;
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    l2 = (long) i5;
                    ((api.Z8.Buffer) o1).skip(l2);
                    i1 = 16;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 41:
                    if (i6 == i15) { block = 46; continue; }
                case 42:
                    i1 = 4;
                    if (i6 == i1) { block = 46; continue; }
                case 43:
                    i1 = 7;
                    if (i6 != i1) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    return i3;
                case 46:
                    ((api.X5.JsonUtf8Reader) o0).s = i5;
                    i1 = 17;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 47:
                    return i3;
                case 48:
                    if (i6 != i15) { block = 50; continue; }
                case 49:
                    i6 = i14;
                    block = 63; continue;
                case 50:
                    return i3;
                case 51:
                    i4 = 6;
                    if (i6 != 0) { block = 53; continue; }
                case 52:
                    i6 = 1;
                    i10 = 1;
                    block = 63; continue;
                case 53:
                    i5 = 5;
                    if (i6 != i5) { block = 55; continue; }
                case 54:
                    i6 = i4;
                    block = 63; continue;
                case 55:
                    return i3;
                case 56:
                    i5 = 5;
                    if (i6 == i15) { block = 60; continue; }
                case 57:
                    i4 = 4;
                    if (i6 != i4) { block = 59; continue; }
                case 58:
                    block = 60; continue;
                case 59:
                    return i3;
                case 60:
                    i6 = i5;
                    block = 63; continue;
                case 61:
                    i4 = 6;
                    i5 = 5;
                    if (i6 != i5) { block = 64; continue; }
                case 62:
                    block = 54; continue;
                case 63:
                    i5 = i12;
                    i4 = 1;
                    block = 1; continue;
                case 64:
                    return i3;
            }
        }
    }

    /** T0()C */
    public static int T0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    l1 = 1L;
                    i0 = ((api.Z8.BufferedSource) o0).l(l1);
                    if (i0 == 0) { block = 38; continue; }
                case 1:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    i0 = ((api.Z8.Buffer) o0).readByte();
                    i1 = 10;
                    if (i0 == i1) { block = 37; continue; }
                case 2:
                    i2 = 34;
                    if (i0 == i2) { block = 37; continue; }
                case 3:
                    i2 = 39;
                    if (i0 == i2) { block = 37; continue; }
                case 4:
                    i2 = 47;
                    if (i0 == i2) { block = 37; continue; }
                case 5:
                    i2 = 92;
                    if (i0 == i2) { block = 37; continue; }
                case 6:
                    i2 = 98;
                    if (i0 == i2) { block = 36; continue; }
                case 7:
                    i2 = 102;
                    if (i0 == i2) { block = 35; continue; }
                case 8:
                    i3 = 110;
                    if (i0 == i3) { block = 34; continue; }
                case 9:
                    i1 = 114;
                    if (i0 == i1) { block = 33; continue; }
                case 10:
                    i1 = 116;
                    if (i0 == i1) { block = 32; continue; }
                case 11:
                    i1 = 117;
                    if (i0 == i1) { block = 15; continue; }
                case 12:
                    i1 = ((api.X5.JsonReader) self).l;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i0 = (char) i0;
                    return i0;
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid escape sequence: \\";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = (char) i0;
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.X5.JsonReader) self).l0(o0);
                    throw (Throwable) o0;
                case 15:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    l3 = 4L;
                    i0 = ((api.Z8.BufferedSource) o0).l(l3);
                    if (i0 == 0) { block = 31; continue; }
                case 16:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 17:
                    i5 = 4;
                    if (i0 >= i5) { block = 30; continue; }
                case 18:
                    o5 = ((api.X5.JsonUtf8Reader) self).p;
                    l6 = (long) i0;
                    i5 = ((api.Z8.Buffer) o5).K(l6);
                    i1 = i1 << 4;
                    i1 = (char) i1;
                    i6 = 48;
                    if (i5 < i6) { block = 22; continue; }
                case 19:
                    i6 = 57;
                    if (i5 > i6) { block = 22; continue; }
                case 20:
                    i5 = i5 + -48;
                case 21:
                    i1 = i1 + i5;
                    i1 = (char) i1;
                    block = 28; continue;
                case 22:
                    i6 = 97;
                    if (i5 < i6) { block = 25; continue; }
                case 23:
                    if (i5 > i2) { block = 25; continue; }
                case 24:
                    i5 = i5 + -87;
                    block = 21; continue;
                case 25:
                    i6 = 65;
                    if (i5 < i6) { block = 29; continue; }
                case 26:
                    i6 = 70;
                    if (i5 > i6) { block = 29; continue; }
                case 27:
                    i5 = i5 + -55;
                    block = 21; continue;
                case 28:
                    i0 = i0 + 1;
                    block = 17; continue;
                case 29:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\\u";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.X5.JsonUtf8Reader) self).p;
                    o1 = ((api.Z8.Buffer) o1).r(l3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.X5.JsonReader) self).l0(o0);
                    throw (Throwable) o0;
                case 30:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    ((api.Z8.Buffer) o0).skip(l3);
                    return i1;
                case 31:
                    o0 = api.java.io.EOFException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unterminated escape sequence at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.EOFException) o0).$init(o1);
                    throw (Throwable) o0;
                case 32:
                    i0 = 9;
                    return i0;
                case 33:
                    i0 = 13;
                    return i0;
                case 34:
                    return i1;
                case 35:
                    i0 = 12;
                    return i0;
                case 36:
                    i0 = 8;
                    return i0;
                case 37:
                    i0 = (char) i0;
                    return i0;
                case 38:
                    o0 = "Unterminated escape sequence";
                    o0 = ((api.X5.JsonReader) self).l0(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** U0(LZ8/e;)V */
    public static void U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    l0 = ((api.Z8.BufferedSource) o0).W(arg1);
                    l2 = -1L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    i2 = ((api.Z8.Buffer) o2).K(l0);
                    i3 = 92;
                    l4 = 1L;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    l0 = l0 + l4;
                    ((api.Z8.Buffer) o2).skip(l0);
                    ((api.X5.JsonUtf8Reader) self).T0();
                    block = 0; continue;
                case 3:
                    arg1 = ((api.X5.JsonUtf8Reader) self).p;
                    l0 = l0 + l4;
                    ((api.Z8.Buffer) arg1).skip(l0);
                    return;
                case 4:
                    arg1 = "Unterminated string";
                    arg1 = ((api.X5.JsonReader) self).l0(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** V0()Z */
    public static int V0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    o1 = api.X5.JsonUtf8Reader.y;
                    l2 = ((api.Z8.BufferedSource) o0).G0(o1);
                    l4 = -1L;
                    i0 = Long.compare(l2, l4);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o4 = ((api.X5.JsonUtf8Reader) self).p;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.Z8.ByteString) o1).getSize();
                    l5 = (long) i1;
                    l2 = l2 + l5;
                    block = 6; continue;
                case 5:
                    l2 = ((api.Z8.Buffer) o4).getSize();
                case 6:
                    ((api.Z8.Buffer) o4).skip(l2);
                    return i0;
            }
        }
    }

    /** W0()V */
    public static void W0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    o1 = api.X5.JsonUtf8Reader.x;
                    l0 = ((api.Z8.BufferedSource) o0).W(o1);
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    l3 = -1L;
                    i3 = Long.compare(l0, l3);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    l3 = 1L;
                    l0 = l0 + l3;
                    block = 3; continue;
                case 2:
                    l0 = ((api.Z8.Buffer) o2).getSize();
                case 3:
                    ((api.Z8.Buffer) o2).skip(l0);
                    return;
            }
        }
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonReader) self).m;
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 3:
                    i1 = 14;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonUtf8Reader) self).X0();
                    block = 10; continue;
                case 5:
                    i1 = 13;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    o0 = api.X5.JsonUtf8Reader.v;
                    ((api.X5.JsonUtf8Reader) self).U0(o0);
                    block = 10; continue;
                case 7:
                    i1 = 12;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    o0 = api.X5.JsonUtf8Reader.u;
                    ((api.X5.JsonUtf8Reader) self).U0(o0);
                    block = 10; continue;
                case 9:
                    i1 = 15;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    o0 = ((api.X5.JsonReader) self).j;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 + -1;
                    o2 = "null";
                    ((Object[]) o0)[i1] = o2;
                    return;
                case 11:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a name but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 12:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot skip unexpected ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** X0()V */
    public static void X0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonUtf8Reader) self).o;
                    o1 = api.X5.JsonUtf8Reader.w;
                    l0 = ((api.Z8.BufferedSource) o0).W(o1);
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    l3 = -1L;
                    i3 = Long.compare(l0, l3);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    l0 = ((api.Z8.Buffer) o2).getSize();
                case 3:
                    ((api.Z8.Buffer) o2).skip(l0);
                    return;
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
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 14;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.X5.JsonUtf8Reader) self).Q0();
                    block = 10; continue;
                case 4:
                    i1 = 13;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.X5.JsonUtf8Reader.v;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    block = 10; continue;
                case 6:
                    i1 = 12;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    o0 = api.X5.JsonUtf8Reader.u;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    block = 10; continue;
                case 8:
                    i1 = 15;
                    if (i0 != i1) { block = 11; continue; }
                case 9:
                    o0 = ((api.X5.JsonUtf8Reader) self).t;
                case 10:
                    i1 = 0;
                    o1 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i1;
                    o1 = ((api.X5.JsonReader) self).j;
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 + -1;
                    ((Object[]) o1)[i2] = o0;
                    return o0;
                case 11:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a name but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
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
        ((api.X5.JsonUtf8Reader) self).q = i0;
        o1 = ((api.X5.JsonReader) self).i;
        i2 = 8;
        ((int[]) o1)[i0] = i2;
        i0 = 1;
        ((api.X5.JsonReader) self).e = i0;
        o0 = ((api.X5.JsonUtf8Reader) self).p;
        ((api.Z8.Buffer) o0).f();
        o0 = ((api.X5.JsonUtf8Reader) self).o;
        ((api.Z8.Source) o0).close();
        return;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 16;
                    i2 = 0;
                    o2 = null;
                    o3 = " at path ";
                    o4 = "Expected an int but was ";
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    l0 = ((api.X5.JsonUtf8Reader) self).r;
                    i5 = (int) l0;
                    l6 = (long) i5;
                    i0 = Long.compare(l0, l6);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return i5;
                case 5:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    l4 = ((api.X5.JsonUtf8Reader) self).r;
                    ((api.java.lang.StringBuilder) o1).append(l4);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    i1 = 17;
                    i5 = 11;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    i1 = ((api.X5.JsonUtf8Reader) self).s;
                    l6 = (long) i1;
                    o0 = ((api.Z8.Buffer) o0).r(l6);
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    block = 20; continue;
                case 8:
                    i1 = 9;
                    if (i0 == i1) { block = 14; continue; }
                case 9:
                    i6 = 8;
                    if (i0 != i6) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    if (i0 != i5) { block = 13; continue; }
                case 12:
                    block = 20; continue;
                case 13:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    o0 = api.X5.JsonUtf8Reader.v;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    block = 17; continue;
                case 16:
                    o0 = api.X5.JsonUtf8Reader.u;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                case 17:
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                case 18:
                    try {
                        i0 = api.java.lang.Integer.parseInt(o0);
                        ((api.X5.JsonUtf8Reader) self).q = i2;
                        o1 = ((api.X5.JsonReader) self).k;
                        i6 = ((api.X5.JsonReader) self).e;
                        i6 = i6 + -1;
                        i7 = ((int[]) o1)[i6];
                        i7 = i7 + 1;
                        ((int[]) o1)[i6] = i7;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    return i0;
                case 20:
                    ((api.X5.JsonUtf8Reader) self).q = i5;
                case 21:
                    try {
                        o0 = ((api.X5.JsonUtf8Reader) self).t;
                        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 22:
                    i5 = (int) Double.longBitsToDouble(l0);
                    l6 = Double.doubleToRawLongBits((double) i5);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).t = o0;
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 + -1;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + 1;
                    ((int[]) o0)[i1] = i2;
                    return i5;
                case 24:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.X5.JsonUtf8Reader) self).t;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 25:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.X5.JsonUtf8Reader) self).t;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.X5.JsonReader) self).N(i0);
                    o1 = ((api.X5.JsonReader) self).k;
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 - i0;
                    i0 = 0;
                    o0 = null;
                    ((int[]) o1)[i2] = i0;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    return;
                case 4:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected BEGIN_ARRAY but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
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
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.X5.JsonReader) self).e;
                    i2 = i0 + -1;
                    ((api.X5.JsonReader) self).e = i2;
                    o3 = ((api.X5.JsonReader) self).j;
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i2] = o4;
                    o2 = ((api.X5.JsonReader) self).k;
                    i0 = i0 - i1;
                    i1 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    ((int[]) o2)[i0] = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    return;
                case 4:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected END_OBJECT but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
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
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    ((api.X5.JsonReader) self).N(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    return;
                case 4:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected BEGIN_OBJECT but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.X5.JsonReader) self).e;
                    i1 = i0 + -1;
                    ((api.X5.JsonReader) self).e = i1;
                    o1 = ((api.X5.JsonReader) self).k;
                    i0 = i0 + -2;
                    i2 = ((int[]) o1)[i0];
                    i2 = i2 + 1;
                    ((int[]) o1)[i0] = i2;
                    i0 = 0;
                    o0 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    return;
                case 4:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected END_ARRAY but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = 18;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonReader) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "Use JsonReader.setLenient(true) to accept malformed JSON";
                    o0 = ((api.X5.JsonReader) self).l0(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** s()Ljava/lang/String; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 10;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.X5.JsonUtf8Reader) self).Q0();
                    block = 14; continue;
                case 4:
                    i1 = 9;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.X5.JsonUtf8Reader.v;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    block = 14; continue;
                case 6:
                    i1 = 8;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    o0 = api.X5.JsonUtf8Reader.u;
                    o0 = ((api.X5.JsonUtf8Reader) self).P0(o0);
                    block = 14; continue;
                case 8:
                    i1 = 11;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o0 = ((api.X5.JsonUtf8Reader) self).t;
                    i1 = 0;
                    o1 = null;
                    ((api.X5.JsonUtf8Reader) self).t = o1;
                    block = 14; continue;
                case 10:
                    i1 = 16;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    l0 = ((api.X5.JsonUtf8Reader) self).r;
                    o0 = api.java.lang.Long.$toString(l0);
                    block = 14; continue;
                case 12:
                    i1 = 17;
                    if (i0 != i1) { block = 15; continue; }
                case 13:
                    o0 = ((api.X5.JsonUtf8Reader) self).p;
                    i1 = ((api.X5.JsonUtf8Reader) self).s;
                    l1 = (long) i1;
                    o0 = ((api.Z8.Buffer) o0).r(l1);
                case 14:
                    i1 = 0;
                    o1 = null;
                    ((api.X5.JsonUtf8Reader) self).q = i1;
                    o1 = ((api.X5.JsonReader) self).k;
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 + -1;
                    i3 = ((int[]) o1)[i2];
                    i3 = i3 + 1;
                    ((int[]) o1)[i2] = i3;
                    return o0;
                case 15:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a string but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s0()I */
    public static int s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l7 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.X5.JsonReader) o0).i;
                    i2 = ((api.X5.JsonReader) o0).e;
                    i3 = i2 + -1;
                    i3 = ((int[]) o1)[i3];
                    i5 = 34;
                    i6 = 8;
                    l7 = 0L;
                    i9 = 3;
                    i10 = 93;
                    i11 = 7;
                    i12 = 59;
                    i13 = 44;
                    i14 = 4;
                    i15 = 2;
                    i4 = 1;
                    if (i3 != i4) { block = 2; continue; }
                case 1:
                    i2 = i2 - i4;
                    ((int[]) o1)[i2] = i15;
                    block = 26; continue;
                case 2:
                    if (i3 != i15) { block = 9; continue; }
                case 3:
                    i1 = ((api.X5.JsonUtf8Reader) o0).I0(i4);
                    o2 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o2).readByte();
                    if (i1 == i13) { block = 26; continue; }
                case 4:
                    if (i1 == i12) { block = 8; continue; }
                case 5:
                    if (i1 != i10) { block = 7; continue; }
                case 6:
                    ((api.X5.JsonUtf8Reader) o0).q = i14;
                    return i14;
                case 7:
                    o1 = "Unterminated array";
                    o1 = ((api.X5.JsonReader) o0).l0(o1);
                    throw (Throwable) o1;
                case 8:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    block = 26; continue;
                case 9:
                    i15 = 5;
                    if (i3 == i9) { block = 52; continue; }
                case 10:
                    if (i3 != i15) { block = 12; continue; }
                case 11:
                    block = 52; continue;
                case 12:
                    if (i3 != i14) { block = 19; continue; }
                case 13:
                    i2 = i2 - i4;
                    ((int[]) o1)[i2] = i15;
                    i1 = ((api.X5.JsonUtf8Reader) o0).I0(i4);
                    o2 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o2).readByte();
                    i2 = 58;
                    if (i1 == i2) { block = 26; continue; }
                case 14:
                    i2 = 61;
                    if (i1 != i2) { block = 18; continue; }
                case 15:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    o1 = ((api.X5.JsonUtf8Reader) o0).o;
                    l14 = 1L;
                    i1 = ((api.Z8.BufferedSource) o1).l(l14);
                    if (i1 == 0) { block = 26; continue; }
                case 16:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    i1 = ((api.Z8.Buffer) o1).K(l7);
                    i2 = 62;
                    if (i1 != i2) { block = 26; continue; }
                case 17:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    block = 26; continue;
                case 18:
                    o1 = "Expected \':\'";
                    o1 = ((api.X5.JsonReader) o0).l0(o1);
                    throw (Throwable) o1;
                case 19:
                    i14 = 6;
                    if (i3 != i14) { block = 21; continue; }
                case 20:
                    i2 = i2 - i4;
                    ((int[]) o1)[i2] = i11;
                    block = 26; continue;
                case 21:
                    if (i3 != i11) { block = 25; continue; }
                case 22:
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.X5.JsonUtf8Reader) o0).I0(i1);
                    i2 = -1;
                    if (i1 != i2) { block = 24; continue; }
                case 23:
                    i1 = 18;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 24:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    block = 26; continue;
                case 25:
                    if (i3 == i6) { block = 51; continue; }
                case 26:
                    i1 = ((api.X5.JsonUtf8Reader) o0).I0(i4);
                    if (i1 == i5) { block = 50; continue; }
                case 27:
                    i2 = 39;
                    if (i1 == i2) { block = 49; continue; }
                case 28:
                    if (i1 == i13) { block = 44; continue; }
                case 29:
                    if (i1 == i12) { block = 44; continue; }
                case 30:
                    i2 = 91;
                    if (i1 == i2) { block = 43; continue; }
                case 31:
                    if (i1 == i10) { block = 41; continue; }
                case 32:
                    i2 = 123;
                    if (i1 == i2) { block = 40; continue; }
                case 33:
                    i1 = ((api.X5.JsonUtf8Reader) self).R0();
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    return i1;
                case 35:
                    i1 = ((api.X5.JsonUtf8Reader) self).S0();
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    return i1;
                case 37:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    i1 = ((api.Z8.Buffer) o1).K(l7);
                    i1 = ((api.X5.JsonUtf8Reader) o0).E0(i1);
                    if (i1 == 0) { block = 39; continue; }
                case 38:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    i1 = 10;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 39:
                    o1 = "Expected value";
                    o1 = ((api.X5.JsonReader) o0).l0(o1);
                    throw (Throwable) o1;
                case 40:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    ((api.X5.JsonUtf8Reader) o0).q = i4;
                    return i4;
                case 41:
                    if (i3 != i4) { block = 44; continue; }
                case 42:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = 4;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 43:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    ((api.X5.JsonUtf8Reader) o0).q = i9;
                    return i9;
                case 44:
                    if (i3 == i4) { block = 48; continue; }
                case 45:
                    i1 = 2;
                    if (i3 != i1) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o1 = "Unexpected value";
                    o1 = ((api.X5.JsonReader) o0).l0(o1);
                    throw (Throwable) o1;
                case 48:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    ((api.X5.JsonUtf8Reader) o0).q = i11;
                    return i11;
                case 49:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    ((api.X5.JsonUtf8Reader) o0).q = i6;
                    return i6;
                case 50:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = 9;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 51:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "JsonReader is closed";
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 52:
                    i2 = i2 - i4;
                    i6 = 4;
                    ((int[]) o1)[i2] = i6;
                    i1 = 125;
                    if (i3 != i15) { block = 59; continue; }
                case 53:
                    i2 = ((api.X5.JsonUtf8Reader) o0).I0(i4);
                    o6 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o6).readByte();
                    if (i2 == i13) { block = 59; continue; }
                case 54:
                    if (i2 == i12) { block = 58; continue; }
                case 55:
                    if (i2 != i1) { block = 57; continue; }
                case 56:
                    i1 = 2;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 57:
                    o1 = "Unterminated object";
                    o1 = ((api.X5.JsonReader) o0).l0(o1);
                    throw (Throwable) o1;
                case 58:
                    ((api.X5.JsonUtf8Reader) self).p0();
                case 59:
                    i2 = ((api.X5.JsonUtf8Reader) o0).I0(i4);
                    if (i2 == i5) { block = 69; continue; }
                case 60:
                    i4 = 39;
                    if (i2 == i4) { block = 68; continue; }
                case 61:
                    o4 = "Expected name";
                    if (i2 == i1) { block = 65; continue; }
                case 62:
                    ((api.X5.JsonUtf8Reader) self).p0();
                    i1 = (char) i2;
                    i1 = ((api.X5.JsonUtf8Reader) o0).E0(i1);
                    if (i1 == 0) { block = 64; continue; }
                case 63:
                    i1 = 14;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 64:
                    o1 = ((api.X5.JsonReader) o0).l0(o4);
                    throw (Throwable) o1;
                case 65:
                    if (i3 == i15) { block = 67; continue; }
                case 66:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = 2;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 67:
                    o1 = ((api.X5.JsonReader) o0).l0(o4);
                    throw (Throwable) o1;
                case 68:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    ((api.X5.JsonUtf8Reader) self).p0();
                    i1 = 12;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
                case 69:
                    o1 = ((api.X5.JsonUtf8Reader) o0).p;
                    ((api.Z8.Buffer) o1).readByte();
                    i1 = 13;
                    ((api.X5.JsonUtf8Reader) o0).q = i1;
                    return i1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JsonReader(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X5.JsonUtf8Reader) self).o;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.X5.JsonUtf8Reader) self).s0();
                case 2:
                    i1 = 5;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 - i3;
                    i2 = ((int[]) o0)[i1];
                    i2 = i2 + i3;
                    ((int[]) o0)[i1] = i2;
                    return i3;
                case 4:
                    i1 = 6;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    ((api.X5.JsonUtf8Reader) self).q = i2;
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i1 = i1 - i3;
                    i4 = ((int[]) o0)[i1];
                    i4 = i4 + i3;
                    ((int[]) o0)[i1] = i4;
                    return i2;
                case 6:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected a boolean but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at path ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonReader) self).m;
                    if (i0 != 0) { block = 36; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    i2 = ((api.X5.JsonUtf8Reader) self).q;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.X5.JsonUtf8Reader) self).s0();
                case 4:
                    i3 = 3;
                    i4 = 1;
                    if (i2 != i3) { block = 7; continue; }
                case 5:
                    ((api.X5.JsonReader) self).N(i4);
                case 6:
                    i1 = i1 + 1;
                    block = 34; continue;
                case 7:
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    ((api.X5.JsonReader) self).N(i3);
                    block = 6; continue;
                case 9:
                    i3 = 4;
                    o5 = " at path ";
                    o6 = "Expected a value but was ";
                    if (i2 != i3) { block = 13; continue; }
                case 10:
                    i1 = i1 + -1;
                    if (i1 < 0) { block = 12; continue; }
                case 11:
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 - i4;
                    ((api.X5.JsonReader) self).e = i2;
                    block = 34; continue;
                case 12:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    i3 = 2;
                    if (i2 != i3) { block = 17; continue; }
                case 14:
                    i1 = i1 + -1;
                    if (i1 < 0) { block = 16; continue; }
                case 15:
                    i2 = ((api.X5.JsonReader) self).e;
                    i2 = i2 - i4;
                    ((api.X5.JsonReader) self).e = i2;
                    block = 34; continue;
                case 16:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 17:
                    i3 = 14;
                    if (i2 == i3) { block = 33; continue; }
                case 18:
                    i3 = 10;
                    if (i2 != i3) { block = 20; continue; }
                case 19:
                    block = 33; continue;
                case 20:
                    i3 = 9;
                    if (i2 == i3) { block = 32; continue; }
                case 21:
                    i3 = 13;
                    if (i2 != i3) { block = 23; continue; }
                case 22:
                    block = 32; continue;
                case 23:
                    i3 = 8;
                    if (i2 == i3) { block = 31; continue; }
                case 24:
                    i3 = 12;
                    if (i2 != i3) { block = 26; continue; }
                case 25:
                    block = 31; continue;
                case 26:
                    i3 = 17;
                    if (i2 != i3) { block = 28; continue; }
                case 27:
                    o2 = ((api.X5.JsonUtf8Reader) self).p;
                    i3 = ((api.X5.JsonUtf8Reader) self).s;
                    l5 = (long) i3;
                    ((api.Z8.Buffer) o2).skip(l5);
                    block = 34; continue;
                case 28:
                    i3 = 18;
                    if (i2 == i3) { block = 30; continue; }
                case 29:
                    block = 34; continue;
                case 30:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
                case 31:
                    o2 = api.X5.JsonUtf8Reader.u;
                    ((api.X5.JsonUtf8Reader) self).U0(o2);
                    block = 34; continue;
                case 32:
                    o2 = api.X5.JsonUtf8Reader.v;
                    ((api.X5.JsonUtf8Reader) self).U0(o2);
                    block = 34; continue;
                case 33:
                    ((api.X5.JsonUtf8Reader) self).X0();
                case 34:
                    ((api.X5.JsonUtf8Reader) self).q = i0;
                    if (i1 != 0) { block = 2; continue; }
                case 35:
                    o0 = ((api.X5.JsonReader) self).k;
                    i1 = ((api.X5.JsonReader) self).e;
                    i2 = i1 + -1;
                    i3 = ((int[]) o0)[i2];
                    i3 = i3 + i4;
                    ((int[]) o0)[i2] = i3;
                    o0 = ((api.X5.JsonReader) self).j;
                    i1 = i1 - i4;
                    o2 = "null";
                    ((Object[]) o0)[i1] = o2;
                    return;
                case 36:
                    o0 = api.X5.JsonDataException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot skip unexpected ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonUtf8Reader) self).K();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.X5.JsonReader) self).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X5.JsonDataException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** x0(Ljava/lang/String;LX5/c$a;)I */
    public static int x0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.JsonReader$a) arg2).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.X5.JsonReader$a) arg2).a;
                    o3 = ((Object[]) o3)[i2];
                    i3 = ((api.java.lang.String) arg1).$equals(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.X5.JsonUtf8Reader) self).q = i1;
                    arg2 = ((api.X5.JsonReader) self).j;
                    i0 = ((api.X5.JsonReader) self).e;
                    i0 = i0 + -1;
                    ((Object[]) arg2)[i0] = arg1;
                    return i2;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }
}
