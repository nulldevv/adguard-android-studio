package lowered.A5;

/** Encoder.java (A5.c) */
public final class Encoder {
    /** [I */
    public static int[] a;
    /** Ljava/nio/charset/Charset; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 96;
        o0 = new int[i0];
        ((int[]) o0)[0] = -1;
        ((int[]) o0)[1] = -1;
        ((int[]) o0)[2] = -1;
        ((int[]) o0)[3] = -1;
        ((int[]) o0)[4] = -1;
        ((int[]) o0)[5] = -1;
        ((int[]) o0)[6] = -1;
        ((int[]) o0)[7] = -1;
        ((int[]) o0)[8] = -1;
        ((int[]) o0)[9] = -1;
        ((int[]) o0)[10] = -1;
        ((int[]) o0)[11] = -1;
        ((int[]) o0)[12] = -1;
        ((int[]) o0)[13] = -1;
        ((int[]) o0)[14] = -1;
        ((int[]) o0)[15] = -1;
        ((int[]) o0)[16] = -1;
        ((int[]) o0)[17] = -1;
        ((int[]) o0)[18] = -1;
        ((int[]) o0)[19] = -1;
        ((int[]) o0)[20] = -1;
        ((int[]) o0)[21] = -1;
        ((int[]) o0)[22] = -1;
        ((int[]) o0)[23] = -1;
        ((int[]) o0)[24] = -1;
        ((int[]) o0)[25] = -1;
        ((int[]) o0)[26] = -1;
        ((int[]) o0)[27] = -1;
        ((int[]) o0)[28] = -1;
        ((int[]) o0)[29] = -1;
        ((int[]) o0)[30] = -1;
        ((int[]) o0)[31] = -1;
        ((int[]) o0)[32] = 36;
        ((int[]) o0)[33] = -1;
        ((int[]) o0)[34] = -1;
        ((int[]) o0)[35] = -1;
        ((int[]) o0)[36] = 37;
        ((int[]) o0)[37] = 38;
        ((int[]) o0)[38] = -1;
        ((int[]) o0)[39] = -1;
        ((int[]) o0)[40] = -1;
        ((int[]) o0)[41] = -1;
        ((int[]) o0)[42] = 39;
        ((int[]) o0)[43] = 40;
        ((int[]) o0)[44] = -1;
        ((int[]) o0)[45] = 41;
        ((int[]) o0)[46] = 42;
        ((int[]) o0)[47] = 43;
        ((int[]) o0)[48] = 0;
        ((int[]) o0)[49] = 1;
        ((int[]) o0)[50] = 2;
        ((int[]) o0)[51] = 3;
        ((int[]) o0)[52] = 4;
        ((int[]) o0)[53] = 5;
        ((int[]) o0)[54] = 6;
        ((int[]) o0)[55] = 7;
        ((int[]) o0)[56] = 8;
        ((int[]) o0)[57] = 9;
        ((int[]) o0)[58] = 44;
        ((int[]) o0)[59] = -1;
        ((int[]) o0)[60] = -1;
        ((int[]) o0)[61] = -1;
        ((int[]) o0)[62] = -1;
        ((int[]) o0)[63] = -1;
        ((int[]) o0)[64] = -1;
        ((int[]) o0)[65] = 10;
        ((int[]) o0)[66] = 11;
        ((int[]) o0)[67] = 12;
        ((int[]) o0)[68] = 13;
        ((int[]) o0)[69] = 14;
        ((int[]) o0)[70] = 15;
        ((int[]) o0)[71] = 16;
        ((int[]) o0)[72] = 17;
        ((int[]) o0)[73] = 18;
        ((int[]) o0)[74] = 19;
        ((int[]) o0)[75] = 20;
        ((int[]) o0)[76] = 21;
        ((int[]) o0)[77] = 22;
        ((int[]) o0)[78] = 23;
        ((int[]) o0)[79] = 24;
        ((int[]) o0)[80] = 25;
        ((int[]) o0)[81] = 26;
        ((int[]) o0)[82] = 27;
        ((int[]) o0)[83] = 28;
        ((int[]) o0)[84] = 29;
        ((int[]) o0)[85] = 30;
        ((int[]) o0)[86] = 31;
        ((int[]) o0)[87] = 32;
        ((int[]) o0)[88] = 33;
        ((int[]) o0)[89] = 34;
        ((int[]) o0)[90] = 35;
        ((int[]) o0)[91] = -1;
        ((int[]) o0)[92] = -1;
        ((int[]) o0)[93] = -1;
        ((int[]) o0)[94] = -1;
        ((int[]) o0)[95] = -1;
        api.A5.Encoder.a = o0;
        o0 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
        api.A5.Encoder.b = o0;
        return;
    }

    /** a(Ljava/lang/String;Lr5/a;Ljava/nio/charset/Charset;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).getBytes(arg3);
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 3; continue; }
                case 2:
                    i1 = ((byte[]) arg1)[i0];
                    i2 = 8;
                    ((api.r5.BitArray) arg2).c(i1, i2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;Lr5/a;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 9; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i2 = api.A5.Encoder.p(i2);
                    i3 = -1;
                    if (i2 == i3) { block = 8; continue; }
                case 3:
                    i4 = i1 + 1;
                    if (i4 >= i0) { block = 7; continue; }
                case 4:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i4 = api.A5.Encoder.p(i4);
                    if (i4 == i3) { block = 6; continue; }
                case 5:
                    i2 = i2 * 45;
                    i2 = i2 + i4;
                    i3 = 11;
                    ((api.r5.BitArray) arg2).c(i2, i3);
                    i1 = i1 + 2;
                    block = 1; continue;
                case 6:
                    arg1 = api.o5.WriterException.$allocate();
                    ((api.o5.WriterException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    i1 = 6;
                    ((api.r5.BitArray) arg2).c(i2, i1);
                    i1 = i4;
                    block = 1; continue;
                case 8:
                    arg1 = api.o5.WriterException.$allocate();
                    ((api.o5.WriterException) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Lz5/b;Lr5/a;Ljava/nio/charset/Charset;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A5.Encoder$a.a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA3 = 4;
                    if (i0 != iA3) { block = 5; continue; }
                case 4:
                    api.A5.Encoder.e(arg1, arg3);
                    block = 9; continue;
                case 5:
                    arg1 = api.o5.WriterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Invalid mode: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    api.A5.Encoder.a(arg1, arg3, arg4);
                    block = 9; continue;
                case 7:
                    api.A5.Encoder.b(arg1, arg3);
                    block = 9; continue;
                case 8:
                    api.A5.Encoder.h(arg1, arg3);
                case 9:
                    return;
            }
        }
    }

    /** d(Lr5/c;Lr5/a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        o0 = api.z5.Mode.ECI;
        i0 = ((api.z5.Mode) o0).getBits();
        i1 = 4;
        ((api.r5.BitArray) arg2).c(i0, i1);
        iA0 = ((api.r5.CharacterSetECI) arg1).getValue();
        i0 = 8;
        ((api.r5.BitArray) arg2).c(iA0, i0);
        return;
    }

    /** e(Ljava/lang/String;Lr5/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.StringUtils.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 % 2;
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 13; continue; }
                case 3:
                    i2 = ((byte[]) arg1)[i1];
                    i2 = i2 & 255;
                    i3 = i1 + 1;
                    i3 = ((byte[]) arg1)[i3];
                    i3 = i3 & 255;
                    i2 = i2 << 8;
                    i2 = i2 | i3;
                    i3 = 33088;
                    i4 = -1;
                    if (i2 < i3) { block = 6; continue; }
                case 4:
                    i5 = 40956;
                    if (i2 > i5) { block = 6; continue; }
                case 5:
                    i2 = i2 - i3;
                    block = 10; continue;
                case 6:
                    i3 = 57408;
                    if (i2 < i3) { block = 9; continue; }
                case 7:
                    i3 = 60351;
                    if (i2 > i3) { block = 9; continue; }
                case 8:
                    i3 = 49472;
                    block = 5; continue;
                case 9:
                    i2 = i4;
                case 10:
                    if (i2 == i4) { block = 12; continue; }
                case 11:
                    i3 = i2 >> 8;
                    i3 = i3 * 192;
                    i2 = i2 & 255;
                    i3 = i3 + i2;
                    i2 = 13;
                    ((api.r5.BitArray) arg2).c(i3, i2);
                    i1 = i1 + 2;
                    block = 2; continue;
                case 12:
                    arg1 = api.o5.WriterException.$allocate();
                    arg2 = "Invalid byte sequence";
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    return;
                case 14:
                    arg1 = api.o5.WriterException.$allocate();
                    arg2 = "Kanji byte size not even";
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(ILz5/c;Lz5/b;Lr5/a;)V */
    public static void f(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.z5.Mode) arg3).getCharacterCountBits(arg2);
                    iA2 = 1;
                    i0 = iA2 << iA1;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    ((api.r5.BitArray) arg4).c(arg1, iA1);
                    return;
                case 2:
                    arg2 = api.o5.WriterException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    oA0 = " is bigger than ";
                    ((api.java.lang.StringBuilder) arg4).append(oA0);
                    i0 = i0 - iA2;
                    ((api.java.lang.StringBuilder) arg4).append(i0);
                    oA0 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.o5.WriterException) arg2).$init(oA0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** g(Lz5/b;Lr5/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        iA0 = ((api.z5.Mode) arg1).getBits();
        i0 = 4;
        ((api.r5.BitArray) arg2).c(iA0, i0);
        return;
    }

    /** h(Ljava/lang/CharSequence;Lr5/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i2 = i2 + -48;
                    i3 = i1 + 2;
                    if (i3 >= i0) { block = 4; continue; }
                case 3:
                    i4 = i1 + 1;
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i4 = i4 + -48;
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i3);
                    i3 = i3 + -48;
                    i2 = i2 * 100;
                    i5 = 10;
                    i4 = i4 * i5;
                    i2 = i2 + i4;
                    i2 = i2 + i3;
                    ((api.r5.BitArray) arg2).c(i2, i5);
                    i1 = i1 + 3;
                    block = 1; continue;
                case 4:
                    i1 = i1 + 1;
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i1 = i1 + -48;
                    i2 = i2 * 10;
                    i2 = i2 + i1;
                    i1 = 7;
                    ((api.r5.BitArray) arg2).c(i2, i1);
                    i1 = i3;
                    block = 1; continue;
                case 6:
                    i3 = 4;
                    ((api.r5.BitArray) arg2).c(i2, i3);
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** i(Lz5/b;Lr5/a;Lr5/a;Lz5/c;)I */
    public static int i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0, iA1 = 0;
        iA1 = ((api.r5.BitArray) arg2).g();
        iA0 = ((api.z5.Mode) arg1).getCharacterCountBits(arg4);
        iA1 = iA1 + iA0;
        iA0 = ((api.r5.BitArray) arg3).g();
        iA1 = iA1 + iA0;
        return iA1;
    }

    /** j(LA5/b;)I */
    public static int j(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = api.A5.MaskUtil.a(arg1);
        i1 = api.A5.MaskUtil.c(arg1);
        i0 = i0 + i1;
        i1 = api.A5.MaskUtil.d(arg1);
        i0 = i0 + i1;
        iA0 = api.A5.MaskUtil.e(arg1);
        i0 = i0 + iA0;
        return i0;
    }

    /** k(Lr5/a;Lz5/a;Lz5/c;LA5/b;)I */
    public static int k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x7fffffff;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 8;
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    api.A5.MatrixUtil.a(arg1, arg2, arg3, i2, arg4);
                    i3 = api.A5.Encoder.j(arg4);
                    if (i3 >= i0) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    i0 = i3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** l(Ljava/lang/String;Ljava/nio/charset/Charset;)Lz5/b; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.StringUtils.b;
                    iA1 = ((api.java.nio.charset.Charset) o0).$equals(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = api.A5.Encoder.s(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.z5.Mode.KANJI;
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg2 = null;
                    i0 = iA1;
                    i1 = i0;
                case 4:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (iA1 >= i2) { block = 12; continue; }
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(iA1);
                    i3 = 48;
                    i4 = 1;
                    if (i2 < i3) { block = 8; continue; }
                case 6:
                    i3 = 57;
                    if (i2 > i3) { block = 8; continue; }
                case 7:
                    i1 = i4;
                    block = 10; continue;
                case 8:
                    i0 = api.A5.Encoder.p(i2);
                    i2 = -1;
                    if (i0 == i2) { block = 11; continue; }
                case 9:
                    i0 = i4;
                case 10:
                    iA1 = iA1 + 1;
                    block = 4; continue;
                case 11:
                    arg1 = api.z5.Mode.BYTE;
                    return arg1;
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.z5.Mode.ALPHANUMERIC;
                    return arg1;
                case 14:
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.z5.Mode.NUMERIC;
                    return arg1;
                case 16:
                    arg1 = api.z5.Mode.BYTE;
                    return arg1;
            }
        }
    }

    /** m(ILz5/a;)Lz5/c; */
    public static Object m(int arg1, Object arg2) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    i1 = 40;
                    if (i0 > i1) { block = 5; continue; }
                case 2:
                    o1 = api.z5.Version.e(i0);
                    i2 = api.A5.Encoder.v(arg1, o1, arg2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    oA0 = api.o5.WriterException.$allocate();
                    arg2 = "Data too big";
                    ((api.o5.WriterException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }

    /** n(Ljava/lang/String;Lz5/a;Ljava/util/Map;)LA5/g; */
    public static Object n(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    o2 = api.o5.EncodeHintType.GS1_FORMAT;
                    i3 = ((api.java.util.Map) arg3).containsKey(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Map) arg3).get(o2);
                    o2 = ((api.java.lang.Object) o2).$toString();
                    i2 = api.java.lang.Boolean.parseBoolean(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    if (arg3 == null) { block = 9; continue; }
                case 6:
                    o3 = api.o5.EncodeHintType.QR_COMPACT;
                    i4 = ((api.java.util.Map) arg3).containsKey(o3);
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o3 = ((api.java.util.Map) arg3).get(o3);
                    o3 = ((api.java.lang.Object) o3).$toString();
                    i3 = api.java.lang.Boolean.parseBoolean(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i3 = i1;
                    block = 10; continue;
                case 9:
                    i3 = i0;
                case 10:
                    o4 = api.A5.Encoder.b;
                    if (arg3 == null) { block = 13; continue; }
                case 11:
                    o5 = api.o5.EncodeHintType.CHARACTER_SET;
                    i5 = ((api.java.util.Map) arg3).containsKey(o5);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    i0 = i1;
                case 13:
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o1 = api.o5.EncodeHintType.CHARACTER_SET;
                    o1 = ((api.java.util.Map) arg3).get(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    o1 = api.java.nio.charset.Charset.forName(o1);
                    block = 16; continue;
                case 15:
                    o1 = o4;
                case 16:
                    if (i3 == 0) { block = 20; continue; }
                case 17:
                    o0 = api.z5.Mode.BYTE;
                    i3 = ((api.java.nio.charset.Charset) o1).$equals(o4);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o1 = o4;
                case 19:
                    arg1 = api.A5.MinimalEncoder.h(arg1, o4, o1, i2, arg2);
                    o1 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o1).$init();
                    ((api.A5.MinimalEncoder$c) arg1).b(o1);
                    arg1 = ((api.A5.MinimalEncoder$c) arg1).e();
                    block = 36; continue;
                case 20:
                    o3 = api.A5.Encoder.l(arg1, o1);
                    o4 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o4).$init();
                    o5 = api.z5.Mode.BYTE;
                    if (o3 != o5) { block = 24; continue; }
                case 21:
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o0 = api.r5.CharacterSetECI.getCharacterSetECI(o1);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    api.A5.Encoder.d(o0, o4);
                case 24:
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.z5.Mode.FNC1_FIRST_POSITION;
                    api.A5.Encoder.g(o0, o4);
                case 26:
                    api.A5.Encoder.g(o3, o4);
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    api.A5.Encoder.c(arg1, o3, o0, o1);
                    if (arg3 == null) { block = 31; continue; }
                case 27:
                    o1 = api.o5.EncodeHintType.QR_VERSION;
                    i2 = ((api.java.util.Map) arg3).containsKey(o1);
                    if (i2 == 0) { block = 31; continue; }
                case 28:
                    o1 = ((api.java.util.Map) arg3).get(o1);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.z5.Version.e(i1);
                    i2 = api.A5.Encoder.i(o3, o4, o0, o1);
                    i2 = api.A5.Encoder.v(i2, o1, arg2);
                    if (i2 == 0) { block = 30; continue; }
                case 29:
                    block = 32; continue;
                case 30:
                    arg1 = api.o5.WriterException.$allocate();
                    arg2 = "Data too big for requested version";
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 31:
                    o1 = api.A5.Encoder.t(arg2, o3, o4, o0);
                case 32:
                    o2 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o2).$init();
                    ((api.r5.BitArray) o2).b(o4);
                    if (o3 != o5) { block = 34; continue; }
                case 33:
                    iA0 = ((api.r5.BitArray) o0).h();
                    block = 35; continue;
                case 34:
                    iA0 = ((api.java.lang.String) arg1).length();
                case 35:
                    api.A5.Encoder.f(iA0, o1, o3, o2);
                    ((api.r5.BitArray) o2).b(o0);
                    arg1 = o1;
                    o1 = o2;
                    o0 = o3;
                case 36:
                    o2 = ((api.z5.Version) arg1).c(arg2);
                    i3 = ((api.z5.Version) arg1).d();
                    i4 = ((api.z5.Version$b) o2).d();
                    i3 = i3 - i4;
                    api.A5.Encoder.u(i3, o1);
                    i4 = ((api.z5.Version) arg1).d();
                    i2 = ((api.z5.Version$b) o2).c();
                    o1 = api.A5.Encoder.r(o1, i4, i3, i2);
                    o2 = api.A5.QRCode.$allocate();
                    ((api.A5.QRCode) o2).$init();
                    ((api.A5.QRCode) o2).c(arg2);
                    ((api.A5.QRCode) o2).f(o0);
                    ((api.A5.QRCode) o2).g(arg1);
                    i0 = ((api.z5.Version) arg1).b();
                    o3 = api.A5.ByteMatrix.$allocate();
                    ((api.A5.ByteMatrix) o3).$init(i0, i0);
                    i0 = -1;
                    if (arg3 == null) { block = 40; continue; }
                case 37:
                    o4 = api.o5.EncodeHintType.QR_MASK_PATTERN;
                    i5 = ((api.java.util.Map) arg3).containsKey(o4);
                    if (i5 == 0) { block = 40; continue; }
                case 38:
                    arg3 = ((api.java.util.Map) arg3).get(o4);
                    arg3 = ((api.java.lang.Object) arg3).$toString();
                    iA2 = api.java.lang.Integer.parseInt(arg3);
                    i4 = api.A5.QRCode.b(iA2);
                    if (i4 == 0) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    iA2 = i0;
                case 41:
                    if (iA2 != i0) { block = 43; continue; }
                case 42:
                    iA2 = api.A5.Encoder.k(o1, arg2, arg1, o3);
                case 43:
                    ((api.A5.QRCode) o2).d(iA2);
                    api.A5.MatrixUtil.a(o1, arg2, arg1, iA2, o3);
                    ((api.A5.QRCode) o2).e(o3);
                    return o2;
            }
        }
    }

    /** o([BI)[B */
    public static Object o(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i0 + arg2;
                    o1 = new int[i1];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    i4 = ((byte[]) arg1)[i3];
                    i4 = i4 & 255;
                    ((int[]) o1)[i3] = i4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.s5.ReedSolomonEncoder.$allocate();
                    o3 = api.s5.GenericGF.l;
                    ((api.s5.ReedSolomonEncoder) arg1).$init(o3);
                    ((api.s5.ReedSolomonEncoder) arg1).b(o1, arg2);
                    arg1 = new byte[arg2];
                case 4:
                    if (i2 >= arg2) { block = 6; continue; }
                case 5:
                    i3 = i0 + i2;
                    i3 = ((int[]) o1)[i3];
                    i3 = (byte) i3;
                    ((byte[]) arg1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return arg1;
            }
        }
    }

    /** p(I)I */
    public static int p(int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A5.Encoder.a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 2; continue; }
                case 1:
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
                case 2:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** q(IIII[I[I)V */
    public static void q(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 >= arg3) { block = 11; continue; }
                case 1:
                    i0 = arg1 % arg3;
                    i1 = arg3 - i0;
                    i2 = arg1 / arg3;
                    i3 = i2 + 1;
                    arg2 = arg2 / arg3;
                    i4 = arg2 + 1;
                    i2 = i2 - arg2;
                    i3 = i3 - i4;
                    if (i2 != i3) { block = 10; continue; }
                case 2:
                    i5 = i1 + i0;
                    if (arg3 != i5) { block = 9; continue; }
                case 3:
                    arg3 = arg2 + i2;
                    arg3 = arg3 * i1;
                    i5 = i4 + i3;
                    i5 = i5 * i0;
                    arg3 = arg3 + i5;
                    if (arg1 != arg3) { block = 8; continue; }
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    if (arg4 >= i1) { block = 6; continue; }
                case 5:
                    ((int[]) arg5)[arg1] = arg2;
                    ((int[]) arg6)[arg1] = i2;
                    block = 7; continue;
                case 6:
                    ((int[]) arg5)[arg1] = i4;
                    ((int[]) arg6)[arg1] = i3;
                case 7:
                    return;
                case 8:
                    oA0 = api.o5.WriterException.$allocate();
                    oA1 = "Total bytes mismatch";
                    ((api.o5.WriterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 9:
                    oA0 = api.o5.WriterException.$allocate();
                    oA1 = "RS blocks mismatch";
                    ((api.o5.WriterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 10:
                    oA0 = api.o5.WriterException.$allocate();
                    oA1 = "EC bytes mismatch";
                    ((api.o5.WriterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 11:
                    oA0 = api.o5.WriterException.$allocate();
                    oA1 = "Block ID too large";
                    ((api.o5.WriterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** r(Lr5/a;III)Lr5/a; */
    public static Object r(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = arg2;
                    i7 = arg3;
                    i8 = arg4;
                    i0 = ((api.r5.BitArray) arg1).h();
                    if (i0 != i7) { block = 22; continue; }
                case 1:
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init(i8);
                    i10 = 0;
                    o10 = null;
                    i11 = i10;
                    i12 = i11;
                    i13 = i12;
                    i14 = i13;
                case 2:
                    if (i11 >= i8) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    o15 = new int[i0];
                    o5 = new int[i0];
                    i0 = arg2;
                    i1 = arg3;
                    i2 = arg4;
                    i3 = i11;
                    o4 = o15;
                    o16 = o5;
                    api.A5.Encoder.q(i0, i1, i2, i3, o4, o5);
                    i0 = ((int[]) o15)[i10];
                    o1 = new byte[i0];
                    i2 = i12 * 8;
                    o3 = arg1;
                    ((api.r5.BitArray) o3).j(i2, o1, i10, i0);
                    i2 = ((int[]) o16)[i10];
                    o2 = api.A5.Encoder.o(o1, i2);
                    o4 = api.A5.BlockPair.$allocate();
                    ((api.A5.BlockPair) o4).$init(o1, o2);
                    ((api.java.util.Collection) o9).add(o4);
                    i13 = api.java.lang.Math.max(i13, i0);
                    i0 = java.lang.reflect.Array.getLength(o2);
                    i14 = api.java.lang.Math.max(i14, i0);
                    i0 = ((int[]) o15)[i10];
                    i12 = i12 + i0;
                    i11 = i11 + 1;
                    block = 2; continue;
                case 4:
                    if (i7 != i12) { block = 21; continue; }
                case 5:
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    i1 = i10;
                case 6:
                    i2 = 8;
                    if (i1 >= i13) { block = 12; continue; }
                case 7:
                    o3 = ((api.java.util.Collection) o9).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.A5.BlockPair.class);
                    o4 = ((api.A5.BlockPair) o4).a();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i1 >= i5) { block = 8; continue; }
                case 10:
                    i4 = ((byte[]) o4)[i1];
                    ((api.r5.BitArray) o0).c(i4, i2);
                    block = 8; continue;
                case 11:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 12:
                    if (i10 >= i14) { block = 18; continue; }
                case 13:
                    o1 = ((api.java.util.Collection) o9).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A5.BlockPair.class);
                    o3 = ((api.A5.BlockPair) o3).b();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i10 >= i4) { block = 14; continue; }
                case 16:
                    i3 = ((byte[]) o3)[i10];
                    ((api.r5.BitArray) o0).c(i3, i2);
                    block = 14; continue;
                case 17:
                    i10 = i10 + 1;
                    block = 12; continue;
                case 18:
                    i1 = ((api.r5.BitArray) o0).h();
                    if (i6 != i1) { block = 20; continue; }
                case 19:
                    return o0;
                case 20:
                    o1 = api.o5.WriterException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Interleaving error: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i6);
                    o3 = " and ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i0 = ((api.r5.BitArray) o0).h();
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " differ.";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.o5.WriterException) o1).$init(o0);
                    throw (Throwable) o1;
                case 21:
                    o0 = api.o5.WriterException.$allocate();
                    o1 = "Data bytes does not match offset";
                    ((api.o5.WriterException) o0).$init(o1);
                    throw (Throwable) o0;
                case 22:
                    o0 = api.o5.WriterException.$allocate();
                    o1 = "Number of bits and data bytes does not match";
                    ((api.o5.WriterException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s(Ljava/lang/String;)Z */
    public static int s(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.StringUtils.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i0 % 2;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = i2;
                case 3:
                    if (i1 >= i0) { block = 11; continue; }
                case 4:
                    i3 = ((byte[]) arg1)[i1];
                    i3 = i3 & 255;
                    i4 = 129;
                    if (i3 < i4) { block = 6; continue; }
                case 5:
                    i4 = 159;
                    if (i3 <= i4) { block = 9; continue; }
                case 6:
                    i4 = 224;
                    if (i3 < i4) { block = 10; continue; }
                case 7:
                    i4 = 235;
                    if (i3 <= i4) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i1 + 2;
                    block = 3; continue;
                case 10:
                    return i2;
                case 11:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** t(Lz5/a;Lz5/b;Lr5/a;Lr5/a;)Lz5/c; */
    public static Object t(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 1;
        o0 = api.z5.Version.e(i0);
        i0 = api.A5.Encoder.i(arg2, arg3, arg4, o0);
        o0 = api.A5.Encoder.m(i0, arg1);
        iA1 = api.A5.Encoder.i(arg2, arg3, arg4, o0);
        arg1 = api.A5.Encoder.m(iA1, arg1);
        return arg1;
    }

    /** u(ILr5/a;)V */
    public static void u(int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 * 8;
                    i1 = ((api.r5.BitArray) arg2).g();
                    if (i1 > i0) { block = 17; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    i3 = 4;
                    if (i2 >= i3) { block = 5; continue; }
                case 3:
                    i3 = ((api.r5.BitArray) arg2).g();
                    if (i3 >= i0) { block = 5; continue; }
                case 4:
                    ((api.r5.BitArray) arg2).a(i1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 5:
                    i2 = ((api.r5.BitArray) arg2).g();
                    i2 = i2 & 7;
                    i3 = 8;
                    if (i2 <= 0) { block = 8; continue; }
                case 6:
                    if (i2 >= i3) { block = 8; continue; }
                case 7:
                    ((api.r5.BitArray) arg2).a(i1);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    i2 = ((api.r5.BitArray) arg2).h();
                    arg1 = arg1 - i2;
                case 9:
                    if (i1 >= arg1) { block = 14; continue; }
                case 10:
                    i2 = i1 & 1;
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    i2 = 236;
                    block = 13; continue;
                case 12:
                    i2 = 17;
                case 13:
                    ((api.r5.BitArray) arg2).c(i2, i3);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 14:
                    arg1 = ((api.r5.BitArray) arg2).g();
                    if (arg1 != i0) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    oA0 = api.o5.WriterException.$allocate();
                    arg2 = "Bits size does not equal capacity";
                    ((api.o5.WriterException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 17:
                    oA0 = api.o5.WriterException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "data bits cannot fit in the QR Code";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = ((api.r5.BitArray) arg2).g();
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg2 = " > ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.o5.WriterException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }

    /** v(ILz5/c;Lz5/a;)Z */
    public static int v(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z5.Version) arg2).d();
                    arg2 = ((api.z5.Version) arg2).c(arg3);
                    iA1 = ((api.z5.Version$b) arg2).d();
                    i0 = i0 - iA1;
                    arg1 = arg1 + 7;
                    arg1 = arg1 / 8;
                    if (i0 < arg1) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
