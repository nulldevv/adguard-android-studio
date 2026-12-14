package lowered.p;

/** p.b */
public final class b {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public double k;
    public double l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o26 = null;
        int i25 = 0, i26 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L;
        o0 = self;
        i25 = 4095;
        i26 = 0;
        o26 = null;
        l1 = 0L;
        l3 = 0L;
        l5 = 0L;
        l7 = 0L;
        l9 = 0L;
        l11 = 0L;
        l13 = 0L;
        l15 = 0L;
        l17 = 0L;
        l19 = 0L;
        l21 = 0L;
        l23 = 0L;
        ((api.p.b) o0).$init(l1, l3, l5, l7, l9, l11, l13, l15, l17, l19, Double.longBitsToDouble(l21), Double.longBitsToDouble(l23), i25, o26);
        return;
    }

    /** <init>(JJJJJJJJJJDD)V */
    public static void initialize$2(Object self, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, double arg11, double arg12) throws Throwable {
        long bits11 = Double.doubleToRawLongBits(arg11);
        long bits12 = Double.doubleToRawLongBits(arg12);
        Object o0 = null;
        long l1 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        l1 = arg1;
        ((api.p.b) o0).a = l1;
        l1 = arg2;
        ((api.p.b) o0).b = l1;
        l1 = arg3;
        ((api.p.b) o0).c = l1;
        l1 = arg4;
        ((api.p.b) o0).d = l1;
        l1 = arg5;
        ((api.p.b) o0).e = l1;
        l1 = arg6;
        ((api.p.b) o0).f = l1;
        l1 = arg7;
        ((api.p.b) o0).g = l1;
        l1 = arg8;
        ((api.p.b) o0).h = l1;
        l1 = arg9;
        ((api.p.b) o0).i = l1;
        l1 = arg10;
        ((api.p.b) o0).j = l1;
        l1 = bits11;
        ((api.p.b) o0).k = Double.longBitsToDouble(l1);
        l1 = bits12;
        ((api.p.b) o0).l = Double.longBitsToDouble(l1);
        return;
    }

    /** <init>(JJJJJJJJJJDDILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, double arg11, double arg12, int arg13, Object arg14) throws Throwable {
        long bits11 = Double.doubleToRawLongBits(arg11);
        long bits12 = Double.doubleToRawLongBits(arg12);
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, lA2 = 0L, lA4 = 0L, lA6 = 0L, lA8 = 0L, lA10 = 0L, lA12 = 0L, lA14 = 0L, lA16 = 0L, lA18 = 0L, lA20 = 0L, lA22 = 0L, lA24 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg13;
                    i1 = i0 & 1;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l4 = l2;
                    block = 3; continue;
                case 2:
                    l4 = arg1;
                case 3:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l6 = l2;
                    block = 6; continue;
                case 5:
                    l6 = arg2;
                case 6:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l8 = l2;
                    block = 9; continue;
                case 8:
                    l8 = arg3;
                case 9:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l10 = l2;
                    block = 12; continue;
                case 11:
                    l10 = arg4;
                case 12:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l12 = l2;
                    block = 15; continue;
                case 14:
                    l12 = arg5;
                case 15:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l14 = l2;
                    block = 18; continue;
                case 17:
                    l14 = arg6;
                case 18:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l16 = l2;
                    block = 21; continue;
                case 20:
                    l16 = arg7;
                case 21:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l18 = l2;
                    block = 24; continue;
                case 23:
                    l18 = arg8;
                case 24:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    l20 = l2;
                    block = 27; continue;
                case 26:
                    l20 = arg9;
                case 27:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    l2 = arg10;
                case 30:
                    i1 = i0 & 1024;
                    l22 = 0L;
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    l24 = l22;
                    block = 33; continue;
                case 32:
                    l24 = bits11;
                case 33:
                    i0 = i0 & 2048;
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    l22 = bits12;
                case 36:
                    oA1 = self;
                    lA2 = l4;
                    lA4 = l6;
                    lA6 = l8;
                    lA8 = l10;
                    lA10 = l12;
                    lA12 = l14;
                    lA14 = l16;
                    lA16 = l18;
                    lA18 = l20;
                    lA20 = l2;
                    lA22 = l24;
                    lA24 = l22;
                    ((api.p.b) oA1).$init(lA2, lA4, lA6, lA8, lA10, lA12, lA14, lA16, lA18, lA20, Double.longBitsToDouble(lA22), Double.longBitsToDouble(lA24));
                    return;
            }
        }
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).c;
        return l0;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).d;
        return l0;
    }

    /** c()D */
    public static double c(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.p.b) self).l);
        return Double.longBitsToDouble(l0);
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).g;
        return l0;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).h;
        return l0;
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).i;
        return l0;
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).a;
        return l0;
    }

    /** h()J */
    public static long h(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).b;
        return l0;
    }

    /** i()D */
    public static double i(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.p.b) self).k);
        return Double.longBitsToDouble(l0);
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).e;
        return l0;
    }

    /** k()J */
    public static long k(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).f;
        return l0;
    }

    /** l()J */
    public static long l(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.b) self).j;
        return l0;
    }

    /** m(J)V */
    public static void m(Object self, long arg1) throws Throwable {
        ((api.p.b) self).c = arg1;
        return;
    }

    /** n(J)V */
    public static void n(Object self, long arg1) throws Throwable {
        ((api.p.b) self).d = arg1;
        return;
    }

    /** o(D)V */
    public static void o(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.p.b) self).l = Double.longBitsToDouble(bits1);
        return;
    }

    /** p(J)V */
    public static void p(Object self, long arg1) throws Throwable {
        ((api.p.b) self).g = arg1;
        return;
    }

    /** q(J)V */
    public static void q(Object self, long arg1) throws Throwable {
        ((api.p.b) self).h = arg1;
        return;
    }

    /** r(J)V */
    public static void r(Object self, long arg1) throws Throwable {
        ((api.p.b) self).i = arg1;
        return;
    }

    /** s(J)V */
    public static void s(Object self, long arg1) throws Throwable {
        ((api.p.b) self).a = arg1;
        return;
    }

    /** t(J)V */
    public static void t(Object self, long arg1) throws Throwable {
        ((api.p.b) self).b = arg1;
        return;
    }

    /** u(D)V */
    public static void u(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.p.b) self).k = Double.longBitsToDouble(bits1);
        return;
    }

    /** v(J)V */
    public static void v(Object self, long arg1) throws Throwable {
        ((api.p.b) self).e = arg1;
        return;
    }

    /** w(J)V */
    public static void w(Object self, long arg1) throws Throwable {
        ((api.p.b) self).f = arg1;
        return;
    }

    /** x(J)V */
    public static void x(Object self, long arg1) throws Throwable {
        ((api.p.b) self).j = arg1;
        return;
    }
}
