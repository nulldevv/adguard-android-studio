package lowered.A5;

/** MaskUtil.java (A5.d) */
public final class MaskUtil {

    /** a(LA5/b;)I */
    public static int a(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = 1;
        i0 = api.A5.MaskUtil.b(arg1, i0);
        i1 = 0;
        o1 = null;
        iA0 = api.A5.MaskUtil.b(arg1, i1);
        i0 = i0 + iA0;
        return i0;
    }

    /** b(LA5/b;Z)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o2 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.A5.ByteMatrix) arg1).d();
                    block = 3; continue;
                case 2:
                    i0 = ((api.A5.ByteMatrix) arg1).e();
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.A5.ByteMatrix) arg1).e();
                    block = 6; continue;
                case 5:
                    i1 = ((api.A5.ByteMatrix) arg1).d();
                case 6:
                    arg1 = ((api.A5.ByteMatrix) arg1).c();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 7:
                    if (i3 >= i0) { block = 22; continue; }
                case 8:
                    i5 = -1;
                    i6 = i2;
                    i7 = i6;
                case 9:
                    i8 = 5;
                    if (i6 >= i1) { block = 19; continue; }
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    o9 = ((Object[]) arg1)[i3];
                    i9 = ((byte[]) o9)[i6];
                    block = 13; continue;
                case 12:
                    o9 = ((Object[]) arg1)[i6];
                    i9 = ((byte[]) o9)[i3];
                case 13:
                    if (i9 != i5) { block = 15; continue; }
                case 14:
                    i7 = i7 + 1;
                    block = 18; continue;
                case 15:
                    if (i7 < i8) { block = 17; continue; }
                case 16:
                    i7 = i7 + -2;
                    i4 = i4 + i7;
                case 17:
                    i5 = 1;
                    i7 = i5;
                    i5 = i9;
                case 18:
                    i6 = i6 + 1;
                    block = 9; continue;
                case 19:
                    if (i7 < i8) { block = 21; continue; }
                case 20:
                    i7 = i7 + -2;
                    i4 = i4 + i7;
                case 21:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 22:
                    return i4;
            }
        }
    }

    /** c(LA5/b;)I */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.ByteMatrix) arg1).c();
                    i1 = ((api.A5.ByteMatrix) arg1).e();
                    iA0 = ((api.A5.ByteMatrix) arg1).d();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i5 = iA0 + -1;
                    if (i3 >= i5) { block = 10; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i3];
                    i6 = i2;
                case 3:
                    i7 = i1 + -1;
                    if (i6 >= i7) { block = 9; continue; }
                case 4:
                    i7 = ((byte[]) o5)[i6];
                    i8 = i6 + 1;
                    i9 = ((byte[]) o5)[i8];
                    if (i7 != i9) { block = 8; continue; }
                case 5:
                    i9 = i3 + 1;
                    o9 = ((Object[]) o0)[i9];
                    i6 = ((byte[]) o9)[i6];
                    if (i7 != i6) { block = 8; continue; }
                case 6:
                    i6 = ((byte[]) o9)[i8];
                    if (i7 != i6) { block = 8; continue; }
                case 7:
                    i4 = i4 + 1;
                case 8:
                    i6 = i8;
                    block = 3; continue;
                case 9:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 10:
                    i4 = i4 * 3;
                    return i4;
            }
        }
    }

    /** d(LA5/b;)I */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.ByteMatrix) arg1).c();
                    i1 = ((api.A5.ByteMatrix) arg1).e();
                    iA0 = ((api.A5.ByteMatrix) arg1).d();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i3 >= iA0) { block = 28; continue; }
                case 2:
                    i5 = i2;
                case 3:
                    if (i5 >= i1) { block = 27; continue; }
                case 4:
                    o6 = ((Object[]) o0)[i3];
                    i7 = i5 + 6;
                    i8 = 1;
                    if (i7 >= i1) { block = 15; continue; }
                case 5:
                    i9 = ((byte[]) o6)[i5];
                    if (i9 != i8) { block = 15; continue; }
                case 6:
                    i9 = i5 + 1;
                    i9 = ((byte[]) o6)[i9];
                    if (i9 != 0) { block = 15; continue; }
                case 7:
                    i9 = i5 + 2;
                    i9 = ((byte[]) o6)[i9];
                    if (i9 != i8) { block = 15; continue; }
                case 8:
                    i9 = i5 + 3;
                    i9 = ((byte[]) o6)[i9];
                    if (i9 != i8) { block = 15; continue; }
                case 9:
                    i9 = i5 + 4;
                    i9 = ((byte[]) o6)[i9];
                    if (i9 != i8) { block = 15; continue; }
                case 10:
                    i9 = i5 + 5;
                    i9 = ((byte[]) o6)[i9];
                    if (i9 != 0) { block = 15; continue; }
                case 11:
                    i7 = ((byte[]) o6)[i7];
                    if (i7 != i8) { block = 15; continue; }
                case 12:
                    i7 = i5 + -4;
                    i7 = api.A5.MaskUtil.g(o6, i7, i5);
                    if (i7 != 0) { block = 14; continue; }
                case 13:
                    i7 = i5 + 7;
                    i9 = i5 + 11;
                    i6 = api.A5.MaskUtil.g(o6, i7, i9);
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    i4 = i4 + 1;
                case 15:
                    i6 = i3 + 6;
                    if (i6 >= iA0) { block = 26; continue; }
                case 16:
                    o7 = ((Object[]) o0)[i3];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != i8) { block = 26; continue; }
                case 17:
                    i7 = i3 + 1;
                    o7 = ((Object[]) o0)[i7];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != 0) { block = 26; continue; }
                case 18:
                    i7 = i3 + 2;
                    o7 = ((Object[]) o0)[i7];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != i8) { block = 26; continue; }
                case 19:
                    i7 = i3 + 3;
                    o7 = ((Object[]) o0)[i7];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != i8) { block = 26; continue; }
                case 20:
                    i7 = i3 + 4;
                    o7 = ((Object[]) o0)[i7];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != i8) { block = 26; continue; }
                case 21:
                    i7 = i3 + 5;
                    o7 = ((Object[]) o0)[i7];
                    i7 = ((byte[]) o7)[i5];
                    if (i7 != 0) { block = 26; continue; }
                case 22:
                    o6 = ((Object[]) o0)[i6];
                    i6 = ((byte[]) o6)[i5];
                    if (i6 != i8) { block = 26; continue; }
                case 23:
                    i6 = i3 + -4;
                    i6 = api.A5.MaskUtil.h(o0, i5, i6, i3);
                    if (i6 != 0) { block = 25; continue; }
                case 24:
                    i6 = i3 + 7;
                    i7 = i3 + 11;
                    i6 = api.A5.MaskUtil.h(o0, i5, i6, i7);
                    if (i6 == 0) { block = 26; continue; }
                case 25:
                    i4 = i4 + 1;
                case 26:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 27:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 28:
                    i4 = i4 * 40;
                    return i4;
            }
        }
    }

    /** e(LA5/b;)I */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.ByteMatrix) arg1).c();
                    i1 = ((api.A5.ByteMatrix) arg1).e();
                    i2 = ((api.A5.ByteMatrix) arg1).d();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    if (i4 >= i2) { block = 8; continue; }
                case 2:
                    o6 = ((Object[]) o0)[i4];
                    i7 = i3;
                case 3:
                    if (i7 >= i1) { block = 7; continue; }
                case 4:
                    i8 = ((byte[]) o6)[i7];
                    i9 = 1;
                    if (i8 != i9) { block = 6; continue; }
                case 5:
                    i5 = i5 + 1;
                case 6:
                    i7 = i7 + 1;
                    block = 3; continue;
                case 7:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 8:
                    i0 = ((api.A5.ByteMatrix) arg1).d();
                    iA0 = ((api.A5.ByteMatrix) arg1).e();
                    i0 = i0 * iA0;
                    i5 = i5 * 2;
                    i5 = i5 - i0;
                    iA0 = api.java.lang.Math.abs(i5);
                    iA0 = iA0 * 10;
                    iA0 = iA0 / i0;
                    iA0 = iA0 * 10;
                    return iA0;
            }
        }
    }

    /** f(III)Z */
    public static int f(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    switch (arg1) {
                        case 0: block = 7; continue;
                        case 1: block = 8; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Invalid mask pattern: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 2:
                    arg1 = arg3 * arg2;
                    arg1 = arg1 % 3;
                    arg3 = arg3 + arg2;
                    arg2 = arg3 & 1;
                    arg1 = arg1 + arg2;
                case 3:
                    arg1 = arg1 & i0;
                    block = 11; continue;
                case 4:
                    arg3 = arg3 * arg2;
                    arg1 = arg3 & 1;
                    arg3 = arg3 % 3;
                    arg1 = arg1 + arg3;
                    block = 3; continue;
                case 5:
                    arg3 = arg3 * arg2;
                    arg1 = arg3 & 1;
                    arg3 = arg3 % 3;
                    arg1 = arg1 + arg3;
                    block = 11; continue;
                case 6:
                    arg3 = arg3 / 2;
                    arg2 = arg2 / 3;
                case 7:
                    arg3 = arg3 + arg2;
                case 8:
                    arg1 = arg3 & 1;
                    block = 11; continue;
                case 9:
                    arg3 = arg3 + arg2;
                    arg1 = arg3 % 3;
                    block = 11; continue;
                case 10:
                    arg1 = arg2 % 3;
                case 11:
                    if (arg1 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    return i0;
            }
        }
    }

    /** g([BII)Z */
    public static int g(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 < 0) { block = 8; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= arg3) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = 1;
                    if (arg2 >= arg3) { block = 7; continue; }
                case 4:
                    i2 = ((byte[]) arg1)[arg2];
                    if (i2 != i1) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg2 = arg2 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
                case 8:
                    return i0;
            }
        }
    }

    /** h([[BIII)Z */
    public static int h(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 < 0) { block = 8; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= arg4) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = 1;
                    if (arg3 >= arg4) { block = 7; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[arg3];
                    i2 = ((byte[]) o2)[arg2];
                    if (i2 != i1) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg3 = arg3 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
                case 8:
                    return i0;
            }
        }
    }
}
