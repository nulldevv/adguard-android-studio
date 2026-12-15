package lowered.kotlinx.datetime;

/** DateTimeUnit.kt (kotlinx.datetime.DateTimeUnit$MonthBased) */
public final class DateTimeUnit$MonthBased {
    /** Lkotlinx/datetime/DateTimeUnit$MonthBased$Companion; */
    public static Object Companion;
    public int months;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.DateTimeUnit$MonthBased$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.DateTimeUnit$MonthBased$Companion) o0).$init(o1);
        api.kotlinx.datetime.DateTimeUnit$MonthBased.Companion = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.kotlinx.datetime.DateTimeUnit$DateBased) self).$init(o0);
                    ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months = arg1;
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unit duration must be positive, but was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " months.";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == other) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.kotlinx.datetime.DateTimeUnit$MonthBased ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.DateTimeUnit$MonthBased.class);
                    iA1 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) other).months;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** getMonths()I */
    public static int getMonths(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months;
        i1 = 0x20000;
        i0 = i0 ^ i1;
        return i0;
    }

    /** times(I)Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object times(Object self, int scalar) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.DateTimeUnit$MonthBased.$allocate();
        i1 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months;
        scalar = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(i1, scalar);
        ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o0).$init(scalar);
        return o0;
    }

    /** times(I)Lkotlinx/datetime/DateTimeUnit; */
    public static Object times$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).times(arg1);
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) self).months;
                    i1 = i0 % 1200;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = i0 / 1200;
                    o1 = "CENTURY";
                    o0 = ((api.kotlinx.datetime.DateTimeUnit) self).formatToString(i0, o1);
                    block = 7; continue;
                case 2:
                    i1 = i0 % 12;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i0 = i0 / 12;
                    o1 = "YEAR";
                    o0 = ((api.kotlinx.datetime.DateTimeUnit) self).formatToString(i0, o1);
                    block = 7; continue;
                case 4:
                    i1 = i0 % 3;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i0 = i0 / 3;
                    o1 = "QUARTER";
                    o0 = ((api.kotlinx.datetime.DateTimeUnit) self).formatToString(i0, o1);
                    block = 7; continue;
                case 6:
                    o1 = "MONTH";
                    o0 = ((api.kotlinx.datetime.DateTimeUnit) self).formatToString(i0, o1);
                case 7:
                    return o0;
            }
        }
    }
}
