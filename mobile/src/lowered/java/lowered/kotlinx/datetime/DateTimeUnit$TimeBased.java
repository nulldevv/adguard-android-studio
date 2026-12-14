package lowered.kotlinx.datetime;

/** kotlinx.datetime.DateTimeUnit$TimeBased */
public final class DateTimeUnit$TimeBased {
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased$Companion; */
    public static Object Companion;
    public long nanoseconds;
    public String unitName;
    public long unitScale;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.DateTimeUnit$TimeBased$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.DateTimeUnit$TimeBased$Companion) o0).$init(o1);
        api.kotlinx.datetime.DateTimeUnit$TimeBased.Companion = o0;
        return;
    }

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.kotlinx.datetime.DateTimeUnit) self).$init(o0);
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds = arg1;
                    l0 = 0L;
                    i2 = Long.compare(arg1, l0);
                    if (i2 <= 0) { block = 13; continue; }
                case 1:
                    l2 = 3600000000000L;
                    l4 = arg1 % l2;
                    i4 = Long.compare(l4, l0);
                    if (i4 != 0) { block = 3; continue; }
                case 2:
                    o0 = "HOUR";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    arg1 = arg1 / l2;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                    block = 12; continue;
                case 3:
                    l2 = 60000000000L;
                    l4 = arg1 % l2;
                    i4 = Long.compare(l4, l0);
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    o0 = "MINUTE";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    arg1 = arg1 / l2;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                    block = 12; continue;
                case 5:
                    i2 = 0x3b9aca00;
                    l2 = (long) i2;
                    l4 = arg1 % l2;
                    i4 = Long.compare(l4, l0);
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    o0 = "SECOND";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    arg1 = arg1 / l2;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                    block = 12; continue;
                case 7:
                    i2 = 0xf4240;
                    l2 = (long) i2;
                    l4 = arg1 % l2;
                    i4 = Long.compare(l4, l0);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    o0 = "MILLISECOND";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    arg1 = arg1 / l2;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                    block = 12; continue;
                case 9:
                    i2 = 1000;
                    l2 = (long) i2;
                    l4 = arg1 % l2;
                    i0 = Long.compare(l4, l0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = "MICROSECOND";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    arg1 = arg1 / l2;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                    block = 12; continue;
                case 11:
                    o0 = "NANOSECOND";
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName = o0;
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale = arg1;
                case 12:
                    return;
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unit duration must be positive, but was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " ns.";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == arg1) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.kotlinx.datetime.DateTimeUnit$TimeBased ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    l0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds;
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.DateTimeUnit$TimeBased.class);
                    l2 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) arg1).nanoseconds;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** getDuration-UwyO8pc()J */
    public static long getDuration$u002dUwyO8pc(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        o0 = api.O8.b.e;
        l0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds;
        o2 = api.O8.e.NANOSECONDS;
        l0 = api.O8.d.q(l0, o2);
        return l0;
    }

    /** getNanoseconds()J */
    public static long getNanoseconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds;
        i2 = (int) l0;
        i3 = 32;
        l0 = l0 >> i3;
        i0 = (int) l0;
        i0 = i0 ^ i2;
        return i0;
    }

    /** times(I)Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object times(Object self, int arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L, l3 = 0L;
        o0 = api.kotlinx.datetime.DateTimeUnit$TimeBased.$allocate();
        l1 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).nanoseconds;
        l3 = (long) arg1;
        l1 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(l1, l3);
        ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).$init(l1);
        return o0;
    }

    /** times(I)Lkotlinx/datetime/DateTimeUnit; */
    public static Object times$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).times(arg1);
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitScale;
        o2 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) self).unitName;
        o0 = ((api.kotlinx.datetime.DateTimeUnit) self).formatToString(l0, o2);
        return o0;
    }
}
