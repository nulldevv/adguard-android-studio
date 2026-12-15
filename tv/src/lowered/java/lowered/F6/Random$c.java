package lowered.F6;

/** Random.kt (F6.c) */
public abstract class Random$c {
    /** LF6/c$a; */
    public static Object e;
    /** LF6/c; */
    public static Object i;

    /** b(I)I */
    public abstract int b(int bitCount);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F6.Random$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F6.Random$a) o0).$init(o1);
        api.F6.Random$c.e = o0;
        o0 = api.v6.PlatformImplementations$b.a;
        o0 = ((api.v6.a) o0).b();
        api.F6.Random$c.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LF6/c; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.F6.Random$c.i;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = 32;
        i0 = ((api.F6.Random$c) self).b(i0);
        return i0;
    }

    /** d(I)I */
    public static int d(Object self, int until) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        until = ((api.F6.Random$c) self).e(i0, until);
        return until;
    }

    /** e(II)I */
    public static int e(Object self, int from, int until) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.F6.Random$d.b(from, until);
                    i0 = until - from;
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i1 = -2147483648;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.F6.Random$c) self).c();
                    if (from > i0) { block = 3; continue; }
                case 4:
                    if (i0 >= until) { block = 3; continue; }
                case 5:
                    return i0;
                case 6:
                    until = -i0;
                    until = until & i0;
                    if (until != i0) { block = 8; continue; }
                case 7:
                    until = api.F6.Random$d.d(i0);
                    until = ((api.F6.Random$c) self).b(until);
                    block = 10; continue;
                case 8:
                    until = ((api.F6.Random$c) self).c();
                    until = until >>> 1;
                    i1 = until % i0;
                    until = until - i1;
                    i2 = i0 + -1;
                    until = until + i2;
                    if (until < 0) { block = 8; continue; }
                case 9:
                    until = i1;
                case 10:
                    from = from + until;
                    return from;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = ((api.F6.Random$c) self).c();
        l0 = (long) i0;
        i2 = 32;
        l0 = l0 << i2;
        i2 = ((api.F6.Random$c) self).c();
        l2 = (long) i2;
        l0 = l0 + l2;
        return l0;
    }

    /** g(JJ)J */
    public static long g(Object self, long from, long until) throws Throwable {
        int i0 = 0, i2 = 0, i4 = 0, iA3 = 0, iA4 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.F6.Random$d.c(from, until);
                    l0 = until - from;
                    l2 = 0L;
                    i4 = Long.compare(l0, l2);
                    if (i4 <= 0) { block = 11; continue; }
                case 1:
                    until = -l0;
                    until = until & l0;
                    iA3 = Long.compare(until, l0);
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
                    iA3 = api.F6.Random$d.d(iA3);
                    iA3 = ((api.F6.Random$c) self).b(iA3);
                case 4:
                    until = (long) iA3;
                    until = until & l1;
                    block = 10; continue;
                case 5:
                    if (i0 != i4) { block = 7; continue; }
                case 6:
                    iA3 = ((api.F6.Random$c) self).c();
                    block = 4; continue;
                case 7:
                    iA3 = api.F6.Random$d.d(i0);
                    iA3 = ((api.F6.Random$c) self).b(iA3);
                    l3 = (long) iA3;
                    until = l3 << iA4;
                    i0 = ((api.F6.Random$c) self).c();
                    l3 = (long) i0;
                    l0 = l3 & l1;
                    until = until + l0;
                    block = 10; continue;
                case 8:
                    until = ((api.F6.Random$c) self).f();
                    until = until >>> i4;
                    l5 = until % l0;
                    until = until - l5;
                    l7 = 1L;
                    l7 = l0 - l7;
                    until = until + l7;
                    iA3 = Long.compare(until, l2);
                    if (iA3 < 0) { block = 8; continue; }
                case 9:
                    until = l5;
                case 10:
                    from = from + until;
                    return from;
                case 11:
                    l0 = ((api.F6.Random$c) self).f();
                    i2 = Long.compare(from, l0);
                    if (i2 > 0) { block = 11; continue; }
                case 12:
                    i2 = Long.compare(l0, until);
                    if (i2 >= 0) { block = 11; continue; }
                case 13:
                    return l0;
            }
        }
    }
}
