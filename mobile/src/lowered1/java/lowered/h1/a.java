package lowered.h1;

/** h1.a */
public final class a {
    public long a;
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;

    /** <init>(JLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJJJJJ)V */
    public static void initialize(Object self, long arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l1 = 0L, l2 = 0L;
        o0 = self;
        o1 = arg2;
        o2 = "networkType";
        api.kotlin.jvm.internal.p.g(arg2, o2);
        ((api.java.lang.Object) self).$init();
        l2 = arg1;
        ((api.h1.a) o0).a = l2;
        ((api.h1.a) o0).b = o1;
        l1 = arg3;
        ((api.h1.a) o0).c = l1;
        l1 = arg4;
        ((api.h1.a) o0).d = l1;
        l1 = arg5;
        ((api.h1.a) o0).e = l1;
        l1 = arg6;
        ((api.h1.a) o0).f = l1;
        l1 = arg7;
        ((api.h1.a) o0).g = l1;
        l1 = arg8;
        ((api.h1.a) o0).h = l1;
        l1 = arg9;
        ((api.h1.a) o0).i = l1;
        l1 = arg10;
        ((api.h1.a) o0).j = l1;
        l1 = arg11;
        ((api.h1.a) o0).k = l1;
        l1 = arg12;
        ((api.h1.a) o0).l = l1;
        l1 = arg13;
        ((api.h1.a) o0).m = l1;
        l1 = arg14;
        ((api.h1.a) o0).n = l1;
        l1 = arg15;
        ((api.h1.a) o0).o = l1;
        return;
    }

    /** <init>(JLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJJJJJILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, long arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, int arg16, Object arg17) throws Throwable {
        Object o4 = null, o7 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L, l32 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg16;
                    i1 = i0 & 4;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l8 = l2;
                    block = 3; continue;
                case 2:
                    l8 = arg3;
                case 3:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l10 = l2;
                    block = 6; continue;
                case 5:
                    l10 = arg4;
                case 6:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l12 = l2;
                    block = 9; continue;
                case 8:
                    l12 = arg5;
                case 9:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l14 = l2;
                    block = 12; continue;
                case 11:
                    l14 = arg6;
                case 12:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l16 = l2;
                    block = 15; continue;
                case 14:
                    l16 = arg7;
                case 15:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l18 = l2;
                    block = 18; continue;
                case 17:
                    l18 = arg8;
                case 18:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l20 = l2;
                    block = 21; continue;
                case 20:
                    l20 = arg9;
                case 21:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l22 = l2;
                    block = 24; continue;
                case 23:
                    l22 = arg10;
                case 24:
                    i1 = i0 & 1024;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    l24 = l2;
                    block = 27; continue;
                case 26:
                    l24 = arg11;
                case 27:
                    i1 = i0 & 2048;
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    l26 = l2;
                    block = 30; continue;
                case 29:
                    l26 = arg12;
                case 30:
                    i1 = i0 & 4096;
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    l28 = l2;
                    block = 33; continue;
                case 32:
                    l28 = arg13;
                case 33:
                    i1 = i0 & 8192;
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    l30 = l2;
                    block = 36; continue;
                case 35:
                    l30 = arg14;
                case 36:
                    i0 = i0 & 16384;
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    l32 = l2;
                    block = 39; continue;
                case 38:
                    l32 = arg15;
                case 39:
                    o4 = self;
                    l5 = arg1;
                    o7 = arg2;
                    ((api.h1.a) o4).$init(l5, o7, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, l32);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        ((api.h1.a) self).c = l0;
        ((api.h1.a) self).d = l0;
        ((api.h1.a) self).e = l0;
        ((api.h1.a) self).f = l0;
        ((api.h1.a) self).g = l0;
        ((api.h1.a) self).h = l0;
        ((api.h1.a) self).i = l0;
        ((api.h1.a) self).j = l0;
        ((api.h1.a) self).k = l0;
        ((api.h1.a) self).l = l0;
        ((api.h1.a) self).m = l0;
        ((api.h1.a) self).n = l0;
        ((api.h1.a) self).o = l0;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.h1.a) self).a = l0;
        return;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).c;
        return l0;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).e;
        return l0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).d;
        return l0;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).h;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.h1.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.h1.a.class);
                    l3 = ((api.h1.a) self).a;
                    l5 = ((api.h1.a) arg1).a;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.h1.a) self).b;
                    o3 = ((api.h1.a) arg1).b;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.h1.a) self).c;
                    l5 = ((api.h1.a) arg1).c;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    l3 = ((api.h1.a) self).d;
                    l5 = ((api.h1.a) arg1).d;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.h1.a) self).e;
                    l5 = ((api.h1.a) arg1).e;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.h1.a) self).f;
                    l5 = ((api.h1.a) arg1).f;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.h1.a) self).g;
                    l5 = ((api.h1.a) arg1).g;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.h1.a) self).h;
                    l5 = ((api.h1.a) arg1).h;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.h1.a) self).i;
                    l5 = ((api.h1.a) arg1).i;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    l3 = ((api.h1.a) self).j;
                    l5 = ((api.h1.a) arg1).j;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.h1.a) self).k;
                    l5 = ((api.h1.a) arg1).k;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    l3 = ((api.h1.a) self).l;
                    l5 = ((api.h1.a) arg1).l;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    l3 = ((api.h1.a) self).m;
                    l5 = ((api.h1.a) arg1).m;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    l3 = ((api.h1.a) self).n;
                    l5 = ((api.h1.a) arg1).n;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    l3 = ((api.h1.a) self).o;
                    l5 = ((api.h1.a) arg1).o;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).f;
        return l0;
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).g;
        return l0;
    }

    /** h()J */
    public static long h(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).m;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        l0 = ((api.h1.a) self).a;
        i0 = api.java.lang.Long.$hashCode(l0);
        i0 = i0 * 31;
        o1 = ((api.h1.a) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).c;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).d;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).e;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).f;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).g;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).h;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).i;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).j;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).k;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).l;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).m;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).n;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.h1.a) self).o;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        return i0;
    }

    /** i()J */
    public static long i(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).n;
        return l0;
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).j;
        return l0;
    }

    /** k()J */
    public static long k(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).k;
        return l0;
    }

    /** l()J */
    public static long l(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).i;
        return l0;
    }

    /** m()J */
    public static long m(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).l;
        return l0;
    }

    /** n()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).b;
        return o0;
    }

    /** o()J */
    public static long o(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).a;
        return l0;
    }

    /** p()J */
    public static long p(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h1.a) self).o;
        return l0;
    }

    /** q(JJJJJJJJJJJJJ)V */
    public static void q(Object self, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = self;
        l1 = ((api.h1.a) o0).c;
        l1 = l1 + arg1;
        ((api.h1.a) o0).c = l1;
        l1 = ((api.h1.a) o0).d;
        l1 = l1 + arg2;
        ((api.h1.a) o0).d = l1;
        l1 = ((api.h1.a) o0).e;
        l1 = l1 + arg3;
        ((api.h1.a) o0).e = l1;
        l1 = ((api.h1.a) o0).f;
        l1 = l1 + arg4;
        ((api.h1.a) o0).f = l1;
        l1 = ((api.h1.a) o0).g;
        l1 = l1 + arg5;
        ((api.h1.a) o0).g = l1;
        l1 = ((api.h1.a) o0).h;
        l1 = l1 + arg6;
        ((api.h1.a) o0).h = l1;
        l1 = ((api.h1.a) o0).i;
        l1 = l1 + arg7;
        ((api.h1.a) o0).i = l1;
        l1 = ((api.h1.a) o0).j;
        l1 = l1 + arg8;
        ((api.h1.a) o0).j = l1;
        l1 = ((api.h1.a) o0).k;
        l1 = l1 + arg9;
        ((api.h1.a) o0).k = l1;
        l1 = ((api.h1.a) o0).l;
        l1 = l1 + arg10;
        ((api.h1.a) o0).l = l1;
        l1 = ((api.h1.a) o0).m;
        l1 = l1 + arg11;
        ((api.h1.a) o0).m = l1;
        l1 = ((api.h1.a) o0).o;
        l1 = l1 + arg13;
        ((api.h1.a) o0).o = l1;
        l1 = ((api.h1.a) o0).n;
        l1 = l1 + arg12;
        ((api.h1.a) o0).n = l1;
        return;
    }

    /** r(Lh1/a;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o28 = null;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l29 = 0L;
        o0 = arg1;
        o1 = self;
        o2 = "other";
        api.kotlin.jvm.internal.p.g(o0, o2);
        l2 = ((api.h1.a) o0).c;
        l4 = ((api.h1.a) o0).d;
        l6 = ((api.h1.a) o0).e;
        l8 = ((api.h1.a) o0).f;
        l10 = ((api.h1.a) o0).g;
        l12 = ((api.h1.a) o0).h;
        l14 = ((api.h1.a) o0).i;
        o28 = o1;
        l29 = l2;
        l1 = ((api.h1.a) o0).j;
        l16 = l1;
        l1 = ((api.h1.a) o0).k;
        l18 = l1;
        l1 = ((api.h1.a) o0).l;
        l20 = l1;
        l1 = ((api.h1.a) o0).m;
        l22 = l1;
        l1 = ((api.h1.a) o0).n;
        l24 = l1;
        l0 = ((api.h1.a) o0).o;
        l26 = l0;
        o1 = o28;
        l2 = l29;
        ((api.h1.a) o1).q(l2, l4, l6, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26);
        return;
    }

    /** s(J)V */
    public static void s(Object self, long arg1) throws Throwable {
        ((api.h1.a) self).a = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o14 = null;
        long l1 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L;
        o0 = self;
        l1 = ((api.h1.a) o0).a;
        o3 = ((api.h1.a) o0).b;
        l4 = ((api.h1.a) o0).c;
        l6 = ((api.h1.a) o0).d;
        l8 = ((api.h1.a) o0).e;
        l10 = ((api.h1.a) o0).f;
        l12 = ((api.h1.a) o0).g;
        l14 = ((api.h1.a) o0).h;
        l16 = l14;
        l14 = ((api.h1.a) o0).i;
        l18 = l14;
        l14 = ((api.h1.a) o0).j;
        l20 = l14;
        l14 = ((api.h1.a) o0).k;
        l22 = l14;
        l14 = ((api.h1.a) o0).l;
        l24 = l14;
        l14 = ((api.h1.a) o0).m;
        l26 = l14;
        l14 = ((api.h1.a) o0).n;
        l28 = l14;
        l14 = ((api.h1.a) o0).o;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        l30 = l14;
        o14 = "SimplifiedConnectionStatistics(time=";
        ((api.java.lang.StringBuilder) o0).append(o14);
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", networkType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", blockedAds=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l4);
        o1 = ", blockedTrackers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l6);
        o1 = ", blockedThreats=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l8);
        o1 = ", bytesSaved=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l10);
        o1 = ", bytesSent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l12);
        o1 = ", bytesReceived=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l16;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataUploaded=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l18;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataDownloaded=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l20;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsDataSaved=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l22;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsTotalRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l24;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsBlockedRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l26;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", dnsBlockedTrackers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l28;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", totalRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l30;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
