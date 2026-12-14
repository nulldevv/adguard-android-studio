package lowered.androidx.core.math;

/** androidx.core.math.MathUtils */
public final class MathUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addExact(II)I */
    public static int addExact(int arg1, int arg2) throws Throwable {
        Object o1 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + arg2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    if (arg2 < 0) { block = 5; continue; }
                case 4:
                    arg2 = i2;
                    block = 6; continue;
                case 5:
                    arg2 = i1;
                case 6:
                    if (i3 != arg2) { block = 15; continue; }
                case 7:
                    if (arg1 < 0) { block = 9; continue; }
                case 8:
                    arg1 = i2;
                    block = 10; continue;
                case 9:
                    arg1 = i1;
                case 10:
                    if (i0 < 0) { block = 12; continue; }
                case 11:
                    i1 = i2;
                case 12:
                    if (arg1 != i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 15:
                    return i0;
            }
        }
    }

    /** addExact(JJ)J */
    public static long addExact$2(long arg1, long arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1 + arg2;
                    l2 = 0L;
                    iA0 = Long.compare(arg1, l2);
                    iA1 = 0;
                    oA1 = null;
                    i4 = 1;
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    i5 = i4;
                    block = 3; continue;
                case 2:
                    i5 = iA1;
                case 3:
                    iA2 = Long.compare(arg2, l2);
                    if (iA2 < 0) { block = 5; continue; }
                case 4:
                    iA2 = i4;
                    block = 6; continue;
                case 5:
                    iA2 = iA1;
                case 6:
                    if (i5 != iA2) { block = 15; continue; }
                case 7:
                    if (iA0 < 0) { block = 9; continue; }
                case 8:
                    iA0 = i4;
                    block = 10; continue;
                case 9:
                    iA0 = iA1;
                case 10:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 < 0) { block = 12; continue; }
                case 11:
                    iA1 = i4;
                case 12:
                    if (iA0 != iA1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 15:
                    return l0;
            }
        }
    }

    /** clamp(DDD)D */
    public static double clamp(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(bits1);
                case 2:
                    iA2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits2));
                    if (iA2 <= 0) { block = 4; continue; }
                case 3:
                    return Double.longBitsToDouble(bits2);
                case 4:
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** clamp(FFF)F */
    public static float clamp$2(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(bits1);
                case 2:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(bits2);
                case 4:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** clamp(III)I */
    public static int clamp$3(int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg1 <= arg3) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    return arg1;
            }
        }
    }

    /** clamp(JJJ)J */
    public static long clamp$4(long arg1, long arg2, long arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    iA2 = Long.compare(arg1, arg3);
                    if (iA2 <= 0) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    return arg1;
            }
        }
    }

    /** decrementExact(I)I */
    public static int decrementExact(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + -1;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    o0 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** decrementExact(J)J */
    public static long decrementExact$2(long arg1) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 1L;
                    arg1 = arg1 - l0;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** incrementExact(I)I */
    public static int incrementExact(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x7fffffff;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + 1;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    o0 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** incrementExact(J)J */
    public static long incrementExact$2(long arg1) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 9223372036854775807L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 1L;
                    arg1 = arg1 + l0;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** multiplyExact(II)I */
    public static int multiplyExact(int arg1, int arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 * arg2;
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    if (arg2 == 0) { block = 6; continue; }
                case 2:
                    i1 = i0 / arg1;
                    if (i1 != arg2) { block = 5; continue; }
                case 3:
                    arg2 = i0 / arg2;
                    if (arg2 != arg1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 6:
                    return i0;
            }
        }
    }

    /** multiplyExact(JJ)J */
    public static long multiplyExact$2(long arg1, long arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i2 = 0, i4 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1 * arg2;
                    l2 = 0L;
                    i4 = Long.compare(arg1, l2);
                    if (i4 == 0) { block = 6; continue; }
                case 1:
                    i2 = Long.compare(arg2, l2);
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    l2 = l0 / arg1;
                    i2 = Long.compare(l2, arg2);
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    arg2 = l0 / arg2;
                    iA0 = Long.compare(arg2, arg1);
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 6:
                    return l0;
            }
        }
    }

    /** negateExact(I)I */
    public static int negateExact(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = -arg1;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    o0 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** negateExact(J)J */
    public static long negateExact$2(long arg1) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = -arg1;
                    return arg1;
                case 2:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** subtractExact(II)I */
    public static int subtractExact(int arg1, int arg2) throws Throwable {
        Object o1 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 - arg2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    if (arg2 >= 0) { block = 5; continue; }
                case 4:
                    arg2 = i2;
                    block = 6; continue;
                case 5:
                    arg2 = i1;
                case 6:
                    if (i3 == arg2) { block = 15; continue; }
                case 7:
                    if (arg1 >= 0) { block = 9; continue; }
                case 8:
                    arg1 = i2;
                    block = 10; continue;
                case 9:
                    arg1 = i1;
                case 10:
                    if (i0 >= 0) { block = 12; continue; }
                case 11:
                    i1 = i2;
                case 12:
                    if (arg1 != i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 15:
                    return i0;
            }
        }
    }

    /** subtractExact(JJ)J */
    public static long subtractExact$2(long arg1, long arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1 - arg2;
                    l2 = 0L;
                    iA0 = Long.compare(arg1, l2);
                    iA1 = 0;
                    oA1 = null;
                    i4 = 1;
                    if (iA0 >= 0) { block = 2; continue; }
                case 1:
                    i5 = i4;
                    block = 3; continue;
                case 2:
                    i5 = iA1;
                case 3:
                    iA2 = Long.compare(arg2, l2);
                    if (iA2 >= 0) { block = 5; continue; }
                case 4:
                    iA2 = i4;
                    block = 6; continue;
                case 5:
                    iA2 = iA1;
                case 6:
                    if (i5 == iA2) { block = 15; continue; }
                case 7:
                    if (iA0 >= 0) { block = 9; continue; }
                case 8:
                    iA0 = i4;
                    block = 10; continue;
                case 9:
                    iA0 = iA1;
                case 10:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 >= 0) { block = 12; continue; }
                case 11:
                    iA1 = i4;
                case 12:
                    if (iA0 != iA1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 15:
                    return l0;
            }
        }
    }

    /** toIntExact(J)I */
    public static int toIntExact(long arg1) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    l0 = -2147483648L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    iA0 = (int) arg1;
                    return iA0;
                case 3:
                    oA0 = api.java.lang.ArithmeticException.$allocate();
                    oA1 = "integer overflow";
                    ((api.java.lang.ArithmeticException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }
}
