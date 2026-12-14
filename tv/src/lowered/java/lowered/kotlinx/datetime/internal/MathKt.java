package lowered.kotlinx.datetime.internal;

/** kotlinx.datetime.internal.MathKt */
public final class MathKt {
    /** [I */
    public static int[] POWERS_OF_TEN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 10;
        o0 = new int[i0];
        ((int[]) o0)[0] = 1;
        ((int[]) o0)[1] = 10;
        ((int[]) o0)[2] = 100;
        ((int[]) o0)[3] = 1000;
        ((int[]) o0)[4] = 10000;
        ((int[]) o0)[5] = 0x186a0;
        ((int[]) o0)[6] = 0xf4240;
        ((int[]) o0)[7] = 0x989680;
        ((int[]) o0)[8] = 0x5f5e100;
        ((int[]) o0)[9] = 0x3b9aca00;
        api.kotlinx.datetime.internal.MathKt.POWERS_OF_TEN = o0;
        return;
    }

    /** clampToInt(J)I */
    public static int clampToInt(long arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    iA0 = 0x7fffffff;
                    block = 5; continue;
                case 2:
                    l0 = -2147483648L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    iA0 = -2147483648;
                    block = 5; continue;
                case 4:
                    iA0 = (int) arg1;
                case 5:
                    return iA0;
            }
        }
    }

    /** getPOWERS_OF_TEN()[I */
    public static Object getPOWERS_OF_TEN() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.internal.MathKt.POWERS_OF_TEN;
        return o0;
    }

    /** high(J)J */
    public static long high(long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 32;
        arg1 = arg1 >> i0;
        l0 = 4294967295L;
        arg1 = arg1 & l0;
        return arg1;
    }

    /** indexBit(JI)J */
    public static long indexBit(long arg1, int arg2) throws Throwable {
        long l0 = 0L;
        arg1 = arg1 >> arg2;
        l0 = 1L;
        arg1 = arg1 & l0;
        return arg1;
    }

    /** low(J)J */
    public static long low(long arg1) throws Throwable {
        long l0 = 0L;
        l0 = 4294967295L;
        arg1 = arg1 & l0;
        return arg1;
    }

    /** multiplyAddAndDivide(JJJJ)J */
    public static long multiplyAddAndDivide(long arg1, long arg2, long arg3, long arg4) throws Throwable {
        Object oA0 = null;
        int i2 = 0, i3 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, lA1 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(arg1, l0);
                    if (i2 <= 0) { block = 4; continue; }
                case 1:
                    i3 = Long.compare(arg3, l0);
                    if (i3 >= 0) { block = 4; continue; }
                case 2:
                    l2 = -1L;
                    arg1 = arg1 + l2;
                    arg3 = arg3 + arg2;
                case 3:
                    l2 = arg1;
                    block = 7; continue;
                case 4:
                    if (i2 >= 0) { block = 3; continue; }
                case 5:
                    i2 = Long.compare(arg3, l0);
                    if (i2 <= 0) { block = 3; continue; }
                case 6:
                    l2 = 1L;
                    arg1 = arg1 + l2;
                    arg3 = arg3 - arg2;
                    block = 3; continue;
                case 7:
                    iA0 = Long.compare(l2, l0);
                    if (iA0 != 0) { block = 9; continue; }
                case 8:
                    arg3 = arg3 / arg4;
                    return arg3;
                case 9:
                    l4 = arg2;
                    l6 = arg4;
                    oA0 = api.kotlinx.datetime.internal.MathKt.multiplyAndDivide(l2, l4, l6);
                    lA1 = ((api.kotlinx.datetime.internal.DivRemResult) oA0).component1();
                    l0 = ((api.kotlinx.datetime.internal.DivRemResult) oA0).component2();
                    l2 = arg3 / arg4;
                    arg3 = arg3 % arg4;
                    lA3 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(arg3, l0);
                    lA3 = lA3 / arg4;
                    lA3 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(l2, lA3);
                    arg1 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(lA1, lA3);
                    return arg1;
            }
        }
    }

    /** multiplyAndAdd(JJJ)J */
    public static long multiplyAndAdd(long arg1, long arg2, long arg3) throws Throwable {
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(arg1, l0);
                    if (i2 <= 0) { block = 3; continue; }
                case 1:
                    i3 = Long.compare(arg3, l0);
                    if (i3 >= 0) { block = 3; continue; }
                case 2:
                    l0 = -1L;
                    arg1 = arg1 + l0;
                    arg3 = arg3 + arg2;
                    block = 6; continue;
                case 3:
                    if (i2 >= 0) { block = 6; continue; }
                case 4:
                    i0 = Long.compare(arg3, l0);
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    l0 = 1L;
                    arg1 = arg1 + l0;
                    arg3 = arg3 - arg2;
                case 6:
                    arg1 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(arg1, arg2);
                    arg1 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(arg1, arg3);
                    return arg1;
            }
        }
    }

    /** multiplyAndDivide(JJJ)Lkotlinx/datetime/internal/DivRemResult; */
    public static Object multiplyAndDivide(long arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i14 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1;
                    l2 = arg2;
                    l4 = 0L;
                    i6 = Long.compare(l0, l4);
                    if (i6 == 0) { block = 33; continue; }
                case 1:
                    i7 = Long.compare(l2, l4);
                    if (i7 != 0) { block = 3; continue; }
                case 2:
                    block = 33; continue;
                case 3:
                    l8 = api.kotlinx.datetime.internal.MathKt.safeMultiplyOrZero(arg1, arg2);
                    i10 = Long.compare(l8, l4);
                    if (i10 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.kotlinx.datetime.internal.DivRemResult.$allocate();
                    l1 = l8 / arg3;
                    l8 = l8 % arg3;
                    ((api.kotlinx.datetime.internal.DivRemResult) o0).$init(l1, l8);
                    return o0;
                case 5:
                    i8 = Long.compare(l2, arg3);
                    if (i8 != 0) { block = 7; continue; }
                case 6:
                    o2 = api.kotlinx.datetime.internal.DivRemResult.$allocate();
                    ((api.kotlinx.datetime.internal.DivRemResult) o2).$init(l0, l4);
                    return o2;
                case 7:
                    i8 = Long.compare(l0, arg3);
                    if (i8 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.kotlinx.datetime.internal.DivRemResult.$allocate();
                    ((api.kotlinx.datetime.internal.DivRemResult) o0).$init(l2, l4);
                    return o0;
                case 9:
                    l8 = -1L;
                    if (i6 < 0) { block = 11; continue; }
                case 10:
                    l10 = l4;
                    block = 12; continue;
                case 11:
                    l10 = l8;
                case 12:
                    if (i7 < 0) { block = 14; continue; }
                case 13:
                    l8 = l4;
                case 14:
                    l6 = 4294967295L;
                    l12 = l0 & l6;
                    i14 = 32;
                    l0 = l0 >> i14;
                    l0 = l0 & l6;
                    l15 = l2 & l6;
                    l2 = l2 >> i14;
                    l2 = l2 & l6;
                    l17 = l10 * l2;
                    l19 = l0 * l8;
                    l17 = l17 + l19;
                    l10 = l10 * l15;
                    l19 = l0 * l2;
                    l10 = l10 + l19;
                    l8 = l8 * l12;
                    l10 = l10 + l8;
                    l0 = l0 * l15;
                    l2 = l2 * l12;
                    l12 = l12 * l15;
                    l8 = l12 & l6;
                    l15 = l0 & l6;
                    l19 = l2 & l6;
                    l15 = l15 + l19;
                    l12 = l12 >> i14;
                    l12 = l12 & l6;
                    l15 = l15 + l12;
                    l12 = l15 & l6;
                    l15 = l15 >> i14;
                    l15 = l15 & l6;
                    l19 = l10 & l6;
                    l15 = l15 + l19;
                    l0 = l0 >> i14;
                    l0 = l0 & l6;
                    l15 = l15 + l0;
                    l0 = l2 >> i14;
                    l0 = l0 & l6;
                    l15 = l15 + l0;
                    l0 = l15 & l6;
                    l2 = l15 >> i14;
                    l2 = l2 & l6;
                    l10 = l10 >> i14;
                    l10 = l10 & l6;
                    l2 = l2 + l10;
                    l6 = l17 & l6;
                    l2 = l2 + l6;
                    l6 = l12 << i14;
                    l6 = l6 | l8;
                    l2 = l2 << i14;
                    l0 = l0 | l2;
                    i2 = 63;
                    l8 = l0 >> i2;
                    l10 = 1L;
                    l8 = l8 & l10;
                    i3 = Long.compare(l8, l10);
                    i8 = 1;
                    i9 = -1;
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    i3 = i9;
                    block = 17; continue;
                case 16:
                    i3 = i8;
                case 17:
                    if (i3 != i9) { block = 20; continue; }
                case 18:
                    l6 = ~l6;
                    l6 = l6 + l10;
                    l0 = ~l0;
                    i12 = Long.compare(l6, l4);
                    if (i12 != 0) { block = 20; continue; }
                case 19:
                    l0 = l0 + l10;
                case 20:
                    i12 = 127;
                    l13 = l4;
                    l15 = l13;
                case 21:
                    if (i9 >= i12) { block = 32; continue; }
                case 22:
                    i9 = 64;
                    if (i12 >= i9) { block = 25; continue; }
                case 23:
                    l17 = l6 >> i12;
                case 24:
                    l17 = l17 & l10;
                    block = 26; continue;
                case 25:
                    i9 = i12 + -64;
                    l17 = l0 >> i9;
                    block = 24; continue;
                case 26:
                    l15 = l15 << i8;
                    l15 = l15 | l17;
                    i9 = Long.compare(l15, arg3);
                    if (i9 >= 0) { block = 28; continue; }
                case 27:
                    i9 = Long.compare(l15, l4);
                    if (i9 >= 0) { block = 30; continue; }
                case 28:
                    l15 = l15 - arg3;
                    if (i12 >= i2) { block = 31; continue; }
                case 29:
                    l17 = l10 << i12;
                    l13 = l13 | l17;
                case 30:
                    i12 = i12 + -1;
                    i9 = -1;
                    block = 21; continue;
                case 31:
                    o0 = api.java.lang.ArithmeticException.$allocate();
                    o1 = "The result of a multiplication followed by division overflows a long";
                    ((api.java.lang.ArithmeticException) o0).$init(o1);
                    throw (Throwable) o0;
                case 32:
                    o0 = api.kotlinx.datetime.internal.DivRemResult.$allocate();
                    l1 = (long) i3;
                    l13 = l13 * l1;
                    l1 = l1 * l15;
                    ((api.kotlinx.datetime.internal.DivRemResult) o0).$init(l13, l1);
                    return o0;
                case 33:
                    o0 = api.kotlinx.datetime.internal.DivRemResult.$allocate();
                    ((api.kotlinx.datetime.internal.DivRemResult) o0).$init(l4, l4);
                    return o0;
            }
        }
    }

    /** safeMultiplyOrZero(JJ)J */
    public static long safeMultiplyOrZero(long arg1, long arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -1L;
                    i0 = Long.compare(arg2, l0);
                    l1 = 0L;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg2 = -9223372036854775808L;
                    iA2 = Long.compare(arg1, arg2);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    return l1;
                case 3:
                    arg1 = -arg1;
                    return arg1;
                case 4:
                    l3 = 1L;
                    i0 = Long.compare(arg2, l3);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    l3 = arg1 * arg2;
                    arg2 = l3 / arg2;
                    iA0 = Long.compare(arg2, arg1);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    return l1;
                case 8:
                    return l3;
            }
        }
    }
}
