package lowered.x5;

/** PDF417HighLevelEncoder.java (x5.g) */
public final class PDF417HighLevelEncoder {
    /** [B */
    public static byte[] a;
    /** [B */
    public static byte[] b;
    /** [B */
    public static byte[] c;
    /** [B */
    public static byte[] d;
    /** Ljava/nio/charset/Charset; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 128;
                    i2 = 30;
                    i3 = 0;
                    o3 = null;
                    o4 = new byte[i2];
                    ((byte[]) o4)[0] = (byte) 48;
                    ((byte[]) o4)[1] = (byte) 49;
                    ((byte[]) o4)[2] = (byte) 50;
                    ((byte[]) o4)[3] = (byte) 51;
                    ((byte[]) o4)[4] = (byte) 52;
                    ((byte[]) o4)[5] = (byte) 53;
                    ((byte[]) o4)[6] = (byte) 54;
                    ((byte[]) o4)[7] = (byte) 55;
                    ((byte[]) o4)[8] = (byte) 56;
                    ((byte[]) o4)[9] = (byte) 57;
                    ((byte[]) o4)[10] = (byte) 38;
                    ((byte[]) o4)[11] = (byte) 13;
                    ((byte[]) o4)[12] = (byte) 9;
                    ((byte[]) o4)[13] = (byte) 44;
                    ((byte[]) o4)[14] = (byte) 58;
                    ((byte[]) o4)[15] = (byte) 35;
                    ((byte[]) o4)[16] = (byte) 45;
                    ((byte[]) o4)[17] = (byte) 46;
                    ((byte[]) o4)[18] = (byte) 36;
                    ((byte[]) o4)[19] = (byte) 47;
                    ((byte[]) o4)[20] = (byte) 43;
                    ((byte[]) o4)[21] = (byte) 37;
                    ((byte[]) o4)[22] = (byte) 42;
                    ((byte[]) o4)[23] = (byte) 61;
                    ((byte[]) o4)[24] = (byte) 94;
                    ((byte[]) o4)[25] = (byte) 0;
                    ((byte[]) o4)[26] = (byte) 32;
                    ((byte[]) o4)[27] = (byte) 0;
                    ((byte[]) o4)[28] = (byte) 0;
                    ((byte[]) o4)[29] = (byte) 0;
                    api.x5.PDF417HighLevelEncoder.a = o4;
                    o2 = new byte[i2];
                    ((byte[]) o2)[0] = (byte) 59;
                    ((byte[]) o2)[1] = (byte) 60;
                    ((byte[]) o2)[2] = (byte) 62;
                    ((byte[]) o2)[3] = (byte) 64;
                    ((byte[]) o2)[4] = (byte) 91;
                    ((byte[]) o2)[5] = (byte) 92;
                    ((byte[]) o2)[6] = (byte) 93;
                    ((byte[]) o2)[7] = (byte) 95;
                    ((byte[]) o2)[8] = (byte) 96;
                    ((byte[]) o2)[9] = (byte) 126;
                    ((byte[]) o2)[10] = (byte) 33;
                    ((byte[]) o2)[11] = (byte) 13;
                    ((byte[]) o2)[12] = (byte) 9;
                    ((byte[]) o2)[13] = (byte) 44;
                    ((byte[]) o2)[14] = (byte) 58;
                    ((byte[]) o2)[15] = (byte) 10;
                    ((byte[]) o2)[16] = (byte) 45;
                    ((byte[]) o2)[17] = (byte) 46;
                    ((byte[]) o2)[18] = (byte) 36;
                    ((byte[]) o2)[19] = (byte) 47;
                    ((byte[]) o2)[20] = (byte) 34;
                    ((byte[]) o2)[21] = (byte) 124;
                    ((byte[]) o2)[22] = (byte) 42;
                    ((byte[]) o2)[23] = (byte) 40;
                    ((byte[]) o2)[24] = (byte) 41;
                    ((byte[]) o2)[25] = (byte) 63;
                    ((byte[]) o2)[26] = (byte) 123;
                    ((byte[]) o2)[27] = (byte) 125;
                    ((byte[]) o2)[28] = (byte) 39;
                    ((byte[]) o2)[29] = (byte) 0;
                    api.x5.PDF417HighLevelEncoder.b = o2;
                    o2 = new byte[i1];
                    api.x5.PDF417HighLevelEncoder.c = o2;
                    o1 = new byte[i1];
                    api.x5.PDF417HighLevelEncoder.d = o1;
                    o1 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                    api.x5.PDF417HighLevelEncoder.e = o1;
                    api.java.util.Arrays.fill(o2, i0);
                    i1 = i3;
                case 1:
                    o2 = api.x5.PDF417HighLevelEncoder.a;
                    i4 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i4) { block = 5; continue; }
                case 2:
                    i2 = ((byte[]) o2)[i1];
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o4 = api.x5.PDF417HighLevelEncoder.c;
                    i5 = (byte) i1;
                    ((byte[]) o4)[i2] = (byte) i5;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = api.x5.PDF417HighLevelEncoder.d;
                    api.java.util.Arrays.fill(o1, i0);
                case 6:
                    o0 = api.x5.PDF417HighLevelEncoder.b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i3 >= i1) { block = 10; continue; }
                case 7:
                    i0 = ((byte[]) o0)[i3];
                    if (i0 <= 0) { block = 9; continue; }
                case 8:
                    o1 = api.x5.PDF417HighLevelEncoder.d;
                    i2 = (byte) i3;
                    ((byte[]) o1)[i0] = (byte) i2;
                case 9:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 10:
                    return;
            }
        }
    }

    /** a(Lr5/e;ILjava/nio/charset/Charset;)I */
    public static int a(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                    block = 3; continue;
                case 2:
                    arg3 = ((api.java.nio.charset.Charset) arg3).newEncoder();
                case 3:
                    i0 = ((api.r5.ECIInput) arg1).length();
                    i1 = arg2;
                case 4:
                    if (i1 >= i0) { block = 17; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    i3 = i1;
                case 6:
                    i4 = 13;
                    if (i2 >= i4) { block = 10; continue; }
                case 7:
                    i5 = ((api.r5.ECIInput) arg1).b(i3);
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    i3 = ((api.r5.ECIInput) arg1).charAt(i3);
                    i3 = api.x5.PDF417HighLevelEncoder.l(i3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    i2 = i2 + 1;
                    i3 = i1 + i2;
                    if (i3 < i0) { block = 6; continue; }
                case 10:
                    if (i2 < i4) { block = 12; continue; }
                case 11:
                    i1 = i1 - arg2;
                    return i1;
                case 12:
                    if (arg3 == null) { block = 16; continue; }
                case 13:
                    i2 = ((api.r5.ECIInput) arg1).charAt(i1);
                    i2 = ((api.java.nio.charset.CharsetEncoder) arg3).canEncode(i2);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    iA0 = ((api.r5.ECIInput) arg1).charAt(i1);
                    oA1 = api.o5.WriterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Non-encodable character detected: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(iA0);
                    o0 = " (Unicode: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(iA0);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) arg3).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.o5.WriterException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 16:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 17:
                    i1 = i1 - arg2;
                    return i1;
            }
        }
    }

    /** b(Lr5/e;I)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.ECIInput) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (arg2 >= i0) { block = 5; continue; }
                case 1:
                    if (arg2 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((api.r5.ECIInput) arg1).b(arg2);
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.r5.ECIInput) arg1).charAt(arg2);
                    i2 = api.x5.PDF417HighLevelEncoder.l(i2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i1 = i1 + 1;
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** c(Lr5/e;I)I */
    public static int c(Object arg1, int arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.ECIInput) arg1).length();
                    i1 = arg2;
                case 1:
                    if (i1 >= i0) { block = 16; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = 13;
                    if (i2 >= i3) { block = 8; continue; }
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    i4 = ((api.r5.ECIInput) arg1).b(i1);
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    i4 = ((api.r5.ECIInput) arg1).charAt(i1);
                    i4 = api.x5.PDF417HighLevelEncoder.l(i4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i2 = i2 + 1;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    if (i2 < i3) { block = 10; continue; }
                case 9:
                    i1 = i1 - arg2;
                    i1 = i1 - i2;
                    return i1;
                case 10:
                    if (i2 <= 0) { block = 12; continue; }
                case 11:
                    block = 1; continue;
                case 12:
                    i2 = ((api.r5.ECIInput) arg1).b(i1);
                    if (i2 != 0) { block = 16; continue; }
                case 13:
                    i2 = ((api.r5.ECIInput) arg1).charAt(i1);
                    i2 = api.x5.PDF417HighLevelEncoder.o(i2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 16:
                    i1 = i1 - arg2;
                    return i1;
            }
        }
    }

    /** d([BIIILjava/lang/StringBuilder;)V */
    public static void d(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l4 = 0L, l6 = 0L, l7 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 != i0) { block = 3; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    arg4 = 913;
                    ((api.java.lang.StringBuilder) arg5).append$2(arg4);
                    block = 6; continue;
                case 3:
                    arg4 = arg3 % 6;
                    if (arg4 != 0) { block = 5; continue; }
                case 4:
                    arg4 = 924;
                    ((api.java.lang.StringBuilder) arg5).append$2(arg4);
                    block = 6; continue;
                case 5:
                    arg4 = 901;
                    ((api.java.lang.StringBuilder) arg5).append$2(arg4);
                case 6:
                    arg4 = 6;
                    if (arg3 < arg4) { block = 18; continue; }
                case 7:
                    i0 = 5;
                    o1 = new char[i0];
                    i2 = arg2;
                case 8:
                    i3 = arg2 + arg3;
                    i3 = i3 - i2;
                    if (i3 < arg4) { block = 19; continue; }
                case 9:
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    i6 = i3;
                case 10:
                    if (i6 >= arg4) { block = 12; continue; }
                case 11:
                    i7 = 8;
                    l4 = l4 << i7;
                    i7 = i2 + i6;
                    i7 = ((byte[]) arg1)[i7];
                    i7 = i7 & 255;
                    l7 = (long) i7;
                    l4 = l4 + l7;
                    i6 = i6 + 1;
                    block = 10; continue;
                case 12:
                    if (i3 >= i0) { block = 14; continue; }
                case 13:
                    l6 = 900L;
                    l8 = l4 % l6;
                    i8 = (int) l8;
                    i8 = (char) i8;
                    ((char[]) o1)[i3] = (char) i8;
                    l4 = l4 / l6;
                    i3 = i3 + 1;
                    block = 12; continue;
                case 14:
                    i3 = 4;
                case 15:
                    if (i3 < 0) { block = 17; continue; }
                case 16:
                    i4 = ((char[]) o1)[i3];
                    ((api.java.lang.StringBuilder) arg5).append$2(i4);
                    i3 = i3 + -1;
                    block = 15; continue;
                case 17:
                    i2 = i2 + 6;
                    block = 8; continue;
                case 18:
                    i2 = arg2;
                case 19:
                    arg4 = arg2 + arg3;
                    if (i2 >= arg4) { block = 21; continue; }
                case 20:
                    arg4 = ((byte[]) arg1)[i2];
                    arg4 = arg4 & 255;
                    arg4 = (char) arg4;
                    ((api.java.lang.StringBuilder) arg5).append$2(arg4);
                    i2 = i2 + 1;
                    block = 19; continue;
                case 21:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Lx5/c;Ljava/nio/charset/Charset;Z)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 60; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != null) { block = 8; continue; }
                case 2:
                    if (arg4 != 0) { block = 8; continue; }
                case 3:
                    i1 = i0;
                case 4:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 8; continue; }
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 255;
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 7:
                    arg2 = api.o5.WriterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "Non-encodable character detected: ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    arg4 = ((api.java.lang.String) arg1).charAt(i1);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg4);
                    oA3 = " (Unicode: ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    iA0 = ((api.java.lang.String) arg1).charAt(i1);
                    ((api.java.lang.StringBuilder) arg3).append(iA0);
                    arg1 = "). Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET.";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.o5.WriterException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                    if (arg4 == 0) { block = 10; continue; }
                case 9:
                    o3 = api.r5.MinimalECIInput.$allocate();
                    i4 = -1;
                    ((api.r5.MinimalECIInput) o3).$init(arg1, arg3, i4);
                    block = 15; continue;
                case 10:
                    o3 = api.x5.PDF417HighLevelEncoder$b.$allocate();
                    ((api.x5.PDF417HighLevelEncoder$b) o3).$init(arg1, o2);
                    if (arg3 != null) { block = 12; continue; }
                case 11:
                    arg3 = api.x5.PDF417HighLevelEncoder.e;
                    block = 15; continue;
                case 12:
                    arg1 = api.x5.PDF417HighLevelEncoder.e;
                    iA0 = ((api.java.nio.charset.Charset) arg1).$equals(arg3);
                    if (iA0 != 0) { block = 15; continue; }
                case 13:
                    arg1 = api.r5.CharacterSetECI.getCharacterSetECI(arg3);
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    iA0 = ((api.r5.CharacterSetECI) arg1).getValue();
                    api.x5.PDF417HighLevelEncoder.i(iA0, o1);
                case 15:
                    iA0 = ((api.r5.ECIInput) o3).length();
                    o4 = api.x5.PDF417HighLevelEncoder$a.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o4)[iA1];
                    i4 = 1;
                    if (iA1 == i4) { block = 58; continue; }
                case 16:
                    i5 = 2;
                    if (iA1 == i5) { block = 55; continue; }
                case 17:
                    i6 = 3;
                    i7 = 902;
                    if (iA1 == i6) { block = 54; continue; }
                case 18:
                    iA1 = i0;
                    i6 = iA1;
                    i8 = i6;
                case 19:
                    if (iA1 >= iA0) { block = 59; continue; }
                case 20:
                    if (iA1 >= iA0) { block = 23; continue; }
                case 21:
                    i9 = ((api.r5.ECIInput) o3).b(iA1);
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    i9 = ((api.r5.ECIInput) o3).a(iA1);
                    api.x5.PDF417HighLevelEncoder.i(i9, o1);
                    iA1 = iA1 + 1;
                    block = 20; continue;
                case 23:
                    if (iA1 < iA0) { block = 25; continue; }
                case 24:
                    block = 59; continue;
                case 25:
                    i9 = api.x5.PDF417HighLevelEncoder.b(o3, iA1);
                    i10 = 13;
                    if (i9 < i10) { block = 27; continue; }
                case 26:
                    ((api.java.lang.StringBuilder) o1).append$2(i7);
                    api.x5.PDF417HighLevelEncoder.g(o3, iA1, i9, o1);
                    iA1 = iA1 + i9;
                    i6 = i0;
                    i8 = i5;
                    block = 19; continue;
                case 27:
                    i10 = api.x5.PDF417HighLevelEncoder.c(o3, iA1);
                    i11 = 5;
                    if (i10 >= i11) { block = 51; continue; }
                case 28:
                    if (i9 != iA0) { block = 30; continue; }
                case 29:
                    block = 51; continue;
                case 30:
                    if (arg4 == 0) { block = 32; continue; }
                case 31:
                    o9 = o2;
                    block = 33; continue;
                case 32:
                    o9 = arg3;
                case 33:
                    i9 = api.x5.PDF417HighLevelEncoder.a(o3, iA1, o9);
                    if (i9 != 0) { block = 35; continue; }
                case 34:
                    i9 = i4;
                case 35:
                    if (arg4 == 0) { block = 37; continue; }
                case 36:
                    o10 = o2;
                    block = 38; continue;
                case 37:
                    i10 = iA1 + i9;
                    o10 = ((api.r5.ECIInput) o3).subSequence(iA1, i10);
                    o10 = ((api.java.lang.CharSequence) o10).$toString();
                    o10 = ((api.java.lang.String) o10).getBytes(arg3);
                case 38:
                    if (o10 != null) { block = 40; continue; }
                case 39:
                    if (i9 == i4) { block = 42; continue; }
                case 40:
                    if (o10 == null) { block = 46; continue; }
                case 41:
                    i11 = java.lang.reflect.Array.getLength(o10);
                    if (i11 != i4) { block = 46; continue; }
                case 42:
                    if (i8 != 0) { block = 46; continue; }
                case 43:
                    if (arg4 == 0) { block = 45; continue; }
                case 44:
                    api.x5.PDF417HighLevelEncoder.f(o3, iA1, i4, i0, o1);
                    block = 50; continue;
                case 45:
                    api.x5.PDF417HighLevelEncoder.d(o10, i0, i4, i0, o1);
                    block = 50; continue;
                case 46:
                    if (arg4 == 0) { block = 48; continue; }
                case 47:
                    i6 = iA1 + i9;
                    api.x5.PDF417HighLevelEncoder.f(o3, iA1, i6, i8, o1);
                    block = 49; continue;
                case 48:
                    i6 = java.lang.reflect.Array.getLength(o10);
                    api.x5.PDF417HighLevelEncoder.d(o10, i0, i6, i8, o1);
                case 49:
                    i6 = i0;
                    i8 = i4;
                case 50:
                    iA1 = iA1 + i9;
                    block = 19; continue;
                case 51:
                    if (i8 == 0) { block = 53; continue; }
                case 52:
                    i6 = 900;
                    ((api.java.lang.StringBuilder) o1).append$2(i6);
                    i6 = i0;
                    i8 = i6;
                case 53:
                    i6 = api.x5.PDF417HighLevelEncoder.h(o3, iA1, i10, o1, i6);
                    iA1 = iA1 + i10;
                    block = 19; continue;
                case 54:
                    ((api.java.lang.StringBuilder) o1).append$2(i7);
                    api.x5.PDF417HighLevelEncoder.g(o3, i0, iA0, o1);
                    block = 59; continue;
                case 55:
                    if (arg4 == 0) { block = 57; continue; }
                case 56:
                    iA0 = ((api.r5.ECIInput) o3).length();
                    api.x5.PDF417HighLevelEncoder.f(o3, i0, iA0, i0, o1);
                    block = 59; continue;
                case 57:
                    arg1 = ((api.java.lang.Object) o3).$toString();
                    arg1 = ((api.java.lang.String) arg1).getBytes(arg3);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    api.x5.PDF417HighLevelEncoder.d(arg1, i0, iA1, i4, o1);
                    block = 59; continue;
                case 58:
                    api.x5.PDF417HighLevelEncoder.h(o3, i0, iA0, o1, i0);
                case 59:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
                case 60:
                    arg1 = api.o5.WriterException.$allocate();
                    arg2 = "Empty message not allowed";
                    ((api.o5.WriterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lr5/e;IIILjava/lang/StringBuilder;)V */
    public static void f(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + arg2;
                    i0 = ((api.r5.ECIInput) arg1).length();
                    arg3 = api.java.lang.Math.min(arg3, i0);
                    i0 = arg2;
                case 1:
                    if (i0 >= arg3) { block = 4; continue; }
                case 2:
                    i1 = ((api.r5.ECIInput) arg1).b(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.r5.ECIInput) arg1).a(i0);
                    api.x5.PDF417HighLevelEncoder.i(i1, arg5);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 4:
                    i1 = i0;
                case 5:
                    if (i1 >= arg3) { block = 8; continue; }
                case 6:
                    i2 = ((api.r5.ECIInput) arg1).b(i1);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    i2 = i1 - i0;
                    if (i2 > 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o3 = api.x5.PDF417HighLevelEncoder.p(arg1, i0, i1);
                    if (i0 != arg2) { block = 12; continue; }
                case 11:
                    i0 = arg4;
                    block = 13; continue;
                case 12:
                    i0 = 1;
                case 13:
                    i4 = 0;
                    o4 = null;
                    api.x5.PDF417HighLevelEncoder.d(o3, i4, i2, i0, arg5);
                    i0 = i1;
                    block = 1; continue;
            }
        }
    }

    /** g(Lr5/e;IILjava/lang/StringBuilder;)V */
    public static void g(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = arg3 / 3;
                    i1 = i1 + 1;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    l1 = 900L;
                    o1 = api.java.math.BigInteger.valueOf(l1);
                    l2 = 0L;
                    o2 = api.java.math.BigInteger.valueOf(l2);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= arg3) { block = 8; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) o0).setLength(i3);
                    i5 = 44;
                    i6 = arg3 - i4;
                    i5 = api.java.lang.Math.min(i5, i6);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "1";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    i7 = arg2 + i4;
                    i8 = i7 + i5;
                    o7 = ((api.r5.ECIInput) arg1).subSequence(i7, i8);
                    ((api.java.lang.StringBuilder) o6).append$2(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    o7 = api.java.math.BigInteger.$allocate();
                    ((api.java.math.BigInteger) o7).$init(o6);
                case 3:
                    o6 = ((api.java.math.BigInteger) o7).mod(o1);
                    i6 = ((api.java.math.BigInteger) o6).intValue();
                    i6 = (char) i6;
                    ((api.java.lang.StringBuilder) o0).append$2(i6);
                    o7 = ((api.java.math.BigInteger) o7).divide(o1);
                    i6 = ((api.java.math.BigInteger) o7).$equals(o2);
                    if (i6 == 0) { block = 3; continue; }
                case 4:
                    i6 = ((api.java.lang.StringBuilder) o0).length();
                    i6 = i6 + -1;
                case 5:
                    if (i6 < 0) { block = 7; continue; }
                case 6:
                    i7 = ((api.java.lang.StringBuilder) o0).charAt(i6);
                    ((api.java.lang.StringBuilder) arg4).append$2(i7);
                    i6 = i6 + -1;
                    block = 5; continue;
                case 7:
                    i4 = i4 + i5;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** h(Lr5/e;IILjava/lang/StringBuilder;I)I */
    public static int h(Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg3;
                    o2 = arg4;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init(i1);
                    i4 = 0;
                    o4 = null;
                    i5 = arg5;
                    i6 = i4;
                case 1:
                    i7 = arg2 + i6;
                    i8 = ((api.r5.ECIInput) o0).b(i7);
                    if (i8 == 0) { block = 3; continue; }
                case 2:
                    i7 = ((api.r5.ECIInput) o0).a(i7);
                    api.x5.PDF417HighLevelEncoder.i(i7, o2);
                    i6 = i6 + 1;
                    block = 1; continue;
                case 3:
                    i8 = ((api.r5.ECIInput) o0).charAt(i7);
                    i9 = 26;
                    i10 = 32;
                    i11 = 27;
                    i12 = 28;
                    i13 = 29;
                    i14 = 2;
                    i15 = 1;
                    if (i5 == 0) { block = 32; continue; }
                case 4:
                    if (i5 == i15) { block = 22; continue; }
                case 5:
                    if (i5 == i14) { block = 10; continue; }
                case 6:
                    i7 = api.x5.PDF417HighLevelEncoder.n(i8);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = api.x5.PDF417HighLevelEncoder.d;
                    i7 = ((byte[]) o7)[i8];
                    i7 = (char) i7;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o3).append$2(i13);
                case 9:
                    i5 = i4;
                    block = 1; continue;
                case 10:
                    i9 = api.x5.PDF417HighLevelEncoder.m(i8);
                    if (i9 == 0) { block = 12; continue; }
                case 11:
                    o7 = api.x5.PDF417HighLevelEncoder.c;
                    i7 = ((byte[]) o7)[i8];
                    i7 = (char) i7;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 12:
                    i9 = api.x5.PDF417HighLevelEncoder.k(i8);
                    if (i9 == 0) { block = 14; continue; }
                case 13:
                    ((api.java.lang.StringBuilder) o3).append$2(i12);
                    block = 9; continue;
                case 14:
                    i9 = api.x5.PDF417HighLevelEncoder.j(i8);
                    if (i9 == 0) { block = 17; continue; }
                case 15:
                    ((api.java.lang.StringBuilder) o3).append$2(i11);
                case 16:
                    i5 = i15;
                    block = 1; continue;
                case 17:
                    i7 = i7 + 1;
                    if (i7 >= i1) { block = 21; continue; }
                case 18:
                    i9 = ((api.r5.ECIInput) o0).b(i7);
                    if (i9 != 0) { block = 21; continue; }
                case 19:
                    i7 = ((api.r5.ECIInput) o0).charAt(i7);
                    i7 = api.x5.PDF417HighLevelEncoder.n(i7);
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    i5 = 25;
                    ((api.java.lang.StringBuilder) o3).append$2(i5);
                    i5 = 3;
                    block = 1; continue;
                case 21:
                    ((api.java.lang.StringBuilder) o3).append$2(i13);
                    o7 = api.x5.PDF417HighLevelEncoder.d;
                    i7 = ((byte[]) o7)[i8];
                    i7 = (char) i7;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 22:
                    i7 = api.x5.PDF417HighLevelEncoder.j(i8);
                    if (i7 == 0) { block = 26; continue; }
                case 23:
                    if (i8 != i10) { block = 25; continue; }
                case 24:
                    ((api.java.lang.StringBuilder) o3).append$2(i9);
                    block = 41; continue;
                case 25:
                    i8 = i8 + -97;
                    i7 = (char) i8;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 26:
                    i7 = api.x5.PDF417HighLevelEncoder.k(i8);
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    ((api.java.lang.StringBuilder) o3).append$2(i11);
                    i8 = i8 + -65;
                    i7 = (char) i8;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 28:
                    i7 = api.x5.PDF417HighLevelEncoder.m(i8);
                    if (i7 == 0) { block = 31; continue; }
                case 29:
                    ((api.java.lang.StringBuilder) o3).append$2(i12);
                case 30:
                    i5 = i14;
                    block = 1; continue;
                case 31:
                    ((api.java.lang.StringBuilder) o3).append$2(i13);
                    o7 = api.x5.PDF417HighLevelEncoder.d;
                    i7 = ((byte[]) o7)[i8];
                    i7 = (char) i7;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 32:
                    i7 = api.x5.PDF417HighLevelEncoder.k(i8);
                    if (i7 == 0) { block = 36; continue; }
                case 33:
                    if (i8 != i10) { block = 35; continue; }
                case 34:
                    ((api.java.lang.StringBuilder) o3).append$2(i9);
                    block = 41; continue;
                case 35:
                    i8 = i8 + -65;
                    i7 = (char) i8;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                    block = 41; continue;
                case 36:
                    i7 = api.x5.PDF417HighLevelEncoder.j(i8);
                    if (i7 == 0) { block = 38; continue; }
                case 37:
                    ((api.java.lang.StringBuilder) o3).append$2(i11);
                    block = 16; continue;
                case 38:
                    i7 = api.x5.PDF417HighLevelEncoder.m(i8);
                    if (i7 == 0) { block = 40; continue; }
                case 39:
                    ((api.java.lang.StringBuilder) o3).append$2(i12);
                    block = 30; continue;
                case 40:
                    ((api.java.lang.StringBuilder) o3).append$2(i13);
                    o7 = api.x5.PDF417HighLevelEncoder.d;
                    i7 = ((byte[]) o7)[i8];
                    i7 = (char) i7;
                    ((api.java.lang.StringBuilder) o3).append$2(i7);
                case 41:
                    i6 = i6 + 1;
                    if (i6 < i1) { block = 1; continue; }
                case 42:
                    i0 = ((api.java.lang.StringBuilder) o3).length();
                    i1 = i4;
                case 43:
                    if (i4 >= i0) { block = 48; continue; }
                case 44:
                    i6 = i4 % 2;
                    if (i6 == 0) { block = 46; continue; }
                case 45:
                    i1 = i1 * 30;
                    i6 = ((api.java.lang.StringBuilder) o3).charAt(i4);
                    i1 = i1 + i6;
                    i1 = (char) i1;
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    block = 47; continue;
                case 46:
                    i1 = ((api.java.lang.StringBuilder) o3).charAt(i4);
                case 47:
                    i4 = i4 + 1;
                    block = 43; continue;
                case 48:
                    i0 = i0 % i14;
                    if (i0 == 0) { block = 50; continue; }
                case 49:
                    i1 = i1 * 30;
                    i1 = i1 + i13;
                    i0 = (char) i1;
                    ((api.java.lang.StringBuilder) o2).append$2(i0);
                case 50:
                    return i5;
            }
        }
    }

    /** i(ILjava/lang/StringBuilder;)V */
    public static void i(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 900;
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    i0 = 927;
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 7; continue;
                case 3:
                    i1 = 0xc5f94;
                    if (arg1 >= i1) { block = 5; continue; }
                case 4:
                    i1 = 926;
                    ((api.java.lang.StringBuilder) arg2).append$2(i1);
                    i1 = arg1 / 900;
                    i1 = i1 + -1;
                    i1 = (char) i1;
                    ((api.java.lang.StringBuilder) arg2).append$2(i1);
                    arg1 = arg1 % i0;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 7; continue;
                case 5:
                    i0 = 0xc6318;
                    if (arg1 >= i0) { block = 8; continue; }
                case 6:
                    i0 = 925;
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    i1 = i1 - arg1;
                    arg1 = (char) i1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                case 7:
                    return;
                case 8:
                    arg2 = api.o5.WriterException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ECI number not in valid range from 0..811799, but was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.o5.WriterException) arg2).$init(oA0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** j(C)Z */
    public static int j(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    i0 = 97;
                    if (arg1 < i0) { block = 4; continue; }
                case 2:
                    i0 = 122;
                    if (arg1 > i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 6; continue;
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** k(C)Z */
    public static int k(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    i0 = 65;
                    if (arg1 < i0) { block = 4; continue; }
                case 2:
                    i0 = 90;
                    if (arg1 > i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 6; continue;
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** l(C)Z */
    public static int l(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 48;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 57;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** m(C)Z */
    public static int m(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.PDF417HighLevelEncoder.c;
                    arg1 = ((byte[]) o0)[arg1];
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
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

    /** n(C)Z */
    public static int n(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.PDF417HighLevelEncoder.d;
                    arg1 = ((byte[]) o0)[arg1];
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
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

    /** o(C)Z */
    public static int o(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 10;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 13;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 32;
                    if (arg1 < i0) { block = 6; continue; }
                case 4:
                    i0 = 126;
                    if (arg1 > i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    block = 8; continue;
                case 7:
                    arg1 = 1;
                case 8:
                    return arg1;
            }
        }
    }

    /** p(Lr5/e;II)[B */
    public static Object p(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 - arg2;
                    o0 = new byte[i0];
                    i1 = arg2;
                case 1:
                    if (i1 >= arg3) { block = 3; continue; }
                case 2:
                    i2 = i1 - arg2;
                    i3 = ((api.r5.ECIInput) arg1).charAt(i1);
                    i3 = i3 & 255;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i2] = (byte) i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
