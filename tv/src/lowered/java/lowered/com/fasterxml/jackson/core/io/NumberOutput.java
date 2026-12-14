package lowered.com.fasterxml.jackson.core.io;

/** com.fasterxml.jackson.core.io.NumberOutput */
public final class NumberOutput {
    public static int BILLION;
    public static long BILLION_L;
    public static long MAX_INT_AS_LONG;
    public static int MILLION;
    public static long MIN_INT_AS_LONG;
    public static String SMALLEST_INT;
    public static String SMALLEST_LONG;
    /** [I */
    public static int[] TRIPLET_TO_CHARS;
    /** [Ljava/lang/String; */
    public static String[] sSmallIntStrs;
    /** [Ljava/lang/String; */
    public static String[] sSmallIntStrs2;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    o0 = api.java.lang.String.valueOf$2(i0);
                    api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_INT = o0;
                    l0 = -9223372036854775808L;
                    o0 = api.java.lang.String.valueOf(l0);
                    api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_LONG = o0;
                    i0 = 1000;
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS = o0;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = 10;
                    if (i1 >= i3) { block = 9; continue; }
                case 2:
                    i4 = i0;
                case 3:
                    if (i4 >= i3) { block = 8; continue; }
                case 4:
                    i5 = i0;
                case 5:
                    if (i5 >= i3) { block = 7; continue; }
                case 6:
                    i6 = i1 + 48;
                    i6 = i6 << 16;
                    i7 = i4 + 48;
                    i7 = i7 << 8;
                    i6 = i6 | i7;
                    i7 = i5 + 48;
                    i6 = i6 | i7;
                    o7 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i8 = i2 + 1;
                    ((int[]) o7)[i2] = i6;
                    i5 = i5 + 1;
                    i2 = i8;
                    block = 5; continue;
                case 7:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    o12 = "9";
                    o13 = "10";
                    o3 = "0";
                    o4 = "1";
                    o5 = "2";
                    o6 = "3";
                    o7 = "4";
                    o8 = "5";
                    o9 = "6";
                    o10 = "7";
                    o11 = "8";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13};
                    api.com.fasterxml.jackson.core.io.NumberOutput.sSmallIntStrs = o0;
                    o9 = "-9";
                    o10 = "-10";
                    o1 = "-1";
                    o2 = "-2";
                    o3 = "-3";
                    o4 = "-4";
                    o5 = "-5";
                    o6 = "-6";
                    o7 = "-7";
                    o8 = "-8";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
                    api.com.fasterxml.jackson.core.io.NumberOutput.sSmallIntStrs2 = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _full3(I[BI)I */
    public static int _full3(int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
        arg1 = ((int[]) o0)[arg1];
        i0 = arg3 + 1;
        i1 = arg1 >> 16;
        i1 = (byte) i1;
        ((byte[]) arg2)[arg3] = (byte) i1;
        i1 = arg3 + 2;
        i2 = arg1 >> 8;
        i2 = (byte) i2;
        ((byte[]) arg2)[i0] = (byte) i2;
        arg3 = arg3 + 3;
        arg1 = (byte) arg1;
        ((byte[]) arg2)[i1] = (byte) arg1;
        return arg3;
    }

    /** _full3(I[CI)I */
    public static int _full3$2(int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
        arg1 = ((int[]) o0)[arg1];
        i0 = arg3 + 1;
        i1 = arg1 >> 16;
        i1 = (char) i1;
        ((char[]) arg2)[arg3] = (char) i1;
        i1 = arg3 + 2;
        i2 = arg1 >> 8;
        i2 = i2 & 127;
        i2 = (char) i2;
        ((char[]) arg2)[i0] = (char) i2;
        arg3 = arg3 + 3;
        arg1 = arg1 & 127;
        arg1 = (char) arg1;
        ((char[]) arg2)[i1] = (char) arg1;
        return arg3;
    }

    /** _leading3(I[BI)I */
    public static int _leading3(int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i0 = ((int[]) o0)[arg1];
                    i1 = 9;
                    if (arg1 <= i1) { block = 4; continue; }
                case 1:
                    i1 = 99;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    arg1 = arg3 + 1;
                    i1 = i0 >> 16;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                    arg3 = arg1;
                case 3:
                    arg1 = arg3 + 1;
                    i1 = i0 >> 8;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                    arg3 = arg1;
                case 4:
                    arg1 = arg3 + 1;
                    i0 = (byte) i0;
                    ((byte[]) arg2)[arg3] = (byte) i0;
                    return arg1;
            }
        }
    }

    /** _leading3(I[CI)I */
    public static int _leading3$2(int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i0 = ((int[]) o0)[arg1];
                    i1 = 9;
                    if (arg1 <= i1) { block = 4; continue; }
                case 1:
                    i1 = 99;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    arg1 = arg3 + 1;
                    i1 = i0 >> 16;
                    i1 = (char) i1;
                    ((char[]) arg2)[arg3] = (char) i1;
                    arg3 = arg1;
                case 3:
                    arg1 = arg3 + 1;
                    i1 = i0 >> 8;
                    i1 = i1 & 127;
                    i1 = (char) i1;
                    ((char[]) arg2)[arg3] = (char) i1;
                    arg3 = arg1;
                case 4:
                    arg1 = arg3 + 1;
                    i0 = i0 & 127;
                    i0 = (char) i0;
                    ((char[]) arg2)[arg3] = (char) i0;
                    return arg1;
            }
        }
    }

    /** _outputFullBillion(I[BI)I */
    public static int _outputFullBillion(int arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = arg1 / 1000;
        i1 = i0 * 1000;
        arg1 = arg1 - i1;
        i1 = i0 / 1000;
        i2 = i1 * 1000;
        i0 = i0 - i2;
        o2 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
        i1 = ((int[]) o2)[i1];
        i3 = arg3 + 1;
        i4 = i1 >> 16;
        i4 = (byte) i4;
        ((byte[]) arg2)[arg3] = (byte) i4;
        i4 = arg3 + 2;
        i5 = i1 >> 8;
        i5 = (byte) i5;
        ((byte[]) arg2)[i3] = (byte) i5;
        i3 = arg3 + 3;
        i1 = (byte) i1;
        ((byte[]) arg2)[i4] = (byte) i1;
        i0 = ((int[]) o2)[i0];
        i1 = arg3 + 4;
        i4 = i0 >> 16;
        i4 = (byte) i4;
        ((byte[]) arg2)[i3] = (byte) i4;
        i3 = arg3 + 5;
        i4 = i0 >> 8;
        i4 = (byte) i4;
        ((byte[]) arg2)[i1] = (byte) i4;
        i1 = arg3 + 6;
        i0 = (byte) i0;
        ((byte[]) arg2)[i3] = (byte) i0;
        arg1 = ((int[]) o2)[arg1];
        i0 = arg3 + 7;
        i2 = arg1 >> 16;
        i2 = (byte) i2;
        ((byte[]) arg2)[i1] = (byte) i2;
        i1 = arg3 + 8;
        i2 = arg1 >> 8;
        i2 = (byte) i2;
        ((byte[]) arg2)[i0] = (byte) i2;
        arg3 = arg3 + 9;
        arg1 = (byte) arg1;
        ((byte[]) arg2)[i1] = (byte) arg1;
        return arg3;
    }

    /** _outputFullBillion(I[CI)I */
    public static int _outputFullBillion$2(int arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = arg1 / 1000;
        i1 = i0 * 1000;
        arg1 = arg1 - i1;
        i1 = i0 / 1000;
        o2 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
        i3 = ((int[]) o2)[i1];
        i4 = arg3 + 1;
        i5 = i3 >> 16;
        i5 = (char) i5;
        ((char[]) arg2)[arg3] = (char) i5;
        i5 = arg3 + 2;
        i6 = i3 >> 8;
        i6 = i6 & 127;
        i6 = (char) i6;
        ((char[]) arg2)[i4] = (char) i6;
        i4 = arg3 + 3;
        i3 = i3 & 127;
        i3 = (char) i3;
        ((char[]) arg2)[i5] = (char) i3;
        i1 = i1 * 1000;
        i0 = i0 - i1;
        i0 = ((int[]) o2)[i0];
        i1 = arg3 + 4;
        i3 = i0 >> 16;
        i3 = (char) i3;
        ((char[]) arg2)[i4] = (char) i3;
        i3 = arg3 + 5;
        i4 = i0 >> 8;
        i4 = i4 & 127;
        i4 = (char) i4;
        ((char[]) arg2)[i1] = (char) i4;
        i1 = arg3 + 6;
        i0 = i0 & 127;
        i0 = (char) i0;
        ((char[]) arg2)[i3] = (char) i0;
        arg1 = ((int[]) o2)[arg1];
        i0 = arg3 + 7;
        i2 = arg1 >> 16;
        i2 = (char) i2;
        ((char[]) arg2)[i1] = (char) i2;
        i1 = arg3 + 8;
        i2 = arg1 >> 8;
        i2 = i2 & 127;
        i2 = (char) i2;
        ((char[]) arg2)[i0] = (char) i2;
        arg3 = arg3 + 9;
        arg1 = arg1 & 127;
        arg1 = (char) arg1;
        ((char[]) arg2)[i1] = (char) arg1;
        return arg3;
    }

    /** _outputSmallestI([BI)I */
    public static int _outputSmallestI(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_INT;
                    i0 = ((api.java.lang.String) o0).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = arg2 + 1;
                    o3 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_INT;
                    i3 = ((api.java.lang.String) o3).charAt(i1);
                    i3 = (byte) i3;
                    ((byte[]) arg1)[arg2] = (byte) i3;
                    i1 = i1 + 1;
                    arg2 = i2;
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** _outputSmallestI([CI)I */
    public static int _outputSmallestI$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_INT;
        i1 = ((api.java.lang.String) o0).length();
        i2 = 0;
        o2 = null;
        ((api.java.lang.String) o0).getChars(i2, i1, arg1, arg2);
        arg2 = arg2 + i1;
        return arg2;
    }

    /** _outputSmallestL([BI)I */
    public static int _outputSmallestL(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_LONG;
                    i0 = ((api.java.lang.String) o0).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = arg2 + 1;
                    o3 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_LONG;
                    i3 = ((api.java.lang.String) o3).charAt(i1);
                    i3 = (byte) i3;
                    ((byte[]) arg1)[arg2] = (byte) i3;
                    i1 = i1 + 1;
                    arg2 = i2;
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** _outputSmallestL([CI)I */
    public static int _outputSmallestL$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.SMALLEST_LONG;
        i1 = ((api.java.lang.String) o0).length();
        i2 = 0;
        o2 = null;
        ((api.java.lang.String) o0).getChars(i2, i1, arg1, arg2);
        arg2 = arg2 + i1;
        return arg2;
    }

    /** _outputUptoBillion(I[BI)I */
    public static int _outputUptoBillion(int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.MILLION;
                    if (arg1 >= i0) { block = 4; continue; }
                case 1:
                    i0 = 1000;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(arg1, arg2, arg3);
                    return arg1;
                case 3:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputUptoMillion(arg2, arg3, i0, arg1);
                    return arg1;
                case 4:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    i1 = i0 / 1000;
                    i2 = i1 * 1000;
                    i0 = i0 - i2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(i1, arg2, arg3);
                    o1 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i0 = ((int[]) o1)[i0];
                    i2 = arg3 + 1;
                    i3 = i0 >> 16;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[arg3] = (byte) i3;
                    i3 = arg3 + 2;
                    i4 = i0 >> 8;
                    i4 = (byte) i4;
                    ((byte[]) arg2)[i2] = (byte) i4;
                    i2 = arg3 + 3;
                    i0 = (byte) i0;
                    ((byte[]) arg2)[i3] = (byte) i0;
                    arg1 = ((int[]) o1)[arg1];
                    i0 = arg3 + 4;
                    i1 = arg1 >> 16;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[i2] = (byte) i1;
                    i1 = arg3 + 5;
                    i2 = arg1 >> 8;
                    i2 = (byte) i2;
                    ((byte[]) arg2)[i0] = (byte) i2;
                    arg3 = arg3 + 6;
                    arg1 = (byte) arg1;
                    ((byte[]) arg2)[i1] = (byte) arg1;
                    return arg3;
            }
        }
    }

    /** _outputUptoBillion(I[CI)I */
    public static int _outputUptoBillion$2(int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.MILLION;
                    if (arg1 >= i0) { block = 4; continue; }
                case 1:
                    i0 = 1000;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(arg1, arg2, arg3);
                    return arg1;
                case 3:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputUptoMillion$2(arg2, arg3, i0, arg1);
                    return arg1;
                case 4:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    i1 = i0 / 1000;
                    i2 = i1 * 1000;
                    i0 = i0 - i2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(i1, arg2, arg3);
                    o1 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i0 = ((int[]) o1)[i0];
                    i2 = arg3 + 1;
                    i3 = i0 >> 16;
                    i3 = (char) i3;
                    ((char[]) arg2)[arg3] = (char) i3;
                    i3 = arg3 + 2;
                    i4 = i0 >> 8;
                    i4 = i4 & 127;
                    i4 = (char) i4;
                    ((char[]) arg2)[i2] = (char) i4;
                    i2 = arg3 + 3;
                    i0 = i0 & 127;
                    i0 = (char) i0;
                    ((char[]) arg2)[i3] = (char) i0;
                    arg1 = ((int[]) o1)[arg1];
                    i0 = arg3 + 4;
                    i1 = arg1 >> 16;
                    i1 = (char) i1;
                    ((char[]) arg2)[i2] = (char) i1;
                    i1 = arg3 + 5;
                    i2 = arg1 >> 8;
                    i2 = i2 & 127;
                    i2 = (char) i2;
                    ((char[]) arg2)[i0] = (char) i2;
                    arg3 = arg3 + 6;
                    arg1 = arg1 & 127;
                    arg1 = (char) arg1;
                    ((char[]) arg2)[i1] = (char) arg1;
                    return arg3;
            }
        }
    }

    /** _outputUptoMillion([BIII)I */
    public static int _outputUptoMillion(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i1 = ((int[]) o0)[arg3];
                    i2 = 9;
                    if (arg3 <= i2) { block = 4; continue; }
                case 1:
                    i2 = 99;
                    if (arg3 <= i2) { block = 3; continue; }
                case 2:
                    arg3 = arg2 + 1;
                    i2 = i1 >> 16;
                    i2 = (byte) i2;
                    ((byte[]) arg1)[arg2] = (byte) i2;
                    arg2 = arg3;
                case 3:
                    arg3 = arg2 + 1;
                    i2 = i1 >> 8;
                    i2 = (byte) i2;
                    ((byte[]) arg1)[arg2] = (byte) i2;
                    arg2 = arg3;
                case 4:
                    arg3 = arg2 + 1;
                    i1 = (byte) i1;
                    ((byte[]) arg1)[arg2] = (byte) i1;
                    arg4 = ((int[]) o0)[arg4];
                    i0 = arg2 + 2;
                    i1 = arg4 >> 16;
                    i1 = (byte) i1;
                    ((byte[]) arg1)[arg3] = (byte) i1;
                    arg3 = arg2 + 3;
                    i1 = arg4 >> 8;
                    i1 = (byte) i1;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    arg2 = arg2 + 4;
                    arg4 = (byte) arg4;
                    ((byte[]) arg1)[arg3] = (byte) arg4;
                    return arg2;
            }
        }
    }

    /** _outputUptoMillion([CIII)I */
    public static int _outputUptoMillion$2(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.TRIPLET_TO_CHARS;
                    i1 = ((int[]) o0)[arg3];
                    i2 = 9;
                    if (arg3 <= i2) { block = 4; continue; }
                case 1:
                    i2 = 99;
                    if (arg3 <= i2) { block = 3; continue; }
                case 2:
                    arg3 = arg2 + 1;
                    i2 = i1 >> 16;
                    i2 = (char) i2;
                    ((char[]) arg1)[arg2] = (char) i2;
                    arg2 = arg3;
                case 3:
                    arg3 = arg2 + 1;
                    i2 = i1 >> 8;
                    i2 = i2 & 127;
                    i2 = (char) i2;
                    ((char[]) arg1)[arg2] = (char) i2;
                    arg2 = arg3;
                case 4:
                    arg3 = arg2 + 1;
                    i1 = i1 & 127;
                    i1 = (char) i1;
                    ((char[]) arg1)[arg2] = (char) i1;
                    arg4 = ((int[]) o0)[arg4];
                    i0 = arg2 + 2;
                    i1 = arg4 >> 16;
                    i1 = (char) i1;
                    ((char[]) arg1)[arg3] = (char) i1;
                    arg3 = arg2 + 3;
                    i1 = arg4 >> 8;
                    i1 = i1 & 127;
                    i1 = (char) i1;
                    ((char[]) arg1)[i0] = (char) i1;
                    arg2 = arg2 + 4;
                    arg4 = arg4 & 127;
                    arg4 = (char) arg4;
                    ((char[]) arg1)[arg3] = (char) arg4;
                    return arg2;
            }
        }
    }

    /** notFinite(D)Z */
    public static int notFinite(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Double.isNaN(Double.longBitsToDouble(bits0));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(bits0));
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** notFinite(F)Z */
    public static int notFinite$2(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits0));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    bits0 = api.java.lang.Float.isInfinite(Float.intBitsToFloat(bits0));
                    if (bits0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    bits0 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    bits0 = 1;
                case 5:
                    return bits0;
            }
        }
    }

    /** outputInt(I[BI)I */
    public static int outputInt(int arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 4; continue; }
                case 1:
                    i0 = -2147483648;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputSmallestI(arg2, arg3);
                    return arg1;
                case 3:
                    i0 = arg3 + 1;
                    i1 = 45;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                    arg1 = -arg1;
                    arg3 = i0;
                case 4:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.MILLION;
                    if (arg1 >= i0) { block = 11; continue; }
                case 5:
                    i0 = 1000;
                    if (arg1 >= i0) { block = 9; continue; }
                case 6:
                    i0 = 10;
                    if (arg1 >= i0) { block = 8; continue; }
                case 7:
                    i0 = arg3 + 1;
                    arg1 = arg1 + 48;
                    arg1 = (byte) arg1;
                    ((byte[]) arg2)[arg3] = (byte) arg1;
                    block = 10; continue;
                case 8:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(arg1, arg2, arg3);
                    block = 10; continue;
                case 9:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(i0, arg2, arg3);
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput._full3(arg1, arg2, arg3);
                case 10:
                    return i0;
                case 11:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.BILLION;
                    if (arg1 < i0) { block = 16; continue; }
                case 12:
                    arg1 = arg1 - i0;
                    if (arg1 < i0) { block = 14; continue; }
                case 13:
                    arg1 = arg1 - i0;
                    i0 = arg3 + 1;
                    i1 = 50;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                    block = 15; continue;
                case 14:
                    i0 = arg3 + 1;
                    i1 = 49;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                case 15:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion(arg1, arg2, i0);
                    return arg1;
                case 16:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    i1 = i0 / 1000;
                    i2 = i1 * 1000;
                    i0 = i0 - i2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(i1, arg2, arg3);
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._full3(i0, arg2, arg3);
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._full3(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** outputInt(I[CI)I */
    public static int outputInt$2(int arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 4; continue; }
                case 1:
                    i0 = -2147483648;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputSmallestI$2(arg2, arg3);
                    return arg1;
                case 3:
                    i0 = arg3 + 1;
                    i1 = 45;
                    ((char[]) arg2)[arg3] = (char) i1;
                    arg1 = -arg1;
                    arg3 = i0;
                case 4:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.MILLION;
                    if (arg1 >= i0) { block = 10; continue; }
                case 5:
                    i0 = 1000;
                    if (arg1 >= i0) { block = 9; continue; }
                case 6:
                    i0 = 10;
                    if (arg1 >= i0) { block = 8; continue; }
                case 7:
                    arg1 = arg1 + 48;
                    arg1 = (char) arg1;
                    ((char[]) arg2)[arg3] = (char) arg1;
                    arg3 = arg3 + 1;
                    return arg3;
                case 8:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(arg1, arg2, arg3);
                    return arg1;
                case 9:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(i0, arg2, arg3);
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._full3$2(arg1, arg2, arg3);
                    return arg1;
                case 10:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.BILLION;
                    if (arg1 < i0) { block = 15; continue; }
                case 11:
                    arg1 = arg1 - i0;
                    if (arg1 < i0) { block = 13; continue; }
                case 12:
                    arg1 = arg1 - i0;
                    i0 = arg3 + 1;
                    i1 = 50;
                    ((char[]) arg2)[arg3] = (char) i1;
                    block = 14; continue;
                case 13:
                    i0 = arg3 + 1;
                    i1 = 49;
                    ((char[]) arg2)[arg3] = (char) i1;
                case 14:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion$2(arg1, arg2, i0);
                    return arg1;
                case 15:
                    i0 = arg1 / 1000;
                    i1 = i0 * 1000;
                    arg1 = arg1 - i1;
                    i1 = i0 / 1000;
                    i2 = i1 * 1000;
                    i0 = i0 - i2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(i1, arg2, arg3);
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._full3$2(i0, arg2, arg3);
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput._full3$2(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** outputLong(J[BI)I */
    public static int outputLong(long arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i4 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 >= 0) { block = 6; continue; }
                case 1:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.MIN_INT_AS_LONG;
                    i0 = Long.compare(arg1, l0);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(iA0, arg2, arg3);
                    return iA0;
                case 3:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput._outputSmallestL(arg2, arg3);
                    return iA0;
                case 5:
                    i0 = arg3 + 1;
                    i1 = 45;
                    ((byte[]) arg2)[arg3] = (byte) i1;
                    arg1 = -arg1;
                    arg3 = i0;
                    block = 8; continue;
                case 6:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.MAX_INT_AS_LONG;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(iA0, arg2, arg3);
                    return iA0;
                case 8:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.BILLION_L;
                    l2 = arg1 / l0;
                    l4 = l2 * l0;
                    arg1 = arg1 - l4;
                    i4 = Long.compare(l2, l0);
                    if (i4 >= 0) { block = 10; continue; }
                case 9:
                    i0 = (int) l2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._outputUptoBillion(i0, arg2, arg3);
                    block = 11; continue;
                case 10:
                    l4 = l2 / l0;
                    l0 = l0 * l4;
                    l2 = l2 - l0;
                    i0 = (int) l4;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3(i0, arg2, arg3);
                    i0 = (int) l2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion(i0, arg2, arg3);
                case 11:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion(iA0, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** outputLong(J[CI)I */
    public static int outputLong$2(long arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i4 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 >= 0) { block = 6; continue; }
                case 1:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.MIN_INT_AS_LONG;
                    i0 = Long.compare(arg1, l0);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(iA0, arg2, arg3);
                    return iA0;
                case 3:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput._outputSmallestL$2(arg2, arg3);
                    return iA0;
                case 5:
                    i0 = arg3 + 1;
                    i1 = 45;
                    ((char[]) arg2)[arg3] = (char) i1;
                    arg1 = -arg1;
                    arg3 = i0;
                    block = 8; continue;
                case 6:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.MAX_INT_AS_LONG;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(iA0, arg2, arg3);
                    return iA0;
                case 8:
                    l0 = api.com.fasterxml.jackson.core.io.NumberOutput.BILLION_L;
                    l2 = arg1 / l0;
                    l4 = l2 * l0;
                    arg1 = arg1 - l4;
                    i4 = Long.compare(l2, l0);
                    if (i4 >= 0) { block = 10; continue; }
                case 9:
                    i0 = (int) l2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._outputUptoBillion$2(i0, arg2, arg3);
                    block = 11; continue;
                case 10:
                    l4 = l2 / l0;
                    l0 = l0 * l4;
                    l2 = l2 - l0;
                    i0 = (int) l4;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._leading3$2(i0, arg2, arg3);
                    i0 = (int) l2;
                    arg3 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion$2(i0, arg2, arg3);
                case 11:
                    iA0 = (int) arg1;
                    iA0 = api.com.fasterxml.jackson.core.io.NumberOutput._outputFullBillion$2(iA0, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** toString(D)Ljava/lang/String; */
    public static Object $toString(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.java.lang.Double.$toString(Double.longBitsToDouble(bits0));
        return oA0;
    }

    /** toString(F)Ljava/lang/String; */
    public static Object $toString$2(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object oA0 = null;
        oA0 = api.java.lang.Float.$toString(Float.intBitsToFloat(bits0));
        return oA0;
    }

    /** toString(I)Ljava/lang/String; */
    public static Object $toString$3(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.NumberOutput.sSmallIntStrs;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 5; continue; }
                case 1:
                    if (arg1 < 0) { block = 3; continue; }
                case 2:
                    oA0 = ((Object[]) o0)[arg1];
                    return oA0;
                case 3:
                    i0 = -arg1;
                    i0 = i0 + -1;
                    o1 = api.com.fasterxml.jackson.core.io.NumberOutput.sSmallIntStrs2;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 5; continue; }
                case 4:
                    oA0 = ((Object[]) o1)[i0];
                    return oA0;
                case 5:
                    oA0 = api.java.lang.Integer.$toString(arg1);
                    return oA0;
            }
        }
    }

    /** toString(J)Ljava/lang/String; */
    public static Object $toString$4(long arg1) throws Throwable {
        Object oA0 = null;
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
                    oA0 = api.com.fasterxml.jackson.core.io.NumberOutput.$toString(iA0);
                    return oA0;
                case 3:
                    oA0 = api.java.lang.Long.$toString(arg1);
                    return oA0;
            }
        }
    }
}
