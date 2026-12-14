package lowered.p;

/** p.c */
public final class c {
    /** Lp/c$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    public boolean a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p.c$a) o0).$init(o1);
        api.p.c.h = o0;
        o0 = api.C3.q.a;
        o1 = api.p.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.p.c.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o14 = null;
        int i1 = 0, i2 = 0, i13 = 0, i14 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L;
        i13 = 127;
        i14 = 0;
        o14 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        l5 = 0L;
        l7 = 0L;
        l9 = 0L;
        l11 = 0L;
        o0 = self;
        ((api.p.c) o0).$init(i1, i2, l3, l5, l7, l9, l11, i13, o14);
        return;
    }

    /** <init>(ZIJJJJJ)V */
    public static void initialize$2(Object self, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6, long arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.p.c) self).a = arg1;
        ((api.p.c) self).b = arg2;
        ((api.p.c) self).c = arg3;
        ((api.p.c) self).d = arg4;
        ((api.p.c) self).e = arg5;
        ((api.p.c) self).f = arg6;
        ((api.p.c) self).g = arg7;
        return;
    }

    /** <init>(ZIJJJJJILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6, long arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, lA4 = 0L, lA6 = 0L, lA8 = 0L, lA10 = 0L, lA12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = arg1;
                case 3:
                    i2 = arg8 & 2;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = arg2;
                case 6:
                    i2 = arg8 & 4;
                    l3 = 0L;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    l5 = l3;
                    block = 9; continue;
                case 8:
                    l5 = arg3;
                case 9:
                    i2 = arg8 & 8;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    l7 = l3;
                    block = 12; continue;
                case 11:
                    l7 = arg4;
                case 12:
                    i2 = arg8 & 16;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    l9 = l3;
                    block = 15; continue;
                case 14:
                    l9 = arg5;
                case 15:
                    i2 = arg8 & 32;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    l11 = l3;
                    block = 18; continue;
                case 17:
                    l11 = arg6;
                case 18:
                    i2 = arg8 & 64;
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    l3 = arg7;
                case 21:
                    oA1 = self;
                    arg2 = i0;
                    iA3 = i1;
                    lA4 = l5;
                    lA6 = l7;
                    lA8 = l9;
                    lA10 = l11;
                    lA12 = l3;
                    ((api.p.c) oA1).$init(arg2, iA3, lA4, lA6, lA8, lA10, lA12);
                    return;
            }
        }
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.p.c.i;
        return o0;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.c) self).e;
        return l0;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.c) self).d;
        return l0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p.c) self).a;
        return i0;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.c) self).f;
        return l0;
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.c) self).c;
        return l0;
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p.c) self).g;
        return l0;
    }

    /** h(J)V */
    public static void h(Object self, long arg1) throws Throwable {
        ((api.p.c) self).e = arg1;
        return;
    }

    /** i(J)V */
    public static void i(Object self, long arg1) throws Throwable {
        ((api.p.c) self).d = arg1;
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        ((api.p.c) self).a = arg1;
        return;
    }

    /** k(J)V */
    public static void k(Object self, long arg1) throws Throwable {
        ((api.p.c) self).f = arg1;
        return;
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        ((api.p.c) self).b = arg1;
        return;
    }

    /** m(J)V */
    public static void m(Object self, long arg1) throws Throwable {
        ((api.p.c) self).c = arg1;
        return;
    }

    /** n(J)V */
    public static void n(Object self, long arg1) throws Throwable {
        ((api.p.c) self).g = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o12 = null;
        int i2 = 0, i11 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        l0 = ((api.p.c) self).c;
        i2 = ((api.p.c) self).b;
        l3 = ((api.p.c) self).d;
        l5 = ((api.p.c) self).e;
        l7 = ((api.p.c) self).f;
        l9 = ((api.p.c) self).g;
        i11 = ((api.p.c) self).a;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        ((api.java.lang.StringBuilder) o12).append(l0);
        o0 = " ";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(i2);
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l3);
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l5);
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l7);
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l9);
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(i11);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
