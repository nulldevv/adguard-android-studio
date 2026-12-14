package lowered.x7;

/** x7.c */
public abstract class c {
    /** Lx7/c$a; */
    public static Object e;
    /** Lx7/c; */
    public static Object i;

    /** b(I)I */
    public abstract int b(int arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x7.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x7.c$a) o0).$init(o1);
        api.x7.c.e = o0;
        o0 = api.n7.b.a;
        o0 = ((api.n7.a) o0).b();
        api.x7.c.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lx7/c; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.x7.c.i;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = 32;
        i0 = ((api.x7.c) self).b(i0);
        return i0;
    }

    /** d(I)I */
    public static int d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.x7.c) self).e(i0, arg1);
        return arg1;
    }

    /** e(II)I */
    public static int e(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.x7.d.b(arg1, arg2);
                    i0 = arg2 - arg1;
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i1 = -2147483648;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.x7.c) self).c();
                    if (arg1 > i0) { block = 3; continue; }
                case 4:
                    if (i0 >= arg2) { block = 3; continue; }
                case 5:
                    return i0;
                case 6:
                    arg2 = -i0;
                    arg2 = arg2 & i0;
                    if (arg2 != i0) { block = 8; continue; }
                case 7:
                    arg2 = api.x7.d.d(i0);
                    arg2 = ((api.x7.c) self).b(arg2);
                    block = 10; continue;
                case 8:
                    arg2 = ((api.x7.c) self).c();
                    arg2 = arg2 >>> 1;
                    i1 = arg2 % i0;
                    arg2 = arg2 - i1;
                    i2 = i0 + -1;
                    arg2 = arg2 + i2;
                    if (arg2 < 0) { block = 8; continue; }
                case 9:
                    arg2 = i1;
                case 10:
                    arg1 = arg1 + arg2;
                    return arg1;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = ((api.x7.c) self).c();
        l0 = (long) i0;
        i2 = 32;
        l0 = l0 << i2;
        i2 = ((api.x7.c) self).c();
        l2 = (long) i2;
        l0 = l0 + l2;
        return l0;
    }

    /** g(JJ)J */
    public static long g(Object self, long arg1, long arg2) throws Throwable {
        int i0 = 0, i2 = 0, i4 = 0, iA3 = 0, iA4 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.x7.d.c(arg1, arg2);
                    l0 = arg2 - arg1;
                    l2 = 0L;
                    i4 = Long.compare(l0, l2);
                    if (i4 <= 0) { block = 11; continue; }
                case 1:
                    arg2 = -l0;
                    arg2 = arg2 & l0;
                    iA3 = Long.compare(arg2, l0);
                    i4 = 1;
                    if (iA3 != 0) { block = 8; continue; }
                case 2:
                    iA3 = (int) l0;
                    iA4 = 32;
                    l0 = l0 >>> iA4;
                    i0 = (int) l0;
                    l1 = 4294967295L;
                    if (iA3 == 0) { block = 5; continue; }
                case 3:
                    iA3 = api.x7.d.d(iA3);
                    iA3 = ((api.x7.c) self).b(iA3);
                case 4:
                    arg2 = (long) iA3;
                    arg2 = arg2 & l1;
                    block = 10; continue;
                case 5:
                    if (i0 != i4) { block = 7; continue; }
                case 6:
                    iA3 = ((api.x7.c) self).c();
                    block = 4; continue;
                case 7:
                    iA3 = api.x7.d.d(i0);
                    iA3 = ((api.x7.c) self).b(iA3);
                    l3 = (long) iA3;
                    arg2 = l3 << iA4;
                    i0 = ((api.x7.c) self).c();
                    l3 = (long) i0;
                    l0 = l3 & l1;
                    arg2 = arg2 + l0;
                    block = 10; continue;
                case 8:
                    arg2 = ((api.x7.c) self).f();
                    arg2 = arg2 >>> i4;
                    l5 = arg2 % l0;
                    arg2 = arg2 - l5;
                    l7 = 1L;
                    l7 = l0 - l7;
                    arg2 = arg2 + l7;
                    iA3 = Long.compare(arg2, l2);
                    if (iA3 < 0) { block = 8; continue; }
                case 9:
                    arg2 = l5;
                case 10:
                    arg1 = arg1 + arg2;
                    return arg1;
                case 11:
                    l0 = ((api.x7.c) self).f();
                    i2 = Long.compare(arg1, l0);
                    if (i2 > 0) { block = 11; continue; }
                case 12:
                    i2 = Long.compare(l0, arg2);
                    if (i2 >= 0) { block = 11; continue; }
                case 13:
                    return l0;
            }
        }
    }
}
