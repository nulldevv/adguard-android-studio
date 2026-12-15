package lowered.z7;

/** _Ranges.kt (z7.n) */
public final class n {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.z7.Ranges$m) self).$init();
        return;
    }

    /** b(FF)F */
    public static float b(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    bits0 = bits1;
                case 2:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** c(II)I */
    public static int c(int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** d(JJ)J */
    public static long d(long arg1, long arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** e(FF)F */
    public static float e(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    bits0 = bits1;
                case 2:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** f(II)I */
    public static int f(int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= arg2) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** g(JJ)J */
    public static long g(long arg1, long arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** h(DDD)D */
    public static double h(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, oA0 = null, oA1 = null, oA4 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits2));
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return Double.longBitsToDouble(bits1);
                case 3:
                    iA2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits2));
                    if (iA2 <= 0) { block = 5; continue; }
                case 4:
                    return Double.longBitsToDouble(bits2);
                case 5:
                    return Double.longBitsToDouble(bits0);
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Cannot coerce value to an empty range: maximum ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(Double.longBitsToDouble(bits2));
                    oA4 = " is less than minimum ";
                    ((api.java.lang.StringBuilder) oA1).append(oA4);
                    ((api.java.lang.StringBuilder) oA1).append(Double.longBitsToDouble(bits1));
                    iA2 = 46;
                    ((api.java.lang.StringBuilder) oA1).append$3(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** i(FFF)F */
    public static float i(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return Float.intBitsToFloat(bits1);
                case 3:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 5; continue; }
                case 4:
                    return Float.intBitsToFloat(bits2);
                case 5:
                    return Float.intBitsToFloat(bits0);
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot coerce value to an empty range: maximum ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA2 = " is less than minimum ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits1));
                    bits1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(bits1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** j(III)I */
    public static int j(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 > arg3) { block = 6; continue; }
                case 1:
                    if (arg1 >= arg2) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    if (arg1 <= arg3) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    return arg1;
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot coerce value to an empty range: maximum ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA2 = " is less than minimum ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** k(JJJ)J */
    public static long k(long arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null, oA4 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Long.compare(arg2, arg3);
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    iA2 = Long.compare(arg1, arg3);
                    if (iA2 <= 0) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    return arg1;
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Cannot coerce value to an empty range: maximum ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg3);
                    oA4 = " is less than minimum ";
                    ((api.java.lang.StringBuilder) oA1).append(oA4);
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    iA2 = 46;
                    ((api.java.lang.StringBuilder) oA1).append$3(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** l(JLz7/e;)J */
    public static long l(long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "range";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg2 instanceof api.z7.Ranges$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.java.lang.Long.valueOf(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.z7.Ranges$d.class);
                    oA0 = api.z7.n.m(oA0, arg2);
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) oA0).longValue();
                    return arg1;
                case 2:
                    i0 = ((api.z7.Range) arg2).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.z7.Range) arg2).getStart();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) o0).longValue();
                    i0 = Long.compare(arg1, l0);
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    oA0 = ((api.z7.Range) arg2).getStart();
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) oA0).longValue();
                    block = 7; continue;
                case 5:
                    o0 = ((api.z7.Range) arg2).getEndInclusive();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) o0).longValue();
                    i0 = Long.compare(arg1, l0);
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    oA0 = ((api.z7.Range) arg2).getEndInclusive();
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) oA0).longValue();
                case 7:
                    return arg1;
                case 8:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Cannot coerce value to an empty range: ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append$2(arg2);
                    iA2 = 46;
                    ((api.java.lang.StringBuilder) oA1).append$3(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** m(Ljava/lang/Comparable;Lz7/d;)Ljava/lang/Comparable; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "range";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.z7.Ranges$d) arg2).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.z7.Range) arg2).getStart();
                    i0 = ((api.z7.Ranges$d) arg2).a(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.z7.Range) arg2).getStart();
                    i0 = ((api.z7.Ranges$d) arg2).a(o0, arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.z7.Range) arg2).getStart();
                    block = 7; continue;
                case 4:
                    o0 = ((api.z7.Range) arg2).getEndInclusive();
                    i0 = ((api.z7.Ranges$d) arg2).a(o0, arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.z7.Range) arg2).getEndInclusive();
                    i0 = ((api.z7.Ranges$d) arg2).a(arg1, o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.z7.Range) arg2).getEndInclusive();
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot coerce value to an empty range: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(II)Lz7/f; */
    public static Object n(int arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        o0 = api.z7.Progressions$f.k;
        i1 = -1;
        oA0 = ((api.z7.Progressions$a$f$a) o0).a(arg1, arg2, i1);
        return oA0;
    }

    /** o(Lz7/e;I)Z */
    public static int o(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0;
        long l0 = 0L;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        l0 = (long) arg2;
        oA1 = api.java.lang.Long.valueOf(l0);
        iA0 = ((api.z7.Range) arg1).contains(oA1);
        return iA0;
    }

    /** p(Lz7/i;J)Lz7/i; */
    public static Object p(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i2 = 1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o3 = api.java.lang.Long.valueOf(arg2);
                    api.z7.Ranges$m.a(i2, o3);
                    o4 = api.z7.Progressions$i.k;
                    l5 = ((api.z7.Progressions$i) arg1).getFirst();
                    l7 = ((api.z7.Progressions$i) arg1).getLast();
                    l2 = ((api.z7.Progressions$i) arg1).getStep();
                    iA0 = Long.compare(l2, l0);
                    if (iA0 <= 0) { block = 5; continue; }
                case 4:
                    l9 = arg2;
                    block = 6; continue;
                case 5:
                    arg2 = -arg2;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.z7.Progressions$a$i$a) o4).a(l5, l7, l9);
                    return arg1;
            }
        }
    }

    /** q(II)Lz7/h; */
    public static Object q(int arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg2 > i0) { block = 2; continue; }
                case 1:
                    oA0 = api.z7.PrimitiveRanges$h.l;
                    oA0 = ((api.z7.PrimitiveRanges$a$h$a) oA0).a();
                    return oA0;
                case 2:
                    o0 = api.z7.PrimitiveRanges$h.$allocate();
                    arg2 = arg2 + -1;
                    ((api.z7.PrimitiveRanges$h) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** r(JJ)Lz7/k; */
    public static Object r(long arg1, long arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -9223372036854775808L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    oA0 = api.z7.PrimitiveRanges$k.l;
                    oA0 = ((api.z7.PrimitiveRanges$a$k$a) oA0).a();
                    return oA0;
                case 2:
                    o0 = api.z7.PrimitiveRanges$k.$allocate();
                    l1 = 1L;
                    arg2 = arg2 - l1;
                    ((api.z7.PrimitiveRanges$k) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }
}
