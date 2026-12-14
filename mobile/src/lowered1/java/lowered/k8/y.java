package lowered.k8;

/** k8.y */
public final class y {

    /** a(I)I */
    public static int a(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = -1;
                case 2:
                    return arg1;
            }
        }
    }

    /** b(II)I */
    public static int b(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 > i0) { block = 4; continue; }
                case 1:
                    i0 = -65;
                    if (arg2 <= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = arg2 << 8;
                    arg1 = arg1 ^ arg2;
                    block = 5; continue;
                case 4:
                    arg1 = -1;
                case 5:
                    return arg1;
            }
        }
    }

    /** c(III)I */
    public static int c(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 > i0) { block = 5; continue; }
                case 1:
                    i0 = -65;
                    if (arg2 > i0) { block = 5; continue; }
                case 2:
                    if (arg3 <= i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg2 << 8;
                    arg1 = arg1 ^ arg2;
                    arg2 = arg3 << 16;
                    arg1 = arg1 ^ arg2;
                    block = 6; continue;
                case 5:
                    arg1 = -1;
                case 6:
                    return arg1;
            }
        }
    }

    /** d([BII)I */
    public static int d(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + -1;
                    i0 = ((byte[]) arg1)[i0];
                    arg3 = arg3 - arg2;
                    if (arg3 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (arg3 == i1) { block = 5; continue; }
                case 2:
                    i2 = 2;
                    if (arg3 != i2) { block = 4; continue; }
                case 3:
                    arg3 = ((byte[]) arg1)[arg2];
                    arg2 = arg2 + i1;
                    iA0 = ((byte[]) arg1)[arg2];
                    iA0 = api.k8.y.c(i0, arg3, iA0);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = ((byte[]) arg1)[arg2];
                    iA0 = api.k8.y.b(i0, iA0);
                    return iA0;
                case 6:
                    iA0 = api.k8.y.a(i0);
                    return iA0;
            }
        }
    }

    /** e([B)Z */
    public static int e(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        iA0 = api.k8.y.f(arg1, i1, i0);
        return iA0;
    }

    /** f([BII)Z */
    public static int f(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.k8.y.h(arg1, arg2, arg3);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** g(I[BII)I */
    public static int g(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 35; continue; }
                case 1:
                    if (arg3 < arg4) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i0 = (byte) arg1;
                    i1 = -32;
                    i2 = -1;
                    i3 = -65;
                    if (i0 >= i1) { block = 9; continue; }
                case 4:
                    arg1 = -62;
                    if (i0 < arg1) { block = 8; continue; }
                case 5:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg3 <= i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg3 = arg1;
                    block = 35; continue;
                case 8:
                    return i2;
                case 9:
                    i4 = -16;
                    if (i0 >= i4) { block = 21; continue; }
                case 10:
                    arg1 = arg1 >> 8;
                    arg1 = ~arg1;
                    arg1 = (byte) arg1;
                    if (arg1 != 0) { block = 14; continue; }
                case 11:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg1 < arg4) { block = 13; continue; }
                case 12:
                    arg1 = api.k8.y.b(i0, arg3);
                    return arg1;
                case 13:
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 14:
                    if (arg1 > i3) { block = 20; continue; }
                case 15:
                    i4 = -96;
                    if (i0 != i1) { block = 17; continue; }
                case 16:
                    if (arg1 < i4) { block = 20; continue; }
                case 17:
                    i1 = -19;
                    if (i0 != i1) { block = 19; continue; }
                case 18:
                    if (arg1 >= i4) { block = 20; continue; }
                case 19:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg3 <= i3) { block = 7; continue; }
                case 20:
                    return i2;
                case 21:
                    i1 = arg1 >> 8;
                    i1 = ~i1;
                    i1 = (byte) i1;
                    if (i1 != 0) { block = 25; continue; }
                case 22:
                    arg1 = arg3 + 1;
                    i1 = ((byte[]) arg2)[arg3];
                    if (arg1 < arg4) { block = 24; continue; }
                case 23:
                    arg1 = api.k8.y.b(i0, i1);
                    return arg1;
                case 24:
                    arg3 = 0;
                    oA2 = null;
                    block = 26; continue;
                case 25:
                    arg1 = arg1 >> 16;
                    arg1 = (byte) arg1;
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 26:
                    if (arg3 != 0) { block = 30; continue; }
                case 27:
                    arg3 = arg1 + 1;
                    arg1 = ((byte[]) arg2)[arg1];
                    if (arg3 < arg4) { block = 29; continue; }
                case 28:
                    arg1 = api.k8.y.c(i0, i1, arg1);
                    return arg1;
                case 29:
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 30:
                    if (i1 > i3) { block = 34; continue; }
                case 31:
                    i0 = i0 << 28;
                    i1 = i1 + 112;
                    i0 = i0 + i1;
                    i0 = i0 >> 30;
                    if (i0 != 0) { block = 34; continue; }
                case 32:
                    if (arg3 > i3) { block = 34; continue; }
                case 33:
                    arg3 = arg1 + 1;
                    arg1 = ((byte[]) arg2)[arg1];
                    if (arg1 <= i3) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    arg1 = api.k8.y.h(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** h([BII)I */
    public static int h(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 1:
                    i0 = ((byte[]) arg1)[arg2];
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 3:
                    if (arg2 < arg3) { block = 5; continue; }
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = api.k8.y.i(arg1, arg2, arg3);
                case 6:
                    return iA0;
            }
        }
    }

    /** i([BII)I */
    public static int i(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < arg3) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    i0 = arg2 + 1;
                    i1 = ((byte[]) arg1)[arg2];
                    if (i1 >= 0) { block = 26; continue; }
                case 3:
                    i2 = -32;
                    i3 = -1;
                    i4 = -65;
                    if (i1 >= i2) { block = 9; continue; }
                case 4:
                    if (i0 < arg3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = -62;
                    if (i1 < i2) { block = 8; continue; }
                case 7:
                    arg2 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 <= i4) { block = 0; continue; }
                case 8:
                    return i3;
                case 9:
                    i5 = -16;
                    if (i1 >= i5) { block = 19; continue; }
                case 10:
                    i5 = arg3 + -1;
                    if (i0 < i5) { block = 12; continue; }
                case 11:
                    iA0 = api.k8.y.d(arg1, i0, arg3);
                    return iA0;
                case 12:
                    i5 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 > i4) { block = 18; continue; }
                case 13:
                    i6 = -96;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    if (i0 < i6) { block = 18; continue; }
                case 15:
                    i2 = -19;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    if (i0 >= i6) { block = 18; continue; }
                case 17:
                    arg2 = arg2 + 3;
                    i0 = ((byte[]) arg1)[i5];
                    if (i0 <= i4) { block = 0; continue; }
                case 18:
                    return i3;
                case 19:
                    i2 = arg3 + -2;
                    if (i0 < i2) { block = 21; continue; }
                case 20:
                    iA0 = api.k8.y.d(arg1, i0, arg3);
                    return iA0;
                case 21:
                    i2 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 > i4) { block = 25; continue; }
                case 22:
                    i1 = i1 << 28;
                    i0 = i0 + 112;
                    i1 = i1 + i0;
                    i0 = i1 >> 30;
                    if (i0 != 0) { block = 25; continue; }
                case 23:
                    i0 = arg2 + 3;
                    i1 = ((byte[]) arg1)[i2];
                    if (i1 > i4) { block = 25; continue; }
                case 24:
                    arg2 = arg2 + 4;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 <= i4) { block = 0; continue; }
                case 25:
                    return i3;
                case 26:
                    arg2 = i0;
                    block = 0; continue;
            }
        }
    }
}
