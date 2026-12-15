package lowered.u5;

/** DefaultPlacement.java (u5.e) */
public final class DefaultPlacement {
    /** Ljava/lang/CharSequence; */
    public Object a;
    public int b;
    public int c;
    /** [B */
    public byte[] d;

    /** <init>(Ljava/lang/CharSequence;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.u5.DefaultPlacement) self).a = arg1;
        ((api.u5.DefaultPlacement) self).c = arg2;
        ((api.u5.DefaultPlacement) self).b = arg3;
        arg2 = arg2 * arg3;
        arg1 = new byte[arg2];
        ((api.u5.DefaultPlacement) self).d = arg1;
        arg2 = -1;
        api.java.util.Arrays.fill(arg1, arg2);
        return;
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.u5.DefaultPlacement) self).b;
        i1 = 1;
        i0 = i0 - i1;
        i2 = 0;
        o2 = null;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i0 = i0 - i1;
        i3 = 2;
        ((api.u5.DefaultPlacement) self).f(i0, i1, arg1, i3);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i0 = i0 - i1;
        i4 = 3;
        ((api.u5.DefaultPlacement) self).f(i0, i3, arg1, i4);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i5 = 4;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i5 = 5;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i2 = 6;
        ((api.u5.DefaultPlacement) self).f(i1, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i2 = 7;
        ((api.u5.DefaultPlacement) self).f(i3, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i1 = 8;
        ((api.u5.DefaultPlacement) self).f(i4, i0, arg1, i1);
        return;
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.u5.DefaultPlacement) self).b;
        i1 = 3;
        i0 = i0 - i1;
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i3);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i4 = 2;
        i0 = i0 - i4;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i4);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i0 = i0 - i3;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i5 = 4;
        i0 = i0 - i5;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i1 = 5;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i4;
        i1 = 6;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i1 = 7;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i1 = 8;
        ((api.u5.DefaultPlacement) self).f(i3, i0, arg1, i1);
        return;
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.u5.DefaultPlacement) self).b;
        i1 = 3;
        i0 = i0 - i1;
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i3);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i4 = 2;
        i0 = i0 - i4;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i4);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i0 = i0 - i3;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i4;
        i5 = 4;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i5 = 5;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i2 = 6;
        ((api.u5.DefaultPlacement) self).f(i3, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i2 = 7;
        ((api.u5.DefaultPlacement) self).f(i4, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i2 = 8;
        ((api.u5.DefaultPlacement) self).f(i1, i0, arg1, i2);
        return;
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.u5.DefaultPlacement) self).b;
        i1 = 1;
        i0 = i0 - i1;
        i2 = 0;
        o2 = null;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg1, i1);
        i0 = ((api.u5.DefaultPlacement) self).b;
        i0 = i0 - i1;
        i3 = ((api.u5.DefaultPlacement) self).c;
        i3 = i3 - i1;
        i4 = 2;
        ((api.u5.DefaultPlacement) self).f(i0, i3, arg1, i4);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i3 = 3;
        i0 = i0 - i3;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i3);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i4;
        i5 = 4;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i5 = 5;
        ((api.u5.DefaultPlacement) self).f(i2, i0, arg1, i5);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i3;
        i2 = 6;
        ((api.u5.DefaultPlacement) self).f(i1, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i4;
        i2 = 7;
        ((api.u5.DefaultPlacement) self).f(i1, i0, arg1, i2);
        i0 = ((api.u5.DefaultPlacement) self).c;
        i0 = i0 - i1;
        i2 = 8;
        ((api.u5.DefaultPlacement) self).f(i1, i0, arg1, i2);
        return;
    }

    /** e(II)Z */
    public static int e(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.DefaultPlacement) self).d;
                    i1 = ((api.u5.DefaultPlacement) self).c;
                    arg2 = arg2 * i1;
                    arg2 = arg2 + arg1;
                    arg1 = ((byte[]) o0)[arg2];
                    arg2 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    return arg2;
            }
        }
    }

    /** f(IIII)V */
    public static void f(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.u5.DefaultPlacement) self).b;
                    arg1 = arg1 + i0;
                    i0 = i0 + 4;
                    i0 = i0 % 8;
                    i0 = 4 - i0;
                    arg2 = arg2 + i0;
                case 2:
                    if (arg2 >= 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.u5.DefaultPlacement) self).c;
                    arg2 = arg2 + i0;
                    i0 = i0 + 4;
                    i0 = i0 % 8;
                    i0 = 4 - i0;
                    arg1 = arg1 + i0;
                case 4:
                    o0 = ((api.u5.DefaultPlacement) self).a;
                    arg3 = ((api.java.lang.CharSequence) o0).charAt(arg3);
                    arg4 = 8 - arg4;
                    i0 = 1;
                    arg4 = i0 << arg4;
                    arg3 = arg3 & arg4;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    ((api.u5.DefaultPlacement) self).i(arg2, arg1, i0);
                    return;
            }
        }
    }

    /** g(II)Z */
    public static int g(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u5.DefaultPlacement) self).d;
                    i1 = ((api.u5.DefaultPlacement) self).c;
                    arg2 = arg2 * i1;
                    arg2 = arg2 + arg1;
                    arg1 = ((byte[]) o0)[arg2];
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 4;
                    i2 = i0;
                    i3 = i1;
                case 1:
                    i4 = ((api.u5.DefaultPlacement) self).b;
                    if (i3 != i4) { block = 4; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).a(i2);
                    i2 = i4;
                case 4:
                    i4 = ((api.u5.DefaultPlacement) self).b;
                    i5 = 2;
                    i4 = i4 - i5;
                    if (i3 != i4) { block = 8; continue; }
                case 5:
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    i4 = ((api.u5.DefaultPlacement) self).c;
                    i4 = i4 % i1;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).b(i2);
                    i2 = i4;
                case 8:
                    i4 = ((api.u5.DefaultPlacement) self).b;
                    i4 = i4 - i5;
                    if (i3 != i4) { block = 12; continue; }
                case 9:
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    i4 = ((api.u5.DefaultPlacement) self).c;
                    i4 = i4 % 8;
                    if (i4 != i1) { block = 12; continue; }
                case 11:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).c(i2);
                    i2 = i4;
                case 12:
                    i4 = ((api.u5.DefaultPlacement) self).b;
                    i4 = i4 + i1;
                    if (i3 != i4) { block = 16; continue; }
                case 13:
                    if (i0 != i5) { block = 16; continue; }
                case 14:
                    i4 = ((api.u5.DefaultPlacement) self).c;
                    i4 = i4 % 8;
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).d(i2);
                    i2 = i4;
                case 16:
                    i4 = ((api.u5.DefaultPlacement) self).b;
                    if (i3 >= i4) { block = 20; continue; }
                case 17:
                    if (i0 < 0) { block = 20; continue; }
                case 18:
                    i4 = ((api.u5.DefaultPlacement) self).g(i0, i3);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).j(i3, i0, i2);
                    i2 = i4;
                case 20:
                    i4 = i3 + -2;
                    i6 = i0 + 2;
                    if (i4 < 0) { block = 24; continue; }
                case 21:
                    i7 = ((api.u5.DefaultPlacement) self).c;
                    if (i6 < i7) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i3 = i4;
                    i0 = i6;
                    block = 16; continue;
                case 24:
                    i3 = i3 + -1;
                    i0 = i0 + 5;
                case 25:
                    if (i3 < 0) { block = 29; continue; }
                case 26:
                    i4 = ((api.u5.DefaultPlacement) self).c;
                    if (i0 >= i4) { block = 29; continue; }
                case 27:
                    i4 = ((api.u5.DefaultPlacement) self).g(i0, i3);
                    if (i4 == 0) { block = 29; continue; }
                case 28:
                    i4 = i2 + 1;
                    ((api.u5.DefaultPlacement) self).j(i3, i0, i2);
                    i2 = i4;
                case 29:
                    i4 = i3 + 2;
                    i6 = i0 + -2;
                    i7 = ((api.u5.DefaultPlacement) self).b;
                    if (i4 >= i7) { block = 33; continue; }
                case 30:
                    if (i6 >= 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i3 = i4;
                    i0 = i6;
                    block = 25; continue;
                case 33:
                    i3 = i3 + 5;
                    i0 = i0 + -1;
                    if (i3 < i7) { block = 1; continue; }
                case 34:
                    i4 = ((api.u5.DefaultPlacement) self).c;
                    if (i0 < i4) { block = 1; continue; }
                case 35:
                    i0 = 1;
                    i4 = i4 - i0;
                    i7 = i7 - i0;
                    i1 = ((api.u5.DefaultPlacement) self).g(i4, i7);
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    i1 = ((api.u5.DefaultPlacement) self).c;
                    i1 = i1 - i0;
                    i2 = ((api.u5.DefaultPlacement) self).b;
                    i2 = i2 - i0;
                    ((api.u5.DefaultPlacement) self).i(i1, i2, i0);
                    i1 = ((api.u5.DefaultPlacement) self).c;
                    i1 = i1 - i5;
                    i2 = ((api.u5.DefaultPlacement) self).b;
                    i2 = i2 - i5;
                    ((api.u5.DefaultPlacement) self).i(i1, i2, i0);
                case 37:
                    return;
            }
        }
    }

    /** i(IIZ)V */
    public static void i(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.u5.DefaultPlacement) self).d;
        i1 = ((api.u5.DefaultPlacement) self).c;
        arg2 = arg2 * i1;
        arg2 = arg2 + arg1;
        arg1 = (byte) arg3;
        ((byte[]) o0)[arg2] = (byte) arg1;
        return;
    }

    /** j(III)V */
    public static void j(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = arg1 + -2;
        i1 = arg2 + -2;
        i2 = 1;
        ((api.u5.DefaultPlacement) self).f(i0, i1, arg3, i2);
        i2 = arg2 + -1;
        i3 = 2;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg3, i3);
        i0 = arg1 + -1;
        i3 = 3;
        ((api.u5.DefaultPlacement) self).f(i0, i1, arg3, i3);
        i3 = 4;
        ((api.u5.DefaultPlacement) self).f(i0, i2, arg3, i3);
        i3 = 5;
        ((api.u5.DefaultPlacement) self).f(i0, arg2, arg3, i3);
        i0 = 6;
        ((api.u5.DefaultPlacement) self).f(arg1, i1, arg3, i0);
        i0 = 7;
        ((api.u5.DefaultPlacement) self).f(arg1, i2, arg3, i0);
        i0 = 8;
        ((api.u5.DefaultPlacement) self).f(arg1, arg2, arg3, i0);
        return;
    }
}
