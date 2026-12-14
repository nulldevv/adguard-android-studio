package lowered.com.fasterxml.jackson.core.io;

/** com.fasterxml.jackson.core.io.NumberInput */
public final class NumberInput {
    public static final long L_BILLION = 1000000000L;
    public static String MAX_LONG_STR;
    public static String MIN_LONG_STR_NO_SIGN;
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l0 = 0L;
        l0 = -9223372036854775808L;
        o0 = api.java.lang.String.valueOf(l0);
        i1 = 1;
        o0 = ((api.java.lang.String) o0).substring(i1);
        api.com.fasterxml.jackson.core.io.NumberInput.MIN_LONG_STR_NO_SIGN = o0;
        l0 = 9223372036854775807L;
        o0 = api.java.lang.String.valueOf(l0);
        api.com.fasterxml.jackson.core.io.NumberInput.MAX_LONG_STR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _badBD(Ljava/lang/String;)Ljava/lang/NumberFormatException; */
    public static Object _badBD(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.NumberFormatException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Value \"";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "\" can not be represented as BigDecimal";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.NumberFormatException) o0).$init(arg1);
        return o0;
    }

    /** inLongRange(Ljava/lang/String;Z)Z */
    public static int inLongRange(Object arg1, int arg2) throws Throwable {
        Object o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.fasterxml.jackson.core.io.NumberInput.MIN_LONG_STR_NO_SIGN;
                    block = 3; continue;
                case 2:
                    oA1 = api.com.fasterxml.jackson.core.io.NumberInput.MAX_LONG_STR;
                case 3:
                    i0 = ((api.java.lang.String) oA1).length();
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 1;
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    i1 = i3;
                case 8:
                    if (i1 >= i0) { block = 15; continue; }
                case 9:
                    i4 = ((api.java.lang.String) arg1).charAt(i1);
                    i5 = ((api.java.lang.String) oA1).charAt(i1);
                    i4 = i4 - i5;
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    if (i4 >= 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    return i2;
                case 14:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 15:
                    return i2;
            }
        }
    }

    /** inLongRange([CIIZ)Z */
    public static int inLongRange$2(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    oA3 = api.com.fasterxml.jackson.core.io.NumberInput.MIN_LONG_STR_NO_SIGN;
                    block = 3; continue;
                case 2:
                    oA3 = api.com.fasterxml.jackson.core.io.NumberInput.MAX_LONG_STR;
                case 3:
                    i0 = ((api.java.lang.String) oA3).length();
                    i1 = 1;
                    if (arg3 >= i0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (arg3 <= i0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    arg3 = i2;
                case 8:
                    if (arg3 >= i0) { block = 15; continue; }
                case 9:
                    i3 = arg2 + arg3;
                    i3 = ((char[]) arg1)[i3];
                    i4 = ((api.java.lang.String) oA3).charAt(arg3);
                    i3 = i3 - i4;
                    if (i3 == 0) { block = 14; continue; }
                case 10:
                    if (i3 >= 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
                case 14:
                    arg3 = arg3 + 1;
                    block = 8; continue;
                case 15:
                    return i1;
            }
        }
    }

    /** parseAsDouble(Ljava/lang/String;D)D */
    public static double parseAsDouble(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        int i0 = 0;
        long lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(bits1);
                case 2:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return Double.longBitsToDouble(bits1);
                case 4:
                    try {
                        lA0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return Double.longBitsToDouble(lA0);
                case 6:
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** parseAsInt(Ljava/lang/String;I)I */
    public static int parseAsInt(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 9; continue; }
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 43;
                    i4 = 1;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg1).substring(i4);
                    i0 = ((api.java.lang.String) arg1).length();
                    block = 9; continue;
                case 7:
                    i3 = 45;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i1 = i4;
                case 9:
                    if (i1 >= i0) { block = 17; continue; }
                case 10:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 57;
                    if (i2 > i3) { block = 14; continue; }
                case 11:
                    i3 = 48;
                    if (i2 >= i3) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i1 + 1;
                    block = 9; continue;
                case 14:
                    try {
                        lA0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    iA0 = (int) Double.longBitsToDouble(lA0);
                    return iA0;
                case 16:
                    return arg2;
                case 17:
                    try {
                        iA0 = api.java.lang.Integer.parseInt(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    return iA0;
                case 19:
                    return arg2;
            }
        }
    }

    /** parseAsLong(Ljava/lang/String;J)J */
    public static long parseAsLong(Object arg1, long arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 9; continue; }
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 43;
                    i4 = 1;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg1).substring(i4);
                    i0 = ((api.java.lang.String) arg1).length();
                    block = 9; continue;
                case 7:
                    i3 = 45;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i1 = i4;
                case 9:
                    if (i1 >= i0) { block = 17; continue; }
                case 10:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 57;
                    if (i2 > i3) { block = 14; continue; }
                case 11:
                    i3 = 48;
                    if (i2 >= i3) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i1 + 1;
                    block = 9; continue;
                case 14:
                    try {
                        lA0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    lA0 = (long) Double.longBitsToDouble(lA0);
                    return lA0;
                case 16:
                    return arg2;
                case 17:
                    try {
                        lA0 = api.java.lang.Long.parseLong(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    return lA0;
                case 19:
                    return arg2;
            }
        }
    }

    /** parseBigDecimal(Ljava/lang/String;)Ljava/math/BigDecimal; */
    public static Object parseBigDecimal(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.math.BigDecimal.$allocate();
                        ((api.java.math.BigDecimal) o0).$init$2(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput._badBD(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseBigDecimal([C)Ljava/math/BigDecimal; */
    public static Object parseBigDecimal$2(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal(arg1, i1, i0);
        return arg1;
    }

    /** parseBigDecimal([CII)Ljava/math/BigDecimal; */
    public static Object parseBigDecimal$3(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.math.BigDecimal.$allocate();
                        ((api.java.math.BigDecimal) o0).$init(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3);
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput._badBD(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseDouble(Ljava/lang/String;)D */
    public static double parseDouble(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "2.2250738585072012e-308";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 1L;
                    return Double.longBitsToDouble(l0);
                case 2:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** parseInt(Ljava/lang/String;)I */
    public static int parseInt(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = ((api.java.lang.String) arg1).length();
                    i3 = 45;
                    i4 = 1;
                    if (i1 != i3) { block = 2; continue; }
                case 1:
                    i0 = i4;
                case 2:
                    i3 = 2;
                    i5 = 10;
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    if (i2 == i4) { block = 7; continue; }
                case 4:
                    if (i2 <= i5) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = ((api.java.lang.String) arg1).charAt(i4);
                    i4 = i3;
                    block = 10; continue;
                case 7:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
                case 8:
                    i6 = 9;
                    if (i2 <= i6) { block = 10; continue; }
                case 9:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
                case 10:
                    i6 = 57;
                    if (i1 > i6) { block = 34; continue; }
                case 11:
                    i7 = 48;
                    if (i1 >= i7) { block = 13; continue; }
                case 12:
                    block = 34; continue;
                case 13:
                    i1 = i1 - i7;
                    if (i4 >= i2) { block = 31; continue; }
                case 14:
                    i8 = i4 + 1;
                    i9 = ((api.java.lang.String) arg1).charAt(i4);
                    if (i9 > i6) { block = 30; continue; }
                case 15:
                    if (i9 >= i7) { block = 17; continue; }
                case 16:
                    block = 30; continue;
                case 17:
                    i1 = i1 * 10;
                    i9 = i9 - i7;
                    i1 = i1 + i9;
                    if (i8 >= i2) { block = 31; continue; }
                case 18:
                    i4 = i4 + i3;
                    i3 = ((api.java.lang.String) arg1).charAt(i8);
                    if (i3 > i6) { block = 29; continue; }
                case 19:
                    if (i3 >= i7) { block = 21; continue; }
                case 20:
                    block = 29; continue;
                case 21:
                    i1 = i1 * 10;
                    i3 = i3 - i7;
                    i1 = i1 + i3;
                    if (i4 >= i2) { block = 31; continue; }
                case 22:
                    i3 = i4 + 1;
                    i4 = ((api.java.lang.String) arg1).charAt(i4);
                    if (i4 > i6) { block = 28; continue; }
                case 23:
                    if (i4 >= i7) { block = 25; continue; }
                case 24:
                    block = 28; continue;
                case 25:
                    i1 = i1 * i5;
                    i4 = i4 + -48;
                    i1 = i1 + i4;
                    if (i3 < i2) { block = 27; continue; }
                case 26:
                    block = 31; continue;
                case 27:
                    i4 = i3;
                    block = 22; continue;
                case 28:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
                case 29:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
                case 30:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
                case 31:
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    i1 = -i1;
                case 33:
                    return i1;
                case 34:
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    return iA0;
            }
        }
    }

    /** parseInt([CII)I */
    public static int parseInt$2(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg3;
                    i0 = i0 + -1;
                    i0 = ((char[]) arg1)[i0];
                    i0 = i0 + -48;
                    switch (arg3) {
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    i1 = 0x5f5e100;
                    arg2 = arg2 * i1;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 3:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    i1 = 0x989680;
                    arg2 = arg2 * i1;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 4:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    i1 = 0xf4240;
                    arg2 = arg2 * i1;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 5:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    i1 = 0x186a0;
                    arg2 = arg2 * i1;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 6:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    arg2 = arg2 * 10000;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 7:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    arg2 = arg2 * 1000;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 8:
                    arg3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg2 = arg2 + -48;
                    arg2 = arg2 * 100;
                    i0 = i0 + arg2;
                    arg2 = arg3;
                case 9:
                    iA0 = ((char[]) arg1)[arg2];
                    iA0 = iA0 + -48;
                    iA0 = iA0 * 10;
                    i0 = i0 + iA0;
                case 10:
                    return i0;
            }
        }
    }

    /** parseLong(Ljava/lang/String;)J */
    public static long parseLong(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 9;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    iA0 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1);
                    l0 = (long) iA0;
                    return l0;
                case 2:
                    l0 = api.java.lang.Long.parseLong(arg1);
                    return l0;
            }
        }
    }

    /** parseLong([CII)J */
    public static long parseLong$2(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L, lA0 = 0L;
        i0 = 9;
        arg3 = arg3 - i0;
        i1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1, arg2, arg3);
        l1 = (long) i1;
        l3 = 1000000000L;
        l1 = l1 * l3;
        arg2 = arg2 + arg3;
        iA0 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1, arg2, i0);
        lA0 = (long) iA0;
        l1 = l1 + lA0;
        return l1;
    }
}
