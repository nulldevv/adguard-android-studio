package lowered.H6;

/** H6.k */
public final class k {
    /** LH6/k$a; */
    public static Object l;
    /** LH6/k; */
    public static Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = api.H6.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H6.k$a) o0).$init(o1);
        api.H6.k.l = o0;
        o0 = api.H6.k.$allocate();
        l1 = 1L;
        l3 = 0L;
        ((api.H6.k) o0).$init(l1, l3);
        api.H6.k.m = o0;
        return;
    }

    /** <init>(JJ)V */
    public static void initialize(Object self, long arg1, long arg2) throws Throwable {
        Object o0 = null;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        l5 = 1L;
        o0 = self;
        l1 = arg1;
        l3 = arg2;
        ((api.H6.i) o0).$init(l1, l3, l5);
        return;
    }

    /** g()LH6/k; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.H6.k.m;
        return o0;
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
                    i0 = (arg1 instanceof api.H6.k ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.H6.k) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.H6.k.class);
                    i0 = ((api.H6.k) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    l0 = ((api.H6.i) self).b();
                    arg1 = bridge.Runtime.cast(arg1, api.H6.k.class);
                    l2 = ((api.H6.i) arg1).b();
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    l0 = ((api.H6.i) self).c();
                    l2 = ((api.H6.i) arg1).c();
                    iA1 = Long.compare(l0, l2);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** getEndInclusive()Ljava/lang/Comparable; */
    public static Object getEndInclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H6.k) self).j();
        return o0;
    }

    /** getStart()Ljava/lang/Comparable; */
    public static Object getStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H6.k) self).k();
        return o0;
    }

    /** h(J)Z */
    public static int h(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H6.i) self).b();
                    i0 = Long.compare(l0, arg1);
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    l0 = ((api.H6.i) self).c();
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.k) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = 31;
                    l0 = (long) i0;
                    l2 = ((api.H6.i) self).b();
                    l4 = ((api.H6.i) self).b();
                    i6 = 32;
                    l4 = l4 >>> i6;
                    l2 = l2 ^ l4;
                    l0 = l0 * l2;
                    l2 = ((api.H6.i) self).c();
                    l4 = ((api.H6.i) self).c();
                    l4 = l4 >>> i6;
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
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H6.i) self).b();
                    l2 = ((api.H6.i) self).c();
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j()Ljava/lang/Long; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.H6.i) self).c();
        o0 = api.java.lang.Long.valueOf(l0);
        return o0;
    }

    /** k()Ljava/lang/Long; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.H6.i) self).b();
        o0 = api.java.lang.Long.valueOf(l0);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        l1 = ((api.H6.i) self).b();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = "..";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.H6.i) self).c();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
