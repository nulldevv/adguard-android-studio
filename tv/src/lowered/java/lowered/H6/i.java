package lowered.H6;

/** H6.i */
public final class i {
    /** LH6/i$a; */
    public static Object k;
    public long e;
    public long i;
    public long j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H6.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H6.i$a) o0).$init(o1);
        api.H6.i.k = o0;
        return;
    }

    /** <init>(JJJ)V */
    public static void initialize(Object self, long arg1, long arg2, long arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    l0 = 0L;
                    i0 = Long.compare(arg3, l0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg3, l0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.H6.i) self).e = arg1;
                    arg1 = api.v6.c.d(arg1, arg2, arg3);
                    ((api.H6.i) self).i = arg1;
                    ((api.H6.i) self).j = arg3;
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Step must be greater than Long.MIN_VALUE to avoid overflow on negation.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Step must be non-zero.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.H6.i) self).e;
        return l0;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.H6.i) self).i;
        return l0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.H6.i) self).j;
        return l0;
    }

    /** e()Ln6/J; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o7 = null;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        o7 = api.H6.j.$allocate();
        l1 = ((api.H6.i) self).e;
        l3 = ((api.H6.i) self).i;
        l5 = ((api.H6.i) self).j;
        o0 = o7;
        ((api.H6.j) o0).$init(l1, l3, l5);
        return o7;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H6.i ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.H6.i) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.H6.i.class);
                    i0 = ((api.H6.i) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    l0 = ((api.H6.i) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.H6.i.class);
                    l2 = ((api.H6.i) arg1).e;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    l0 = ((api.H6.i) self).i;
                    l2 = ((api.H6.i) arg1).i;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    l0 = ((api.H6.i) self).j;
                    l2 = ((api.H6.i) arg1).j;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.i) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = 31;
                    l0 = (long) i0;
                    l2 = ((api.H6.i) self).e;
                    i4 = 32;
                    l5 = l2 >>> i4;
                    l2 = l2 ^ l5;
                    l2 = l2 * l0;
                    l5 = ((api.H6.i) self).i;
                    l7 = l5 >>> i4;
                    l5 = l5 ^ l7;
                    l2 = l2 + l5;
                    l0 = l0 * l2;
                    l2 = ((api.H6.i) self).j;
                    l4 = l2 >>> i4;
                    l2 = l2 ^ l4;
                    l0 = l0 + l2;
                    i0 = (int) l0;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H6.i) self).j;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    l3 = ((api.H6.i) self).e;
                    l5 = ((api.H6.i) self).i;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = Long.compare(l3, l5);
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    i1 = i2;
                    block = 5; continue;
                case 3:
                    i0 = Long.compare(l3, l5);
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H6.i) self).e();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H6.i) self).j;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    o1 = " step ";
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l2 = ((api.H6.i) self).e;
                    ((api.java.lang.StringBuilder) o0).append(l2);
                    o2 = "..";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    l2 = ((api.H6.i) self).i;
                    ((api.java.lang.StringBuilder) o0).append(l2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.H6.i) self).j;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l2 = ((api.H6.i) self).e;
                    ((api.java.lang.StringBuilder) o0).append(l2);
                    o2 = " downTo ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    l2 = ((api.H6.i) self).i;
                    ((api.java.lang.StringBuilder) o0).append(l2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.H6.i) self).j;
                    l1 = -l1;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }
}
