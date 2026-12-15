package lowered.z7;

/** Progressions.kt (z7.f) */
public final class Progressions$f {
    /** Lz7/f$a; */
    public static Object k;
    public int first;
    public int last;
    public int step;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z7.Progressions$a$f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z7.Progressions$a$f$a) o0).$init(o1);
        api.z7.Progressions$f.k = o0;
        return;
    }

    /** <init>(III)V */
    public static void initialize(Object self, int start, int endInclusive, int step) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (step == 0) { block = 4; continue; }
                case 1:
                    i0 = -2147483648;
                    if (step == i0) { block = 3; continue; }
                case 2:
                    ((api.z7.Progressions$f) self).first = start;
                    start = api.n7.c.c(start, endInclusive, step);
                    ((api.z7.Progressions$f) self).last = start;
                    ((api.z7.Progressions$f) self).step = step;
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
    public static int getFirst(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z7.Progressions$f) self).first;
        return i0;
    }

    /** c()I */
    public static int getLast(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z7.Progressions$f) self).last;
        return i0;
    }

    /** d()I */
    public static int getStep(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z7.Progressions$f) self).step;
        return i0;
    }

    /** e()Lf7/I; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.z7.ProgressionIterators$g.$allocate();
        i1 = ((api.z7.Progressions$f) self).first;
        i2 = ((api.z7.Progressions$f) self).last;
        i3 = ((api.z7.Progressions$f) self).step;
        ((api.z7.ProgressionIterators$g) o0).$init(i1, i2, i3);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.z7.Progressions$f ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.z7.Progressions$f) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = other;
                    o0 = bridge.Runtime.cast(o0, api.z7.Progressions$f.class);
                    i0 = ((api.z7.Progressions$f) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.z7.Progressions$f) self).first;
                    other = bridge.Runtime.cast(other, api.z7.Progressions$f.class);
                    i1 = ((api.z7.Progressions$f) other).first;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    i0 = ((api.z7.Progressions$f) self).last;
                    i1 = ((api.z7.Progressions$f) other).last;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    i0 = ((api.z7.Progressions$f) self).step;
                    iA1 = ((api.z7.Progressions$f) other).step;
                    if (i0 != iA1) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    other = null;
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
                    i0 = ((api.z7.Progressions$f) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.z7.Progressions$f) self).first;
                    i0 = i0 * 31;
                    i1 = ((api.z7.Progressions$f) self).last;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.z7.Progressions$f) self).step;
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
                    i0 = ((api.z7.Progressions$f) self).step;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.z7.Progressions$f) self).first;
                    i3 = ((api.z7.Progressions$f) self).last;
                    if (i0 <= i3) { block = 5; continue; }
                case 2:
                    i1 = i2;
                    block = 5; continue;
                case 3:
                    i0 = ((api.z7.Progressions$f) self).first;
                    i3 = ((api.z7.Progressions$f) self).last;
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
        o0 = ((api.z7.Progressions$f) self).e();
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
                    i0 = ((api.z7.Progressions$f) self).step;
                    o1 = " step ";
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = ((api.z7.Progressions$f) self).first;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = "..";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.z7.Progressions$f) self).last;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.z7.Progressions$f) self).step;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = ((api.z7.Progressions$f) self).first;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = " downTo ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.z7.Progressions$f) self).last;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.z7.Progressions$f) self).step;
                    i1 = -i1;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }
}
