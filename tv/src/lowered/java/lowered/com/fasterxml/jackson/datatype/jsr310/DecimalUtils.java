package lowered.com.fasterxml.jackson.datatype.jsr310;

/** com.fasterxml.jackson.datatype.jsr310.DecimalUtils */
public final class DecimalUtils {
    /** Ljava/math/BigDecimal; */
    public static Object ONE_BILLION;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.java.math.BigDecimal.$allocate();
        l1 = 1000000000L;
        ((api.java.math.BigDecimal) o0).$init(l1);
        api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.ONE_BILLION = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** extractNanosecondDecimal(Ljava/math/BigDecimal;J)I */
    public static int extractNanosecondDecimal(Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0;
        o0 = api.java.math.BigDecimal.$allocate();
        ((api.java.math.BigDecimal) o0).$init(arg2);
        arg1 = ((api.java.math.BigDecimal) arg1).subtract(o0);
        oA1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.ONE_BILLION;
        arg1 = ((api.java.math.BigDecimal) arg1).multiply(oA1);
        iA0 = ((api.java.math.BigDecimal) arg1).intValue();
        return iA0;
    }

    /** extractSecondsAndNanos(Ljava/math/BigDecimal;Ljava/util/function/BiFunction;)Ljava/lang/Object; */
    public static Object extractSecondsAndNanos(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    o1 = ((api.java.math.BigDecimal) arg1).scaleByPowerOfTen(i0);
                    i2 = ((api.java.math.BigDecimal) o1).precision();
                    i3 = ((api.java.math.BigDecimal) o1).scale();
                    i2 = i2 - i3;
                    i3 = 0;
                    o3 = null;
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    l0 = (long) i3;
                    block = 8; continue;
                case 2:
                    i2 = ((api.java.math.BigDecimal) arg1).scale();
                    i4 = -63;
                    if (i2 >= i4) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    l2 = ((api.java.math.BigDecimal) arg1).longValue();
                    arg1 = api.java.math.BigDecimal.$allocate();
                    ((api.java.math.BigDecimal) arg1).$init(l2);
                    arg1 = ((api.java.math.BigDecimal) arg1).scaleByPowerOfTen(i0);
                    arg1 = ((api.java.math.BigDecimal) o1).subtract(arg1);
                    iA0 = ((api.java.math.BigDecimal) arg1).intValue();
                    l0 = 0L;
                    i0 = Long.compare(l2, l0);
                    if (i0 >= 0) { block = 7; continue; }
                case 5:
                    o0 = api.java.time.Instant.MIN;
                    l0 = ((api.java.time.Instant) o0).getEpochSecond();
                    i0 = Long.compare(l2, l0);
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    iA0 = api.java.lang.Math.abs(iA0);
                case 7:
                    l0 = l2;
                    i3 = iA0;
                case 8:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o0 = api.java.lang.Integer.valueOf(i3);
                    arg1 = ((api.java.util.function.BiFunction) arg2).apply(arg1, o0);
                    return arg1;
            }
        }
    }

    /** toBigDecimal(JI)Ljava/math/BigDecimal; */
    public static Object toBigDecimal(long arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = (long) arg2;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg2 = Long.compare(arg1, l2);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA0 = api.java.math.BigDecimal.ZERO;
                    iA1 = 1;
                    oA0 = ((api.java.math.BigDecimal) oA0).setScale(iA1);
                    return oA0;
                case 3:
                    oA0 = api.java.math.BigDecimal.valueOf(arg1);
                    iA1 = 9;
                    oA0 = ((api.java.math.BigDecimal) oA0).setScale(iA1);
                    return oA0;
                case 4:
                    o0 = api.java.math.BigDecimal.$allocate();
                    oA0 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.toDecimal(arg1, arg2);
                    ((api.java.math.BigDecimal) o0).$init$2(oA0);
                    return o0;
            }
        }
    }

    /** toDecimal(JI)Ljava/lang/String; */
    public static Object toDecimal(long arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 20;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    i1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    l1 = (long) arg2;
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    iA0 = Long.compare(arg1, l3);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    oA0 = "0.0";
                    return oA0;
                case 3:
                    oA0 = "000000000";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    block = 8; continue;
                case 4:
                    oA0 = api.java.lang.StringBuilder.$allocate();
                    iA1 = 9;
                    ((api.java.lang.StringBuilder) oA0).$init(iA1);
                    ((api.java.lang.StringBuilder) oA0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA0).length();
                    iA1 = iA1 - arg2;
                case 5:
                    if (iA1 <= 0) { block = 7; continue; }
                case 6:
                    iA1 = iA1 + -1;
                    arg2 = 48;
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    block = 5; continue;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$3(oA0);
                case 8:
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
            }
        }
    }
}
