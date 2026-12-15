package lowered.kotlinx.datetime;

/** DateTimePeriod.kt (kotlinx.datetime.DateTimePeriod) */
public abstract class DateTimePeriod {
    /** Lkotlinx/datetime/DateTimePeriod$Companion; */
    public static Object Companion;

    /** getDays()I */
    public abstract int getDays();

    /** getTotalMonths$kotlinx_datetime()I */
    public abstract int getTotalMonths();

    /** getTotalNanoseconds$kotlinx_datetime()J */
    public abstract long getTotalNanoseconds();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.DateTimePeriod$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.DateTimePeriod$Companion) o0).$init(o1);
        api.kotlinx.datetime.DateTimePeriod.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DateTimePeriod) self).$init();
        return;
    }

    /** allNonpositive()Z */
    public static int allNonpositive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
                    if (i0 > 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
                    if (i0 > 0) { block = 6; continue; }
                case 2:
                    l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
                    i0 = i0 | i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.kotlinx.datetime.DateTimePeriod ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.DateTimePeriod.class);
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) other).getTotalMonths();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) other).getDays();
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
                    l5 = ((api.kotlinx.datetime.DateTimePeriod) other).getTotalNanoseconds();
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** getHours()I */
    public static int getHours(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
        l2 = 3600000000000L;
        l0 = l0 / l2;
        i0 = (int) l0;
        return i0;
    }

    /** getMinutes()I */
    public static int getMinutes(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
        l2 = 3600000000000L;
        l0 = l0 % l2;
        l2 = 60000000000L;
        l0 = l0 / l2;
        i0 = (int) l0;
        return i0;
    }

    /** getMonths()I */
    public static int getMonths(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
        i0 = i0 % 12;
        return i0;
    }

    /** getNanoseconds()I */
    public static int getNanoseconds(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
        i2 = 0x3b9aca00;
        l2 = (long) i2;
        l0 = l0 % l2;
        i0 = (int) l0;
        return i0;
    }

    /** getSeconds()I */
    public static int getSeconds(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
        l2 = 60000000000L;
        l0 = l0 % l2;
        i2 = 0x3b9aca00;
        l2 = (long) i2;
        l0 = l0 / l2;
        i0 = (int) l0;
        return i0;
    }

    /** getYears()I */
    public static int getYears(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
        i0 = i0 / 12;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        i0 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalMonths();
        i0 = i0 * 31;
        i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.kotlinx.datetime.DateTimePeriod) self).getTotalNanoseconds();
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).allNonpositive();
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 45;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i1 = -1;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i3 = 80;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getYears();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getYears();
                    i3 = i3 * i1;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    i3 = 89;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                case 5:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getMonths();
                    i4 = 77;
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getMonths();
                    i3 = i3 * i1;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    ((api.java.lang.StringBuilder) o0).append$2(i4);
                case 7:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getDays();
                    i3 = i3 * i1;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    i3 = 68;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                case 9:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getHours();
                    o5 = "";
                    o6 = "T";
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getHours();
                    i3 = i3 * i1;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    i3 = 72;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o6 = o5;
                case 11:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getMinutes();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getMinutes();
                    i3 = i3 * i1;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    ((api.java.lang.StringBuilder) o0).append$2(i4);
                    block = 14; continue;
                case 13:
                    o5 = o6;
                case 14:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getSeconds();
                    i4 = ((api.kotlinx.datetime.DateTimePeriod) self).getNanoseconds();
                    i3 = i3 | i4;
                    if (i3 == 0) { block = 23; continue; }
                case 15:
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getSeconds();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getSeconds();
                    i3 = i3 * i1;
                    o1 = api.java.lang.Integer.valueOf(i3);
                    block = 20; continue;
                case 17:
                    i3 = ((api.kotlinx.datetime.DateTimePeriod) self).getNanoseconds();
                    i3 = i3 * i1;
                    if (i3 >= 0) { block = 19; continue; }
                case 18:
                    o1 = "-0";
                    block = 20; continue;
                case 19:
                    o1 = "0";
                case 20:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getNanoseconds();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    i1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) self).getNanoseconds();
                    i1 = api.java.lang.Math.abs(i1);
                    o1 = api.java.lang.String.valueOf$2(i1);
                    i3 = 9;
                    i4 = 48;
                    o1 = api.V7.o.m0(o1, i3, i4);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 22:
                    i1 = 83;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                case 23:
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    if (i1 != i2) { block = 25; continue; }
                case 24:
                    o1 = "0D";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 25:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
