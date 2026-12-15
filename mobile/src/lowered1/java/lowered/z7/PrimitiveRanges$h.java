package lowered.z7;

/** PrimitiveRanges.kt (z7.h) */
public final class PrimitiveRanges$h {
    /** Lz7/h$a; */
    public static Object l;
    /** Lz7/h; */
    public static Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.z7.PrimitiveRanges$a$h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z7.PrimitiveRanges$a$h$a) o0).$init(o1);
        api.z7.PrimitiveRanges$h.l = o0;
        o0 = api.z7.PrimitiveRanges$h.$allocate();
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.z7.PrimitiveRanges$h) o0).$init(i1, i2);
        api.z7.PrimitiveRanges$h.m = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int start, int endInclusive) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.z7.Progressions$f) self).$init(start, endInclusive, i0);
        return;
    }

    /** g()Lz7/h; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.z7.PrimitiveRanges$h.m;
        return o0;
    }

    /** contains(Ljava/lang/Comparable;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        iA1 = ((api.z7.PrimitiveRanges$h) self).h(iA1);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.z7.PrimitiveRanges$h ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.z7.PrimitiveRanges$h) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = other;
                    o0 = bridge.Runtime.cast(o0, api.z7.PrimitiveRanges$h.class);
                    i0 = ((api.z7.PrimitiveRanges$h) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.z7.Progressions$f) self).getFirst();
                    other = bridge.Runtime.cast(other, api.z7.PrimitiveRanges$h.class);
                    i1 = ((api.z7.Progressions$f) other).getFirst();
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    i0 = ((api.z7.Progressions$f) self).getLast();
                    iA1 = ((api.z7.Progressions$f) other).getLast();
                    if (i0 != iA1) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    other = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** getEndInclusive()Ljava/lang/Comparable; */
    public static Object getEndInclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z7.PrimitiveRanges$h) self).getEndInclusive();
        return o0;
    }

    /** getStart()Ljava/lang/Comparable; */
    public static Object getStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z7.PrimitiveRanges$h) self).getStart();
        return o0;
    }

    /** h(I)Z */
    public static int h(Object self, int value) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.Progressions$f) self).getFirst();
                    if (i0 > value) { block = 3; continue; }
                case 1:
                    i0 = ((api.z7.Progressions$f) self).getLast();
                    if (value > i0) { block = 3; continue; }
                case 2:
                    value = 1;
                    block = 4; continue;
                case 3:
                    value = 0;
                    oA1 = null;
                case 4:
                    return value;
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
                    i0 = ((api.z7.PrimitiveRanges$h) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.z7.Progressions$f) self).getFirst();
                    i0 = i0 * 31;
                    i1 = ((api.z7.Progressions$f) self).getLast();
                    i0 = i0 + i1;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.Progressions$f) self).getFirst();
                    i1 = ((api.z7.Progressions$f) self).getLast();
                    if (i0 <= i1) { block = 2; continue; }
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

    /** j()Ljava/lang/Integer; */
    public static Object getEndInclusive2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.z7.Progressions$f) self).getLast();
        o0 = api.java.lang.Integer.valueOf(i0);
        return o0;
    }

    /** k()Ljava/lang/Integer; */
    public static Object getStart2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.z7.Progressions$f) self).getFirst();
        o0 = api.java.lang.Integer.valueOf(i0);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.z7.Progressions$f) self).getFirst();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "..";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.z7.Progressions$f) self).getLast();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
