package lowered.androidx.core.util;

/** TimeUtils.java (androidx.core.util.TimeUtils) */
public final class TimeUtils {
    public static final int HUNDRED_DAY_FIELD_LEN = 19;
    public static final int SECONDS_PER_DAY = 86400;
    public static final int SECONDS_PER_HOUR = 3600;
    public static final int SECONDS_PER_MINUTE = 60;
    /** [C */
    public static char[] sFormatStr;
    /** Ljava/lang/Object; */
    public static Object sFormatSync;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.util.TimeUtils.sFormatSync = o0;
        i0 = 24;
        o0 = new char[i0];
        api.androidx.core.util.TimeUtils.sFormatStr = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** accumField(IIZI)I */
    public static int accumField(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 99;
                    i1 = 3;
                    if (arg1 > i0) { block = 14; continue; }
                case 1:
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    if (arg4 < i1) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    i0 = 9;
                    i1 = 2;
                    if (arg1 > i0) { block = 13; continue; }
                case 5:
                    if (arg3 == 0) { block = 8; continue; }
                case 6:
                    if (arg4 < i1) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    if (arg3 != 0) { block = 12; continue; }
                case 9:
                    if (arg1 <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 12:
                    arg2 = arg2 + 1;
                    return arg2;
                case 13:
                    arg2 = arg2 + i1;
                    return arg2;
                case 14:
                    arg2 = arg2 + i1;
                    return arg2;
            }
        }
    }

    /** formatDuration(JJLjava/io/PrintWriter;)V */
    public static void formatDuration(long arg1, long arg2, Object arg3) throws Throwable {
        Object oA0 = null, oA2 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA0 = "--";
                    ((api.java.io.PrintWriter) arg3).print(oA0);
                    return;
                case 2:
                    arg1 = arg1 - arg2;
                    iA2 = 0;
                    oA2 = null;
                    api.androidx.core.util.TimeUtils.formatDuration(arg1, arg3, iA2);
                    return;
            }
        }
    }

    /** formatDuration(JLjava/io/PrintWriter;)V */
    public static void formatDuration$2(long arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.core.util.TimeUtils.formatDuration(arg1, arg2, i0);
        return;
    }

    /** formatDuration(JLjava/io/PrintWriter;I)V */
    public static void formatDuration$3(long arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA3 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.util.TimeUtils.sFormatSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA0 = api.androidx.core.util.TimeUtils.formatDurationLocked(arg1, arg3);
                        oA1 = api.java.lang.String.$allocate();
                        oA3 = api.androidx.core.util.TimeUtils.sFormatStr;
                        i1 = 0;
                        o1 = null;
                        ((api.java.lang.String) oA1).$init(oA3, i1, iA0);
                        ((api.java.io.PrintWriter) arg2).print(oA1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA0 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA0;
            }
        }
    }

    /** formatDuration(JLjava/lang/StringBuilder;)V */
    public static void formatDuration$4(long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.util.TimeUtils.sFormatSync;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        iA0 = api.androidx.core.util.TimeUtils.formatDurationLocked(arg1, i1);
                        oA1 = api.androidx.core.util.TimeUtils.sFormatStr;
                        ((api.java.lang.StringBuilder) arg2).append$2(oA1, i1, iA0);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA0 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA0;
            }
        }
    }

    /** formatDurationLocked(JI)I */
    public static int formatDurationLocked(long arg1, int arg2) throws Throwable {
        Object o3 = null, o4 = null, o8 = null, o9 = null, o11 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l0 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg1;
                    i2 = arg2;
                    o3 = api.androidx.core.util.TimeUtils.sFormatStr;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i3 >= i2) { block = 2; continue; }
                case 1:
                    o3 = new char[i2];
                    api.androidx.core.util.TimeUtils.sFormatStr = o3;
                case 2:
                    o3 = api.androidx.core.util.TimeUtils.sFormatStr;
                    l4 = 0L;
                    i4 = Long.compare(l0, l4);
                    i5 = 32;
                    i10 = 1;
                    i11 = 0;
                    o11 = null;
                    if (i4 != 0) { block = 7; continue; }
                case 3:
                    i0 = i2 + -1;
                case 4:
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    ((char[]) o3)[i11] = (char) i5;
                    block = 4; continue;
                case 6:
                    i0 = 48;
                    ((char[]) o3)[i11] = (char) i0;
                    return i10;
                case 7:
                    if (i4 <= 0) { block = 9; continue; }
                case 8:
                    i4 = 43;
                    block = 10; continue;
                case 9:
                    l0 = -l0;
                    i4 = 45;
                case 10:
                    l6 = 1000L;
                    l8 = l0 % l6;
                    i12 = (int) l8;
                    l0 = l0 / l6;
                    l0 = Double.doubleToRawLongBits((double) l0);
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l0)));
                    i0 = (int) Double.longBitsToDouble(l0);
                    i1 = 0x15180;
                    if (i0 <= i1) { block = 12; continue; }
                case 11:
                    i6 = i0 / i1;
                    i1 = i1 * i6;
                    i0 = i0 - i1;
                    block = 13; continue;
                case 12:
                    i6 = i11;
                case 13:
                    i1 = 3600;
                    if (i0 <= i1) { block = 15; continue; }
                case 14:
                    i1 = i0 / 3600;
                    i7 = i1 * 3600;
                    i0 = i0 - i7;
                    block = 16; continue;
                case 15:
                    i1 = i11;
                case 16:
                    i7 = 60;
                    if (i0 <= i7) { block = 18; continue; }
                case 17:
                    i7 = i0 / 60;
                    i8 = i7 * 60;
                    i0 = i0 - i8;
                    i13 = i0;
                    i0 = i7;
                    block = 19; continue;
                case 18:
                    i13 = i0;
                    i0 = i11;
                case 19:
                    i14 = 3;
                    i15 = 2;
                    if (i2 == 0) { block = 35; continue; }
                case 20:
                    i7 = api.androidx.core.util.TimeUtils.accumField(i6, i10, i11, i11);
                    if (i7 <= 0) { block = 22; continue; }
                case 21:
                    i8 = i10;
                    block = 23; continue;
                case 22:
                    i8 = i11;
                case 23:
                    i8 = api.androidx.core.util.TimeUtils.accumField(i1, i10, i8, i15);
                    i7 = i7 + i8;
                    if (i7 <= 0) { block = 25; continue; }
                case 24:
                    i8 = i10;
                    block = 26; continue;
                case 25:
                    i8 = i11;
                case 26:
                    i8 = api.androidx.core.util.TimeUtils.accumField(i0, i10, i8, i15);
                    i7 = i7 + i8;
                    if (i7 <= 0) { block = 28; continue; }
                case 27:
                    i8 = i10;
                    block = 29; continue;
                case 28:
                    i8 = i11;
                case 29:
                    i8 = api.androidx.core.util.TimeUtils.accumField(i13, i10, i8, i15);
                    i7 = i7 + i8;
                    if (i7 <= 0) { block = 31; continue; }
                case 30:
                    i8 = i14;
                    block = 32; continue;
                case 31:
                    i8 = i11;
                case 32:
                    i8 = api.androidx.core.util.TimeUtils.accumField(i12, i15, i10, i8);
                    i8 = i8 + i10;
                    i7 = i7 + i8;
                    i8 = i11;
                case 33:
                    if (i7 >= i2) { block = 36; continue; }
                case 34:
                    ((char[]) o3)[i8] = (char) i5;
                    i8 = i8 + 1;
                    i7 = i7 + 1;
                    block = 33; continue;
                case 35:
                    i8 = i11;
                case 36:
                    ((char[]) o3)[i8] = (char) i4;
                    i9 = i8 + 1;
                    if (i2 == 0) { block = 38; continue; }
                case 37:
                    i2 = i10;
                    block = 39; continue;
                case 38:
                    i2 = i11;
                case 39:
                    i8 = 0;
                    o8 = null;
                    i16 = 0;
                    o16 = null;
                    i7 = 100;
                    o4 = o3;
                    i5 = i6;
                    i6 = i7;
                    i7 = i9;
                    i11 = i9;
                    i9 = i16;
                    i7 = api.androidx.core.util.TimeUtils.printField(o4, i5, i6, i7, i8, i9);
                    if (i7 == i11) { block = 41; continue; }
                case 40:
                    i8 = i10;
                    block = 42; continue;
                case 41:
                    i8 = 0;
                    o8 = null;
                case 42:
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    i9 = i15;
                    block = 45; continue;
                case 44:
                    i9 = 0;
                    o9 = null;
                case 45:
                    i6 = 104;
                    o4 = o3;
                    i5 = i1;
                    i7 = api.androidx.core.util.TimeUtils.printField(o4, i5, i6, i7, i8, i9);
                    if (i7 == i11) { block = 47; continue; }
                case 46:
                    i8 = i10;
                    block = 48; continue;
                case 47:
                    i8 = 0;
                    o8 = null;
                case 48:
                    if (i2 == 0) { block = 50; continue; }
                case 49:
                    i9 = i15;
                    block = 51; continue;
                case 50:
                    i9 = 0;
                    o9 = null;
                case 51:
                    i6 = 109;
                    o4 = o3;
                    i5 = i0;
                    i7 = api.androidx.core.util.TimeUtils.printField(o4, i5, i6, i7, i8, i9);
                    if (i7 == i11) { block = 53; continue; }
                case 52:
                    i8 = i10;
                    block = 54; continue;
                case 53:
                    i8 = 0;
                    o8 = null;
                case 54:
                    if (i2 == 0) { block = 56; continue; }
                case 55:
                    i9 = i15;
                    block = 57; continue;
                case 56:
                    i9 = 0;
                    o9 = null;
                case 57:
                    i6 = 115;
                    o4 = o3;
                    i5 = i13;
                    i7 = api.androidx.core.util.TimeUtils.printField(o4, i5, i6, i7, i8, i9);
                    if (i2 == 0) { block = 60; continue; }
                case 58:
                    if (i7 == i11) { block = 60; continue; }
                case 59:
                    i9 = i14;
                    block = 61; continue;
                case 60:
                    i9 = 0;
                    o9 = null;
                case 61:
                    i6 = 109;
                    i8 = 1;
                    o4 = o3;
                    i5 = i12;
                    i0 = api.androidx.core.util.TimeUtils.printField(o4, i5, i6, i7, i8, i9);
                    i1 = 115;
                    ((char[]) o3)[i0] = (char) i1;
                    i0 = i0 + i10;
                    return i0;
            }
        }
    }

    /** printField([CICIZI)I */
    public static int printField(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 <= 0) { block = 13; continue; }
                case 2:
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    if (arg6 >= i0) { block = 5; continue; }
                case 4:
                    i0 = 99;
                    if (arg2 <= i0) { block = 6; continue; }
                case 5:
                    i0 = arg2 / 100;
                    i1 = i0 + 48;
                    i1 = (char) i1;
                    ((char[]) arg1)[arg4] = (char) i1;
                    i1 = arg4 + 1;
                    i0 = i0 * 100;
                    arg2 = arg2 - i0;
                    block = 7; continue;
                case 6:
                    i1 = arg4;
                case 7:
                    i0 = 2;
                    if (arg5 == 0) { block = 9; continue; }
                case 8:
                    if (arg6 >= i0) { block = 11; continue; }
                case 9:
                    arg5 = 9;
                    if (arg2 > arg5) { block = 11; continue; }
                case 10:
                    if (arg4 == i1) { block = 12; continue; }
                case 11:
                    arg4 = arg2 / 10;
                    arg5 = arg4 + 48;
                    arg5 = (char) arg5;
                    ((char[]) arg1)[i1] = (char) arg5;
                    i1 = i1 + 1;
                    arg4 = arg4 * 10;
                    arg2 = arg2 - arg4;
                case 12:
                    arg2 = arg2 + 48;
                    arg2 = (char) arg2;
                    ((char[]) arg1)[i1] = (char) arg2;
                    arg2 = i1 + 1;
                    ((char[]) arg1)[arg2] = (char) arg3;
                    arg4 = i1 + 2;
                case 13:
                    return arg4;
            }
        }
    }
}
