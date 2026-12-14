package lowered.d6;

/** d6.i */
public final class i {

    /** a([B[B)[B */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i17 = 0, i43 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L, l37 = 0L, l39 = 0L, l41 = 0L, l44 = 0L, l45 = 0L, l47 = 0L, l49 = 0L, l51 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 32;
                    if (i2 != i3) { block = 5; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    l4 = api.d6.i.c(o0, i2, i2);
                    l6 = 67108863L;
                    l4 = l4 & l6;
                    i8 = 3;
                    i9 = 2;
                    l10 = api.d6.i.c(o0, i8, i9);
                    l12 = 67108611L;
                    l10 = l10 & l12;
                    i12 = 6;
                    i13 = 4;
                    l14 = api.d6.i.c(o0, i12, i13);
                    l16 = 67092735L;
                    l14 = l14 & l16;
                    i3 = 9;
                    l17 = api.d6.i.c(o0, i3, i12);
                    l19 = 66076671L;
                    l17 = l17 & l19;
                    i6 = 12;
                    i7 = 8;
                    l21 = api.d6.i.c(o0, i6, i7);
                    l23 = 1048575L;
                    l21 = l21 & l23;
                    l23 = 5L;
                    l25 = l10 * l23;
                    l27 = l14 * l23;
                    l29 = l17 * l23;
                    l31 = l21 * l23;
                    i6 = 17;
                    o6 = new byte[i6];
                    l33 = 0L;
                    i7 = i2;
                    l35 = l33;
                    l37 = l35;
                    l39 = l37;
                    l41 = l39;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i12 = 16;
                    i43 = 26;
                    if (i7 >= i3) { block = 4; continue; }
                case 3:
                    api.d6.i.b(o6, o1, i7);
                    l44 = api.d6.i.c(o6, i2, i2);
                    l41 = l41 + l44;
                    l44 = api.d6.i.c(o6, i8, i9);
                    l33 = l33 + l44;
                    i3 = 6;
                    l44 = api.d6.i.c(o6, i3, i13);
                    l35 = l35 + l44;
                    i8 = 9;
                    l45 = api.d6.i.c(o6, i8, i3);
                    l37 = l37 + l45;
                    i3 = 12;
                    i8 = 8;
                    l45 = api.d6.i.c(o6, i3, i8);
                    i3 = ((byte[]) o6)[i12];
                    i8 = 24;
                    i3 = i3 << i8;
                    l2 = (long) i3;
                    l2 = l45 | l2;
                    l39 = l39 + l2;
                    l2 = l41 * l4;
                    l45 = l33 * l31;
                    l2 = l2 + l45;
                    l45 = l35 * l29;
                    l2 = l2 + l45;
                    l45 = l37 * l27;
                    l2 = l2 + l45;
                    l45 = l39 * l25;
                    l2 = l2 + l45;
                    l45 = l41 * l10;
                    l47 = l33 * l4;
                    l45 = l45 + l47;
                    l47 = l35 * l31;
                    l45 = l45 + l47;
                    l47 = l37 * l29;
                    l45 = l45 + l47;
                    l47 = l39 * l27;
                    l45 = l45 + l47;
                    l47 = l41 * l14;
                    l49 = l33 * l10;
                    l47 = l47 + l49;
                    l49 = l35 * l4;
                    l47 = l47 + l49;
                    l49 = l37 * l31;
                    l47 = l47 + l49;
                    l49 = l39 * l29;
                    l47 = l47 + l49;
                    l49 = l41 * l17;
                    l51 = l33 * l14;
                    l49 = l49 + l51;
                    l51 = l35 * l10;
                    l49 = l49 + l51;
                    l51 = l37 * l4;
                    l49 = l49 + l51;
                    l51 = l39 * l31;
                    l49 = l49 + l51;
                    l41 = l41 * l21;
                    l33 = l33 * l17;
                    l41 = l41 + l33;
                    l35 = l35 * l14;
                    l41 = l41 + l35;
                    l37 = l37 * l10;
                    l41 = l41 + l37;
                    l39 = l39 * l4;
                    l41 = l41 + l39;
                    l33 = l2 >> i43;
                    l19 = 67108863L;
                    l2 = l2 & l19;
                    l45 = l45 + l33;
                    l33 = l45 >> i43;
                    l35 = l45 & l19;
                    l47 = l47 + l33;
                    l33 = l47 >> i43;
                    l37 = l47 & l19;
                    l49 = l49 + l33;
                    l33 = l49 >> i43;
                    l39 = l49 & l19;
                    l41 = l41 + l33;
                    l33 = l41 >> i43;
                    l41 = l41 & l19;
                    l33 = l33 * l23;
                    l2 = l2 + l33;
                    l33 = l2 >> i43;
                    l2 = l2 & l19;
                    l33 = l35 + l33;
                    i7 = i7 + 16;
                    l35 = l37;
                    l37 = l39;
                    l39 = l41;
                    i8 = 3;
                    i12 = 6;
                    l41 = l2;
                    i2 = 0;
                    o2 = null;
                    block = 2; continue;
                case 4:
                    l19 = 67108863L;
                    l1 = l33 >> i43;
                    l3 = l33 & l19;
                    l35 = l35 + l1;
                    l1 = l35 >> i43;
                    l5 = l35 & l19;
                    l37 = l37 + l1;
                    l1 = l37 >> i43;
                    l9 = l37 & l19;
                    l39 = l39 + l1;
                    l1 = l39 >> i43;
                    l14 = l39 & l19;
                    l1 = l1 * l23;
                    l41 = l41 + l1;
                    l1 = l41 >> i43;
                    l17 = l41 & l19;
                    l3 = l3 + l1;
                    l23 = l17 + l23;
                    l1 = l23 >> i43;
                    l21 = l23 & l19;
                    l1 = l1 + l3;
                    l23 = l1 >> i43;
                    l1 = l1 & l19;
                    l23 = l5 + l23;
                    l25 = l23 >> i43;
                    l23 = l23 & l19;
                    l25 = l9 + l25;
                    l27 = l25 >> i43;
                    l19 = l25 & l19;
                    l27 = l14 + l27;
                    l25 = 67108864L;
                    l27 = l27 - l25;
                    i7 = 63;
                    l12 = l27 >> i7;
                    l17 = l17 & l12;
                    l3 = l3 & l12;
                    l5 = l5 & l12;
                    l9 = l9 & l12;
                    l14 = l14 & l12;
                    l12 = ~l12;
                    l21 = l21 & l12;
                    l17 = l17 | l21;
                    l1 = l1 & l12;
                    l1 = l1 | l3;
                    l3 = l23 & l12;
                    l3 = l3 | l5;
                    l5 = l19 & l12;
                    l5 = l5 | l9;
                    l9 = l27 & l12;
                    l9 = l9 | l14;
                    l12 = l1 << i43;
                    l12 = l17 | l12;
                    l14 = 4294967295L;
                    l12 = l12 & l14;
                    i7 = 6;
                    l1 = l1 >> i7;
                    i7 = 20;
                    l17 = l3 << i7;
                    l1 = l1 | l17;
                    l1 = l1 & l14;
                    i17 = 12;
                    l3 = l3 >> i17;
                    i17 = 14;
                    l17 = l5 << i17;
                    l3 = l3 | l17;
                    l3 = l3 & l14;
                    i17 = 18;
                    l5 = l5 >> i17;
                    i17 = 8;
                    l9 = l9 << i17;
                    l5 = l5 | l9;
                    l5 = l5 & l14;
                    i9 = 16;
                    l17 = api.d6.i.d(o0, i9);
                    l12 = l12 + l17;
                    l9 = l12 & l14;
                    l17 = api.d6.i.d(o0, i7);
                    l1 = l1 + l17;
                    i7 = 32;
                    l12 = l12 >> i7;
                    l1 = l1 + l12;
                    l12 = l1 & l14;
                    i8 = 24;
                    l17 = api.d6.i.d(o0, i8);
                    l3 = l3 + l17;
                    l1 = l1 >> i7;
                    l3 = l3 + l1;
                    l1 = l3 & l14;
                    i8 = 28;
                    l17 = api.d6.i.d(o0, i8);
                    l5 = l5 + l17;
                    l3 = l3 >> i7;
                    l5 = l5 + l3;
                    l3 = l5 & l14;
                    i0 = 16;
                    o0 = new byte[i0];
                    i5 = 0;
                    o5 = null;
                    api.d6.i.e(o0, l9, i5);
                    i5 = 4;
                    api.d6.i.e(o0, l12, i5);
                    i5 = 8;
                    api.d6.i.e(o0, l1, i5);
                    i1 = 12;
                    api.d6.i.e(o0, l3, i1);
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "The key length in bytes must be 32.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b([B[BI)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 - arg3;
                    i1 = 16;
                    i0 = api.java.lang.Math.min(i1, i0);
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(arg2, arg3, arg1, i2, i0);
                    iA1 = 1;
                    ((byte[]) arg1)[i0] = (byte) iA1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = i0 + iA1;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    api.java.util.Arrays.fill$2(arg1, i0, iA1, i2);
                case 2:
                    return;
            }
        }
    }

    /** c([BII)J */
    public static long c(Object arg1, int arg2, int arg3) throws Throwable {
        long l0 = 0L, lA0 = 0L;
        lA0 = api.d6.i.d(arg1, arg2);
        lA0 = lA0 >> arg3;
        l0 = 67108863L;
        lA0 = lA0 & l0;
        return lA0;
    }

    /** d([BI)J */
    public static long d(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        i0 = ((byte[]) arg1)[arg2];
        i0 = i0 & 255;
        i1 = arg2 + 1;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 8;
        i0 = i0 | i1;
        i1 = arg2 + 2;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 16;
        i0 = i0 | i1;
        arg2 = arg2 + 3;
        iA0 = ((byte[]) arg1)[arg2];
        iA0 = iA0 & 255;
        iA0 = iA0 << 24;
        iA0 = iA0 | i0;
        lA0 = (long) iA0;
        l0 = 4294967295L;
        lA0 = lA0 & l0;
        return lA0;
    }

    /** e([BJI)V */
    public static void e(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    i1 = arg3 + i0;
                    l2 = 255L;
                    l2 = l2 & arg2;
                    i2 = (int) l2;
                    i2 = (byte) i2;
                    ((byte[]) arg1)[i1] = (byte) i2;
                    i0 = i0 + 1;
                    i1 = 8;
                    arg2 = arg2 >> i1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** f([B[B[B)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.d6.i.a(arg1, arg2);
                    iA0 = api.q6.h.b(arg1, arg3);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "invalid MAC";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
