package lowered.u5;

/** HighLevelEncoder.java (u5.j) */
public final class HighLevelEncoder {

    /** a(Ljava/lang/CharSequence;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = arg2;
                case 1:
                    if (i1 >= i0) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i2 = api.u5.HighLevelEncoder.f(i2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i1 = i1 - arg2;
                    return i1;
            }
        }
    }

    /** b(Ljava/lang/String;Lu5/m;Lo5/b;Lo5/b;Z)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u5.C40Encoder.$allocate();
                    ((api.u5.C40Encoder) o0).$init();
                    o1 = api.u5.ASCIIEncoder.$allocate();
                    ((api.u5.ASCIIEncoder) o1).$init();
                    o2 = api.u5.TextEncoder.$allocate();
                    ((api.u5.TextEncoder) o2).$init();
                    o3 = api.u5.X12Encoder.$allocate();
                    ((api.u5.X12Encoder) o3).$init();
                    o4 = api.u5.EdifactEncoder.$allocate();
                    ((api.u5.EdifactEncoder) o4).$init();
                    o5 = api.u5.Base256Encoder.$allocate();
                    ((api.u5.Base256Encoder) o5).$init();
                    i6 = 6;
                    o6 = new api.u5.Encoder[i6];
                    i7 = 0;
                    o7 = null;
                    ((Object[]) o6)[i7] = o1;
                    i1 = 1;
                    ((Object[]) o6)[i1] = o0;
                    i8 = 2;
                    ((Object[]) o6)[i8] = o2;
                    i2 = 3;
                    ((Object[]) o6)[i2] = o3;
                    i2 = 4;
                    ((Object[]) o6)[i2] = o4;
                    i3 = 5;
                    ((Object[]) o6)[i3] = o5;
                    o4 = api.u5.EncoderContext.$allocate();
                    ((api.u5.EncoderContext) o4).$init(arg1);
                    ((api.u5.EncoderContext) o4).n(arg2);
                    ((api.u5.EncoderContext) o4).l(arg3, arg4);
                    arg2 = "[)>\u001e05\u001d";
                    iA1 = ((api.java.lang.String) arg1).startsWith(arg2);
                    arg3 = "\u001e\u0004";
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg1).endsWith(arg3);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 236;
                    ((api.u5.EncoderContext) o4).r(iA0);
                    ((api.u5.EncoderContext) o4).m(i8);
                    iA0 = ((api.u5.EncoderContext) o4).f;
                    iA0 = iA0 + 7;
                    ((api.u5.EncoderContext) o4).f = iA0;
                    block = 6; continue;
                case 3:
                    arg2 = "[)>\u001e06\u001d";
                    iA1 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    iA0 = ((api.java.lang.String) arg1).endsWith(arg3);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 237;
                    ((api.u5.EncoderContext) o4).r(iA0);
                    ((api.u5.EncoderContext) o4).m(i8);
                    iA0 = ((api.u5.EncoderContext) o4).f;
                    iA0 = iA0 + 7;
                    ((api.u5.EncoderContext) o4).f = iA0;
                case 6:
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    ((api.u5.C40Encoder) o0).d(o4);
                    i7 = ((api.u5.EncoderContext) o4).e();
                    ((api.u5.EncoderContext) o4).j();
                case 8:
                    iA0 = ((api.u5.EncoderContext) o4).i();
                    if (iA0 == 0) { block = 11; continue; }
                case 9:
                    arg1 = ((Object[]) o6)[i7];
                    ((api.u5.Encoder) arg1).a(o4);
                    iA0 = ((api.u5.EncoderContext) o4).e();
                    if (iA0 < 0) { block = 8; continue; }
                case 10:
                    i7 = ((api.u5.EncoderContext) o4).e();
                    ((api.u5.EncoderContext) o4).j();
                    block = 8; continue;
                case 11:
                    iA0 = ((api.u5.EncoderContext) o4).a();
                    ((api.u5.EncoderContext) o4).p();
                    arg2 = ((api.u5.EncoderContext) o4).g();
                    iA1 = ((api.u5.SymbolInfo) arg2).a();
                    if (iA0 >= iA1) { block = 16; continue; }
                case 12:
                    if (i7 == 0) { block = 16; continue; }
                case 13:
                    if (i7 == i3) { block = 16; continue; }
                case 14:
                    if (i7 == i2) { block = 16; continue; }
                case 15:
                    iA0 = 254;
                    ((api.u5.EncoderContext) o4).r(iA0);
                case 16:
                    arg1 = ((api.u5.EncoderContext) o4).b();
                    iA2 = ((api.java.lang.StringBuilder) arg1).length();
                    if (iA2 >= iA1) { block = 18; continue; }
                case 17:
                    iA2 = 129;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                case 18:
                    iA2 = ((api.java.lang.StringBuilder) arg1).length();
                    if (iA2 >= iA1) { block = 20; continue; }
                case 19:
                    iA2 = ((api.java.lang.StringBuilder) arg1).length();
                    iA2 = iA2 + i1;
                    iA2 = api.u5.HighLevelEncoder.r(iA2);
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                    block = 18; continue;
                case 20:
                    arg1 = ((api.u5.EncoderContext) o4).b();
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** c([F[II[B)I */
    public static int c(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 6;
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
                    i2 = (int) Double.longBitsToDouble(l2);
                    ((int[]) arg2)[i1] = i2;
                    if (arg3 <= i2) { block = 4; continue; }
                case 3:
                    api.java.util.Arrays.fill(arg4, i0);
                    arg3 = i2;
                case 4:
                    if (arg3 != i2) { block = 6; continue; }
                case 5:
                    i2 = ((byte[]) arg4)[i1];
                    i2 = i2 + 1;
                    i2 = (byte) i2;
                    ((byte[]) arg4)[i1] = (byte) i2;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return arg3;
            }
        }
    }

    /** d([B)I */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 6;
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i0];
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** e(C)V */
    public static void e(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA0 = null;
        int i2 = 0, i4 = 0;
        o0 = api.java.lang.Integer.toHexString(arg1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        i2 = ((api.java.lang.String) o0).length();
        i2 = 4 - i2;
        o3 = "0000";
        i4 = 0;
        o4 = null;
        o2 = ((api.java.lang.String) o3).substring(i4, i2);
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.java.lang.IllegalArgumentException.$allocate();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Illegal character: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        oA0 = " (0x";
        ((api.java.lang.StringBuilder) o2).append(oA0);
        ((api.java.lang.StringBuilder) o2).append(o0);
        arg1 = 41;
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        oA0 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.java.lang.IllegalArgumentException) o1).$init(oA0);
        throw (Throwable) o1;
    }

    /** f(C)Z */
    public static int f(int arg1) throws Throwable {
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

    /** g(C)Z */
    public static int g(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 128;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 255;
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

    /** h(C)Z */
    public static int h(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 48;
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    i0 = 57;
                    if (arg1 <= i0) { block = 7; continue; }
                case 3:
                    i0 = 65;
                    if (arg1 < i0) { block = 6; continue; }
                case 4:
                    i0 = 90;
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

    /** i(C)Z */
    public static int i(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 94;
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

    /** j(C)Z */
    public static int j(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 48;
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    i0 = 57;
                    if (arg1 <= i0) { block = 7; continue; }
                case 3:
                    i0 = 97;
                    if (arg1 < i0) { block = 6; continue; }
                case 4:
                    i0 = 122;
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

    /** k(C)Z */
    public static int k(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u5.HighLevelEncoder.m(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    i0 = 32;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 48;
                    if (arg1 < i0) { block = 4; continue; }
                case 3:
                    i0 = 57;
                    if (arg1 <= i0) { block = 8; continue; }
                case 4:
                    i0 = 65;
                    if (arg1 < i0) { block = 7; continue; }
                case 5:
                    i0 = 90;
                    if (arg1 > i0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = 0;
                    oA0 = null;
                    block = 9; continue;
                case 8:
                    arg1 = 1;
                case 9:
                    return arg1;
            }
        }
    }

    /** l(C)Z */
    public static int l(int arg1) throws Throwable {
        Object oA0 = null;
        arg1 = 0;
        oA0 = null;
        return arg1;
    }

    /** m(C)Z */
    public static int m(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 13;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    i0 = 42;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 62;
                    if (arg1 != i0) { block = 4; continue; }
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

    /** n(Ljava/lang/CharSequence;II)I */
    public static int n(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u5.HighLevelEncoder.o(arg1, arg2, arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    if (arg3 != i2) { block = 7; continue; }
                case 1:
                    if (i0 != i2) { block = 7; continue; }
                case 2:
                    arg3 = arg2 + 3;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    arg3 = api.java.lang.Math.min(arg3, i2);
                case 3:
                    if (arg2 >= arg3) { block = 14; continue; }
                case 4:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = api.u5.HighLevelEncoder.k(i2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg2 = arg2 + 1;
                    block = 3; continue;
                case 7:
                    i2 = 4;
                    if (arg3 != i2) { block = 14; continue; }
                case 8:
                    if (i0 != i2) { block = 14; continue; }
                case 9:
                    arg3 = arg2 + 4;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    arg3 = api.java.lang.Math.min(arg3, i2);
                case 10:
                    if (arg2 >= arg3) { block = 14; continue; }
                case 11:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = api.u5.HighLevelEncoder.i(i2);
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    arg2 = arg2 + 1;
                    block = 10; continue;
                case 14:
                    return i0;
            }
        }
    }

    /** o(Ljava/lang/CharSequence;II)I */
    public static int o(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg2;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = 6;
                    i4 = 0x40000000;
                    i5 = 0x3f800000;
                    i6 = 5;
                    i7 = 2;
                    i8 = 4;
                    i9 = 3;
                    i10 = 0;
                    o10 = null;
                    i11 = 1;
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    o12 = new float[i3];
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i2);
                    ((float[]) o12)[i11] = Float.intBitsToFloat(i5);
                    ((float[]) o12)[i7] = Float.intBitsToFloat(i5);
                    ((float[]) o12)[i9] = Float.intBitsToFloat(i5);
                    ((float[]) o12)[i8] = Float.intBitsToFloat(i5);
                    i2 = 0x3fa00000;
                    ((float[]) o12)[i6] = Float.intBitsToFloat(i2);
                    block = 5; continue;
                case 4:
                    o12 = new float[i3];
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i5);
                    ((float[]) o12)[i11] = Float.intBitsToFloat(i4);
                    ((float[]) o12)[i7] = Float.intBitsToFloat(i4);
                    ((float[]) o12)[i9] = Float.intBitsToFloat(i4);
                    ((float[]) o12)[i8] = Float.intBitsToFloat(i4);
                    i13 = 0x40100000;
                    ((float[]) o12)[i6] = Float.intBitsToFloat(i13);
                    ((float[]) o12)[arg3] = Float.intBitsToFloat(i2);
                case 5:
                    o2 = new byte[i3];
                    o3 = new int[i3];
                    i13 = i10;
                case 6:
                    i14 = i1 + i13;
                    i15 = ((api.java.lang.CharSequence) arg1).length();
                    i5 = 0x7fffffff;
                    if (i14 != i15) { block = 19; continue; }
                case 7:
                    api.java.util.Arrays.fill(o2, i10);
                    api.java.util.Arrays.fill$2(o3, i10);
                    i0 = api.u5.HighLevelEncoder.c(o12, o3, i5, o2);
                    i1 = api.u5.HighLevelEncoder.d(o2);
                    i3 = ((int[]) o3)[i10];
                    if (i3 != i0) { block = 9; continue; }
                case 8:
                    return i10;
                case 9:
                    if (i1 != i11) { block = 18; continue; }
                case 10:
                    i0 = ((byte[]) o2)[i6];
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    return i6;
                case 12:
                    i0 = ((byte[]) o2)[i8];
                    if (i0 <= 0) { block = 14; continue; }
                case 13:
                    return i8;
                case 14:
                    i0 = ((byte[]) o2)[i7];
                    if (i0 <= 0) { block = 16; continue; }
                case 15:
                    return i7;
                case 16:
                    i0 = ((byte[]) o2)[i9];
                    if (i0 <= 0) { block = 18; continue; }
                case 17:
                    return i9;
                case 18:
                    return i11;
                case 19:
                    i14 = ((api.java.lang.CharSequence) o0).charAt(i14);
                    i13 = i13 + 1;
                    i15 = api.u5.HighLevelEncoder.f(i14);
                    if (i15 == 0) { block = 21; continue; }
                case 20:
                    i15 = Float.floatToRawIntBits(((float[]) o12)[i10]);
                    i16 = 0x3f000000;
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i16));
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i15);
                    block = 24; continue;
                case 21:
                    i15 = api.u5.HighLevelEncoder.g(i14);
                    if (i15 == 0) { block = 23; continue; }
                case 22:
                    i15 = Float.floatToRawIntBits(((float[]) o12)[i10]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i15));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l5)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i5);
                    block = 24; continue;
                case 23:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i10]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l5)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i5);
                    i6 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i10] = Float.intBitsToFloat(i5);
                case 24:
                    i5 = api.u5.HighLevelEncoder.h(i14);
                    i6 = 0x3faaaaab;
                    i15 = 0x402aaaab;
                    i17 = 0x3f2aaaab;
                    if (i5 == 0) { block = 26; continue; }
                case 25:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i11]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i17));
                    ((float[]) o12)[i11] = Float.intBitsToFloat(i5);
                    block = 29; continue;
                case 26:
                    i5 = api.u5.HighLevelEncoder.g(i14);
                    if (i5 == 0) { block = 28; continue; }
                case 27:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i11]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i15));
                    ((float[]) o12)[i11] = Float.intBitsToFloat(i5);
                    block = 29; continue;
                case 28:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i11]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i11] = Float.intBitsToFloat(i5);
                case 29:
                    i5 = api.u5.HighLevelEncoder.j(i14);
                    if (i5 == 0) { block = 31; continue; }
                case 30:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i17));
                    ((float[]) o12)[i7] = Float.intBitsToFloat(i5);
                    block = 34; continue;
                case 31:
                    i5 = api.u5.HighLevelEncoder.g(i14);
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i15));
                    ((float[]) o12)[i7] = Float.intBitsToFloat(i5);
                    block = 34; continue;
                case 33:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i7] = Float.intBitsToFloat(i5);
                case 34:
                    i5 = api.u5.HighLevelEncoder.k(i14);
                    if (i5 == 0) { block = 36; continue; }
                case 35:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i17));
                    ((float[]) o12)[i9] = Float.intBitsToFloat(i5);
                    block = 39; continue;
                case 36:
                    i5 = api.u5.HighLevelEncoder.g(i14);
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i6 = 0x408aaaab;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i9] = Float.intBitsToFloat(i5);
                    block = 39; continue;
                case 38:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i6 = 0x40555555;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i9] = Float.intBitsToFloat(i5);
                case 39:
                    i5 = api.u5.HighLevelEncoder.i(i14);
                    if (i5 == 0) { block = 41; continue; }
                case 40:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i6 = 0x3f400000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i8] = Float.intBitsToFloat(i5);
                    block = 44; continue;
                case 41:
                    i5 = api.u5.HighLevelEncoder.g(i14);
                    if (i5 == 0) { block = 43; continue; }
                case 42:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i6 = 0x40880000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i8] = Float.intBitsToFloat(i5);
                    block = 44; continue;
                case 43:
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i6 = 0x40500000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    ((float[]) o12)[i8] = Float.intBitsToFloat(i5);
                case 44:
                    i5 = api.u5.HighLevelEncoder.l(i14);
                    if (i5 == 0) { block = 46; continue; }
                case 45:
                    i5 = 5;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i5]);
                    i14 = 0x40800000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i14));
                    ((float[]) o12)[i5] = Float.intBitsToFloat(i6);
                    i14 = 0x3f800000;
                    block = 47; continue;
                case 46:
                    i5 = 5;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i5]);
                    i14 = 0x3f800000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i14));
                    ((float[]) o12)[i5] = Float.intBitsToFloat(i6);
                case 47:
                    if (i13 < i8) { block = 75; continue; }
                case 48:
                    api.java.util.Arrays.fill(o2, i10);
                    api.java.util.Arrays.fill$2(o3, i10);
                    i6 = 0x7fffffff;
                    api.u5.HighLevelEncoder.c(o12, o3, i6, o2);
                    i6 = ((int[]) o3)[i10];
                    i15 = ((int[]) o3)[i5];
                    i4 = ((int[]) o3)[i11];
                    i14 = ((int[]) o3)[i7];
                    i7 = ((int[]) o3)[i9];
                    i9 = ((int[]) o3)[i8];
                    i4 = api.u5.HighLevelEncoder.q(i15, i4, i14, i7, i9);
                    if (i6 >= i4) { block = 50; continue; }
                case 49:
                    return i10;
                case 50:
                    i4 = ((int[]) o3)[i5];
                    i5 = ((int[]) o3)[i10];
                    if (i4 < i5) { block = 52; continue; }
                case 51:
                    i4 = i4 + 1;
                    i5 = ((int[]) o3)[i11];
                    i6 = 2;
                    i7 = ((int[]) o3)[i6];
                    i9 = 3;
                    i14 = ((int[]) o3)[i9];
                    i15 = ((int[]) o3)[i8];
                    i5 = api.u5.HighLevelEncoder.p(i5, i7, i14, i15);
                    if (i4 >= i5) { block = 53; continue; }
                case 52:
                    i6 = 5;
                    block = 74; continue;
                case 53:
                    i4 = ((int[]) o3)[i8];
                    i4 = i4 + i11;
                    i5 = 5;
                    i7 = ((int[]) o3)[i5];
                    i14 = ((int[]) o3)[i11];
                    i15 = ((int[]) o3)[i6];
                    i5 = ((int[]) o3)[i9];
                    i9 = ((int[]) o3)[i10];
                    i5 = api.u5.HighLevelEncoder.q(i7, i14, i15, i5, i9);
                    if (i4 >= i5) { block = 55; continue; }
                case 54:
                    return i8;
                case 55:
                    i4 = ((int[]) o3)[i6];
                    i4 = i4 + i11;
                    i5 = 5;
                    i7 = ((int[]) o3)[i5];
                    i9 = ((int[]) o3)[i11];
                    i14 = ((int[]) o3)[i8];
                    i15 = 3;
                    i8 = ((int[]) o3)[i15];
                    i5 = ((int[]) o3)[i10];
                    i5 = api.u5.HighLevelEncoder.q(i7, i9, i14, i8, i5);
                    if (i4 >= i5) { block = 57; continue; }
                case 56:
                    return i6;
                case 57:
                    i4 = ((int[]) o3)[i15];
                    i4 = i4 + i11;
                    i5 = 5;
                    i7 = ((int[]) o3)[i5];
                    i8 = ((int[]) o3)[i11];
                    i9 = 4;
                    i14 = ((int[]) o3)[i9];
                    i9 = ((int[]) o3)[i6];
                    i6 = ((int[]) o3)[i10];
                    i6 = api.u5.HighLevelEncoder.q(i7, i8, i14, i9, i6);
                    if (i4 >= i6) { block = 59; continue; }
                case 58:
                    return i15;
                case 59:
                    i4 = ((int[]) o3)[i11];
                    i4 = i4 + i11;
                    i6 = ((int[]) o3)[i10];
                    i7 = ((int[]) o3)[i5];
                    i5 = 4;
                    i8 = ((int[]) o3)[i5];
                    i9 = 2;
                    i14 = ((int[]) o3)[i9];
                    i6 = api.u5.HighLevelEncoder.p(i6, i7, i8, i14);
                    if (i4 >= i6) { block = 73; continue; }
                case 60:
                    i4 = ((int[]) o3)[i11];
                    i6 = ((int[]) o3)[i15];
                    if (i4 >= i6) { block = 62; continue; }
                case 61:
                    return i11;
                case 62:
                    if (i4 != i6) { block = 71; continue; }
                case 63:
                    i1 = i1 + i13;
                    i1 = i1 + i11;
                case 64:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 >= i2) { block = 70; continue; }
                case 65:
                    i2 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    i3 = api.u5.HighLevelEncoder.m(i2);
                    if (i3 == 0) { block = 67; continue; }
                case 66:
                    i4 = 3;
                    return i4;
                case 67:
                    i4 = 3;
                    i2 = api.u5.HighLevelEncoder.k(i2);
                    if (i2 != 0) { block = 69; continue; }
                case 68:
                    block = 70; continue;
                case 69:
                    i1 = i1 + 1;
                    block = 64; continue;
                case 70:
                    return i11;
                case 71:
                    i4 = 3;
                case 72:
                    i6 = 5;
                    block = 76; continue;
                case 73:
                    i4 = i15;
                    block = 72; continue;
                case 74:
                    return i6;
                case 75:
                    i6 = i5;
                    i5 = i8;
                    i4 = i9;
                    i9 = i7;
                case 76:
                    i8 = i5;
                    i7 = i9;
                    i5 = 0x3f800000;
                    i9 = i4;
                    i4 = 0x40000000;
                    block = 6; continue;
            }
        }
    }

    /** p(IIII)I */
    public static int p(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        arg3 = api.java.lang.Math.min(arg3, arg4);
        arg2 = api.java.lang.Math.min(arg2, arg3);
        arg1 = api.java.lang.Math.min(arg1, arg2);
        return arg1;
    }

    /** q(IIIII)I */
    public static int q(int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg1 = api.u5.HighLevelEncoder.p(arg1, arg2, arg3, arg4);
        arg1 = api.java.lang.Math.min(arg1, arg5);
        return arg1;
    }

    /** r(I)C */
    public static int r(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 * 149;
                    arg1 = arg1 % 253;
                    i0 = arg1 + 130;
                    i1 = 254;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = arg1 + -124;
                case 3:
                    arg1 = (char) i0;
                    return arg1;
            }
        }
    }
}
