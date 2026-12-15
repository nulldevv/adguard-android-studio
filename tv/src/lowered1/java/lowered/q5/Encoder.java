package lowered.q5;

/** Encoder.java (q5.c) */
public final class Encoder {
    /** [I */
    public static int[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 33;
        o0 = new int[i0];
        ((int[]) o0)[0] = 4;
        ((int[]) o0)[1] = 6;
        ((int[]) o0)[2] = 6;
        ((int[]) o0)[3] = 8;
        ((int[]) o0)[4] = 8;
        ((int[]) o0)[5] = 8;
        ((int[]) o0)[6] = 8;
        ((int[]) o0)[7] = 8;
        ((int[]) o0)[8] = 8;
        ((int[]) o0)[9] = 10;
        ((int[]) o0)[10] = 10;
        ((int[]) o0)[11] = 10;
        ((int[]) o0)[12] = 10;
        ((int[]) o0)[13] = 10;
        ((int[]) o0)[14] = 10;
        ((int[]) o0)[15] = 10;
        ((int[]) o0)[16] = 10;
        ((int[]) o0)[17] = 10;
        ((int[]) o0)[18] = 10;
        ((int[]) o0)[19] = 10;
        ((int[]) o0)[20] = 10;
        ((int[]) o0)[21] = 10;
        ((int[]) o0)[22] = 10;
        ((int[]) o0)[23] = 12;
        ((int[]) o0)[24] = 12;
        ((int[]) o0)[25] = 12;
        ((int[]) o0)[26] = 12;
        ((int[]) o0)[27] = 12;
        ((int[]) o0)[28] = 12;
        ((int[]) o0)[29] = 12;
        ((int[]) o0)[30] = 12;
        ((int[]) o0)[31] = 12;
        ((int[]) o0)[32] = 12;
        api.q5.Encoder.a = o0;
        return;
    }

    /** a(Lr5/a;II)[I */
    public static Object a(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = new int[arg3];
                    i0 = ((api.r5.BitArray) arg1).g();
                    i0 = i0 / arg2;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    i3 = i1;
                    i4 = i3;
                case 3:
                    if (i3 >= arg2) { block = 8; continue; }
                case 4:
                    i5 = i2 * arg2;
                    i5 = i5 + i3;
                    i5 = ((api.r5.BitArray) arg1).f(i5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    i5 = arg2 - i3;
                    i6 = 1;
                    i5 = i5 - i6;
                    i5 = i6 << i5;
                    block = 7; continue;
                case 6:
                    i5 = i1;
                case 7:
                    i4 = i4 | i5;
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    ((int[]) oA2)[i2] = i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return oA2;
            }
        }
    }

    /** b(Lr5/b;II)V */
    public static void b(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg3) { block = 6; continue; }
                case 2:
                    i1 = arg2 - i0;
                    i2 = i1;
                case 3:
                    i3 = arg2 + i0;
                    if (i2 > i3) { block = 5; continue; }
                case 4:
                    ((api.r5.BitMatrix) arg1).g(i2, i1);
                    ((api.r5.BitMatrix) arg1).g(i2, i3);
                    ((api.r5.BitMatrix) arg1).g(i1, i2);
                    ((api.r5.BitMatrix) arg1).g(i3, i2);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i0 = i0 + 2;
                    block = 1; continue;
                case 6:
                    i0 = arg2 - arg3;
                    ((api.r5.BitMatrix) arg1).g(i0, i0);
                    i1 = i0 + 1;
                    ((api.r5.BitMatrix) arg1).g(i1, i0);
                    ((api.r5.BitMatrix) arg1).g(i0, i1);
                    arg2 = arg2 + arg3;
                    ((api.r5.BitMatrix) arg1).g(arg2, i0);
                    ((api.r5.BitMatrix) arg1).g(arg2, i1);
                    arg3 = arg2 + -1;
                    ((api.r5.BitMatrix) arg1).g(arg2, arg3);
                    return;
            }
        }
    }

    /** c(Lr5/b;ZILr5/a;)V */
    public static void c(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 / 2;
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 11; continue; }
                case 1:
                    arg2 = 7;
                    if (i0 >= arg2) { block = 21; continue; }
                case 2:
                    arg2 = arg3 + -3;
                    arg2 = arg2 + i0;
                    i1 = ((api.r5.BitArray) arg4).f(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = arg3 + -5;
                    ((api.r5.BitMatrix) arg1).g(arg2, i1);
                case 4:
                    i1 = i0 + 7;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = arg3 + 5;
                    ((api.r5.BitMatrix) arg1).g(i1, arg2);
                case 6:
                    i1 = 20 - i0;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = arg3 + 5;
                    ((api.r5.BitMatrix) arg1).g(arg2, i1);
                case 8:
                    i1 = 27 - i0;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = arg3 + -5;
                    ((api.r5.BitMatrix) arg1).g(i1, arg2);
                case 10:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 11:
                    arg2 = 10;
                    if (i0 >= arg2) { block = 21; continue; }
                case 12:
                    arg2 = arg3 + -5;
                    arg2 = arg2 + i0;
                    i1 = i0 / 5;
                    arg2 = arg2 + i1;
                    i1 = ((api.r5.BitArray) arg4).f(i0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = arg3 + -7;
                    ((api.r5.BitMatrix) arg1).g(arg2, i1);
                case 14:
                    i1 = i0 + 10;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    i1 = arg3 + 7;
                    ((api.r5.BitMatrix) arg1).g(i1, arg2);
                case 16:
                    i1 = 29 - i0;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i1 = arg3 + 7;
                    ((api.r5.BitMatrix) arg1).g(arg2, i1);
                case 18:
                    i1 = 39 - i0;
                    i1 = ((api.r5.BitArray) arg4).f(i1);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    i1 = arg3 + -7;
                    ((api.r5.BitMatrix) arg1).g(i1, arg2);
                case 20:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 21:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;IILjava/nio/charset/Charset;)Lq5/a; */
    public static Object d(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    o0 = arg4;
                    block = 3; continue;
                case 2:
                    o0 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                case 3:
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    arg1 = api.q5.Encoder.e(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** e([BIILjava/nio/charset/Charset;)Lq5/a; */
    public static Object e(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q5.HighLevelEncoder.$allocate();
                    o1 = arg1;
                    o2 = arg4;
                    ((api.q5.HighLevelEncoder) o0).$init(o1, o2);
                    o0 = ((api.q5.HighLevelEncoder) o0).a();
                    i1 = ((api.r5.BitArray) o0).g();
                    i1 = i1 * arg2;
                    i1 = i1 / 100;
                    i2 = 11;
                    i1 = i1 + i2;
                    i3 = ((api.r5.BitArray) o0).g();
                    i3 = i3 + i1;
                    i4 = 32;
                    i5 = 4;
                    i7 = 1;
                    if (arg3 == 0) { block = 14; continue; }
                case 1:
                    if (arg3 >= 0) { block = 3; continue; }
                case 2:
                    i3 = i7;
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    i8 = api.java.lang.Math.abs(arg3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i4 = i5;
                case 6:
                    if (i8 > i4) { block = 13; continue; }
                case 7:
                    i4 = api.q5.Encoder.j(i8, i3);
                    o9 = api.q5.Encoder.a;
                    i9 = ((int[]) o9)[i8];
                    i10 = i4 % i9;
                    i10 = i4 - i10;
                    o0 = api.q5.Encoder.i(o0, i9);
                    i11 = ((api.r5.BitArray) o0).g();
                    i11 = i11 + i1;
                    o1 = "Data to large for user specified layer";
                    if (i11 > i10) { block = 12; continue; }
                case 8:
                    if (i3 == 0) { block = 32; continue; }
                case 9:
                    i10 = ((api.r5.BitArray) o0).g();
                    i11 = i9 * 64;
                    if (i10 > i11) { block = 11; continue; }
                case 10:
                    block = 32; continue;
                case 11:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.Integer.valueOf(arg3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Illegal value %s for layers";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                case 15:
                    if (i9 > i4) { block = 73; continue; }
                case 16:
                    i11 = 3;
                    if (i9 > i11) { block = 18; continue; }
                case 17:
                    i11 = i7;
                    block = 19; continue;
                case 18:
                    i11 = 0;
                    o11 = null;
                case 19:
                    if (i11 == 0) { block = 21; continue; }
                case 20:
                    i12 = i9 + 1;
                    block = 22; continue;
                case 21:
                    i12 = i9;
                case 22:
                    i13 = api.q5.Encoder.j(i12, i11);
                    if (i3 <= i13) { block = 24; continue; }
                case 23:
                    i13 = i7;
                    block = 72; continue;
                case 24:
                    if (o8 == null) { block = 26; continue; }
                case 25:
                    o14 = api.q5.Encoder.a;
                    i14 = ((int[]) o14)[i12];
                    if (i10 == i14) { block = 27; continue; }
                case 26:
                    o8 = api.q5.Encoder.a;
                    i8 = ((int[]) o8)[i12];
                    o10 = api.q5.Encoder.i(o0, i8);
                    o18 = o10;
                    i10 = i8;
                    o8 = o18;
                case 27:
                    i14 = i13 % i10;
                    i14 = i13 - i14;
                    if (i11 == 0) { block = 30; continue; }
                case 28:
                    i15 = ((api.r5.BitArray) o8).g();
                    i2 = i10 * 64;
                    if (i15 <= i2) { block = 30; continue; }
                case 29:
                    block = 23; continue;
                case 30:
                    i2 = ((api.r5.BitArray) o8).g();
                    i2 = i2 + i1;
                    if (i2 > i14) { block = 23; continue; }
                case 31:
                    o0 = o8;
                    i9 = i10;
                    i3 = i11;
                    i8 = i12;
                    i4 = i13;
                case 32:
                    o1 = api.q5.Encoder.f(o0, i4, i9);
                    i0 = ((api.r5.BitArray) o0).g();
                    i0 = i0 / i9;
                    o2 = api.q5.Encoder.g(i3, i8, i0);
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    i4 = 11;
                    block = 35; continue;
                case 34:
                    i4 = 14;
                case 35:
                    i9 = i8 * 4;
                    i4 = i4 + i9;
                    o9 = new int[i4];
                    i10 = 2;
                    if (i3 == 0) { block = 40; continue; }
                case 36:
                    i11 = 0;
                    o11 = null;
                case 37:
                    if (i11 >= i4) { block = 39; continue; }
                case 38:
                    ((int[]) o9)[i11] = i11;
                    i11 = i11 + 1;
                    block = 37; continue;
                case 39:
                    i11 = i4;
                    block = 43; continue;
                case 40:
                    i11 = i4 + 1;
                    i12 = i4 / 2;
                    i13 = i12 + -1;
                    i13 = i13 / 15;
                    i13 = i13 * i10;
                    i11 = i11 + i13;
                    i13 = i11 / 2;
                    i14 = 0;
                    o14 = null;
                case 41:
                    if (i14 >= i12) { block = 43; continue; }
                case 42:
                    i15 = i14 / 15;
                    i15 = i15 + i14;
                    i16 = i12 - i14;
                    i16 = i16 + -1;
                    i17 = i13 - i15;
                    i17 = i17 + -1;
                    ((int[]) o9)[i16] = i17;
                    i16 = i12 + i14;
                    i15 = i15 + i13;
                    i15 = i15 + i7;
                    ((int[]) o9)[i16] = i15;
                    i14 = i14 + 1;
                    block = 41; continue;
                case 43:
                    o12 = api.r5.BitMatrix.$allocate();
                    ((api.r5.BitMatrix) o12).$init(i11);
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                case 44:
                    if (i13 >= i8) { block = 63; continue; }
                case 45:
                    i15 = i8 - i13;
                    i15 = i15 * i5;
                    if (i3 == 0) { block = 47; continue; }
                case 46:
                    i16 = 9;
                    block = 48; continue;
                case 47:
                    i16 = 12;
                case 48:
                    i15 = i15 + i16;
                    i5 = 0;
                    o5 = null;
                case 49:
                    if (i5 >= i15) { block = 62; continue; }
                case 50:
                    i16 = i5 * 2;
                    i6 = 0;
                    o6 = null;
                case 51:
                    if (i6 >= i10) { block = 61; continue; }
                case 52:
                    i17 = i14 + i16;
                    i7 = i17 + i6;
                    i7 = ((api.r5.BitArray) o1).f(i7);
                    if (i7 == 0) { block = 54; continue; }
                case 53:
                    i7 = i13 * 2;
                    i17 = i7 + i6;
                    i10 = ((int[]) o9)[i17];
                    i7 = i7 + i5;
                    i7 = ((int[]) o9)[i7];
                    ((api.r5.BitMatrix) o12).g(i10, i7);
                case 54:
                    i7 = i15 * 2;
                    i7 = i7 + i14;
                    i7 = i7 + i16;
                    i7 = i7 + i6;
                    i7 = ((api.r5.BitArray) o1).f(i7);
                    if (i7 == 0) { block = 56; continue; }
                case 55:
                    i7 = i13 * 2;
                    i10 = i7 + i5;
                    i10 = ((int[]) o9)[i10];
                    i17 = i4 + -1;
                    i17 = i17 - i7;
                    i17 = i17 - i6;
                    i7 = ((int[]) o9)[i17];
                    ((api.r5.BitMatrix) o12).g(i10, i7);
                case 56:
                    i7 = i15 * 4;
                    i7 = i7 + i14;
                    i7 = i7 + i16;
                    i7 = i7 + i6;
                    i7 = ((api.r5.BitArray) o1).f(i7);
                    if (i7 == 0) { block = 58; continue; }
                case 57:
                    i7 = i4 + -1;
                    i10 = i13 * 2;
                    i7 = i7 - i10;
                    i10 = i7 - i6;
                    i10 = ((int[]) o9)[i10];
                    i7 = i7 - i5;
                    i7 = ((int[]) o9)[i7];
                    ((api.r5.BitMatrix) o12).g(i10, i7);
                case 58:
                    i7 = i15 * 6;
                    i7 = i7 + i14;
                    i7 = i7 + i16;
                    i7 = i7 + i6;
                    i7 = ((api.r5.BitArray) o1).f(i7);
                    if (i7 == 0) { block = 60; continue; }
                case 59:
                    i7 = i4 + -1;
                    i10 = i13 * 2;
                    i7 = i7 - i10;
                    i7 = i7 - i5;
                    i7 = ((int[]) o9)[i7];
                    i10 = i10 + i6;
                    i10 = ((int[]) o9)[i10];
                    ((api.r5.BitMatrix) o12).g(i7, i10);
                case 60:
                    i6 = i6 + 1;
                    i7 = 1;
                    i10 = 2;
                    block = 51; continue;
                case 61:
                    i5 = i5 + 1;
                    i7 = 1;
                    i10 = 2;
                    block = 49; continue;
                case 62:
                    i15 = i15 * 8;
                    i14 = i14 + i15;
                    i13 = i13 + 1;
                    i5 = 4;
                    i7 = 1;
                    i10 = 2;
                    block = 44; continue;
                case 63:
                    api.q5.Encoder.c(o12, i3, i11, o2);
                    if (i3 == 0) { block = 65; continue; }
                case 64:
                    i1 = i11 / 2;
                    i2 = 5;
                    api.q5.Encoder.b(o12, i1, i2);
                    block = 71; continue;
                case 65:
                    i1 = i11 / 2;
                    i2 = 7;
                    api.q5.Encoder.b(o12, i1, i2);
                    i2 = 0;
                    o2 = null;
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                case 66:
                    i7 = i4 / 2;
                    i13 = 1;
                    i7 = i7 - i13;
                    if (i6 >= i7) { block = 71; continue; }
                case 67:
                    i7 = i1 & 1;
                case 68:
                    if (i7 >= i11) { block = 70; continue; }
                case 69:
                    i9 = i1 - i2;
                    ((api.r5.BitMatrix) o12).g(i9, i7);
                    i10 = i1 + i2;
                    ((api.r5.BitMatrix) o12).g(i10, i7);
                    ((api.r5.BitMatrix) o12).g(i7, i9);
                    ((api.r5.BitMatrix) o12).g(i7, i10);
                    i7 = i7 + 2;
                    block = 68; continue;
                case 70:
                    i6 = i6 + 15;
                    i2 = i2 + 16;
                    block = 66; continue;
                case 71:
                    o1 = api.q5.AztecCode.$allocate();
                    ((api.q5.AztecCode) o1).$init();
                    ((api.q5.AztecCode) o1).c(i3);
                    ((api.q5.AztecCode) o1).f(i11);
                    ((api.q5.AztecCode) o1).d(i8);
                    ((api.q5.AztecCode) o1).b(i0);
                    ((api.q5.AztecCode) o1).e(o12);
                    return o1;
                case 72:
                    i9 = i9 + 1;
                    i7 = i13;
                    i2 = 11;
                    i5 = 4;
                    block = 15; continue;
                case 73:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Data too large for an Aztec code";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Lr5/a;II)Lr5/a; */
    public static Object f(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.BitArray) arg1).g();
                    i0 = i0 / arg3;
                    o1 = api.s5.ReedSolomonEncoder.$allocate();
                    o2 = api.q5.Encoder.h(arg3);
                    ((api.s5.ReedSolomonEncoder) o1).$init(o2);
                    i2 = arg2 / arg3;
                    arg1 = api.q5.Encoder.a(arg1, arg3, i2);
                    i2 = i2 - i0;
                    ((api.s5.ReedSolomonEncoder) o1).b(arg1, i2);
                    arg2 = arg2 % arg3;
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.r5.BitArray) o0).c(i1, arg2);
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                case 1:
                    if (i1 >= arg2) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    ((api.r5.BitArray) o0).c(i2, arg3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** g(ZII)Lr5/a; */
    public static Object g(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    i1 = 4;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 + -1;
                    arg1 = 2;
                    ((api.r5.BitArray) o0).c(arg2, arg1);
                    arg3 = arg3 + -1;
                    arg1 = 6;
                    ((api.r5.BitArray) o0).c(arg3, arg1);
                    arg1 = 28;
                    oA0 = api.q5.Encoder.f(o0, arg1, i1);
                    block = 3; continue;
                case 2:
                    arg2 = arg2 + -1;
                    arg1 = 5;
                    ((api.r5.BitArray) o0).c(arg2, arg1);
                    arg3 = arg3 + -1;
                    arg1 = 11;
                    ((api.r5.BitArray) o0).c(arg3, arg1);
                    arg1 = 40;
                    oA0 = api.q5.Encoder.f(o0, arg1, i1);
                case 3:
                    return oA0;
            }
        }
    }

    /** h(I)Ls5/a; */
    public static Object h(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 6;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 8;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 10;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 12;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA0 = api.s5.GenericGF.h;
                    return oA0;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported word size ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 7:
                    oA0 = api.s5.GenericGF.i;
                    return oA0;
                case 8:
                    oA0 = api.s5.GenericGF.n;
                    return oA0;
                case 9:
                    oA0 = api.s5.GenericGF.j;
                    return oA0;
                case 10:
                    oA0 = api.s5.GenericGF.k;
                    return oA0;
            }
        }
    }

    /** i(Lr5/a;I)Lr5/a; */
    public static Object i(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o0).$init();
                    i1 = ((api.r5.BitArray) arg1).g();
                    i2 = 1;
                    i3 = i2 << arg2;
                    i3 = i3 + -2;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 1:
                    if (i5 >= i1) { block = 15; continue; }
                case 2:
                    i6 = i4;
                    i7 = i6;
                case 3:
                    if (i6 >= arg2) { block = 8; continue; }
                case 4:
                    i8 = i5 + i6;
                    if (i8 >= i1) { block = 6; continue; }
                case 5:
                    i8 = ((api.r5.BitArray) arg1).f(i8);
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    i8 = arg2 + -1;
                    i8 = i8 - i6;
                    i8 = i2 << i8;
                    i7 = i7 | i8;
                case 7:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 8:
                    i6 = i7 & i3;
                    if (i6 != i3) { block = 11; continue; }
                case 9:
                    ((api.r5.BitArray) o0).c(i6, arg2);
                case 10:
                    i5 = i5 + -1;
                    block = 14; continue;
                case 11:
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    i6 = i7 | 1;
                    ((api.r5.BitArray) o0).c(i6, arg2);
                    block = 10; continue;
                case 13:
                    ((api.r5.BitArray) o0).c(i7, arg2);
                case 14:
                    i5 = i5 + arg2;
                    block = 1; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** j(IZ)I */
    public static int j(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 88;
                    block = 3; continue;
                case 2:
                    arg2 = 112;
                case 3:
                    i0 = arg1 * 16;
                    arg2 = arg2 + i0;
                    arg2 = arg2 * arg1;
                    return arg2;
            }
        }
    }
}
