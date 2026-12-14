package lowered.H6;

/** H6.f */
public final class f {
    /** LH6/f$a; */
    public static Object k;
    public int e;
    public int i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H6.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H6.f$a) o0).$init(o1);
        api.H6.f.k = o0;
        return;
    }

    /** <init>(III)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    i0 = -2147483648;
                    if (arg3 == i0) { block = 3; continue; }
                case 2:
                    ((api.H6.f) self).e = arg1;
                    arg1 = api.v6.c.c(arg1, arg2, arg3);
                    ((api.H6.f) self).i = arg1;
                    ((api.H6.f) self).j = arg3;
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Step must be greater than Int.MIN_VALUE to avoid overflow on negation.";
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

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H6.f) self).e;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H6.f) self).i;
        return i0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H6.f) self).j;
        return i0;
    }

    /** e()Ln6/I; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.H6.g.$allocate();
        i1 = ((api.H6.f) self).e;
        i2 = ((api.H6.f) self).i;
        i3 = ((api.H6.f) self).j;
        ((api.H6.g) o0).$init(i1, i2, i3);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H6.f ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.H6.f) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.H6.f.class);
                    i0 = ((api.H6.f) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.H6.f) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.H6.f.class);
                    i1 = ((api.H6.f) arg1).e;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    i0 = ((api.H6.f) self).i;
                    i1 = ((api.H6.f) arg1).i;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    i0 = ((api.H6.f) self).j;
                    iA1 = ((api.H6.f) arg1).j;
                    if (i0 != iA1) { block = 7; continue; }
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
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.f) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.H6.f) self).e;
                    i0 = i0 * 31;
                    i1 = ((api.H6.f) self).i;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.H6.f) self).j;
                    i0 = i0 + i1;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.f) self).j;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.H6.f) self).e;
                    i3 = ((api.H6.f) self).i;
                    if (i0 <= i3) { block = 5; continue; }
                case 2:
                    i1 = i2;
                    block = 5; continue;
                case 3:
                    i0 = ((api.H6.f) self).e;
                    i3 = ((api.H6.f) self).i;
                    if (i0 >= i3) { block = 5; continue; }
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
        o0 = ((api.H6.f) self).e();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.f) self).j;
                    o1 = " step ";
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = ((api.H6.f) self).e;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = "..";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.H6.f) self).i;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.H6.f) self).j;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = ((api.H6.f) self).e;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = " downTo ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.H6.f) self).i;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.H6.f) self).j;
                    i1 = -i1;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }
}
