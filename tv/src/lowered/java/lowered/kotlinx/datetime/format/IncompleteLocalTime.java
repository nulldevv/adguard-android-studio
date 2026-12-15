package lowered.kotlinx.datetime.format;

/** LocalTimeFormat.kt (kotlinx.datetime.format.IncompleteLocalTime) */
public final class IncompleteLocalTime {
    /** Lkotlinx/datetime/format/AmPmMarker; */
    public Object amPm;
    /** Ljava/lang/Integer; */
    public Object hour;
    /** Ljava/lang/Integer; */
    public Object hourOfAmPm;
    /** Ljava/lang/Integer; */
    public Object minute;
    /** Ljava/lang/Integer; */
    public Object nanosecond;
    /** Ljava/lang/Integer; */
    public Object second;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/format/AmPmMarker;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V */
    public static void initialize$2(Object self, Object hour, Object hourOfAmPm, Object amPm, Object minute, Object second, Object nanosecond) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hour = hour;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hourOfAmPm = hourOfAmPm;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).amPm = amPm;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).minute = minute;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).second = second;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).nanosecond = nanosecond;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/format/AmPmMarker;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA7 = null;
        int i0 = 0, iA1 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg8 = o0;
                    block = 3; continue;
                case 2:
                    arg8 = arg1;
                case 3:
                    iA1 = arg7 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    iA1 = arg7 & 4;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    o2 = o0;
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    iA1 = arg7 & 8;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o3 = o0;
                    block = 12; continue;
                case 11:
                    o3 = arg4;
                case 12:
                    iA1 = arg7 & 16;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    o4 = o0;
                    block = 15; continue;
                case 14:
                    o4 = arg5;
                case 15:
                    iA1 = arg7 & 32;
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    oA7 = o0;
                    block = 18; continue;
                case 17:
                    oA7 = arg6;
                case 18:
                    arg1 = self;
                    arg2 = arg8;
                    arg3 = o1;
                    arg4 = o2;
                    arg5 = o3;
                    arg6 = o4;
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) arg1).$init(arg2, arg3, arg4, arg5, arg6, oA7);
                    return;
            }
        }
    }

    /** copy()Ljava/lang/Object; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).copy();
        return o0;
    }

    /** copy()Lkotlinx/datetime/format/IncompleteLocalTime; */
    public static Object copy2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o7 = api.kotlinx.datetime.format.IncompleteLocalTime.$allocate();
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHour();
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHourOfAmPm();
        o3 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getAmPm();
        o4 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getMinute();
        o5 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getSecond();
        o6 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getNanosecond();
        o0 = o7;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).$init(o1, o2, o3, o4, o5, o6);
        return o7;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.IncompleteLocalTime ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHour();
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.IncompleteLocalTime.class);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getHour();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHourOfAmPm();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getHourOfAmPm();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getAmPm();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getAmPm();
                    if (o0 != o1) { block = 8; continue; }
                case 4:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getMinute();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getMinute();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getSecond();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getSecond();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getNanosecond();
                    other = ((api.kotlinx.datetime.format.IncompleteLocalTime) other).getNanosecond();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    other = null;
                case 9:
                    return iA1;
            }
        }
    }

    /** getAmPm()Lkotlinx/datetime/format/AmPmMarker; */
    public static Object getAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).amPm;
        return o0;
    }

    /** getFractionOfSecond()Lkotlinx/datetime/internal/DecimalFraction; */
    public static Object getFractionOfSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.TimeFieldContainer$DefaultImpls.getFractionOfSecond(self);
        return o0;
    }

    /** getHour()Ljava/lang/Integer; */
    public static Object getHour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hour;
        return o0;
    }

    /** getHourOfAmPm()Ljava/lang/Integer; */
    public static Object getHourOfAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hourOfAmPm;
        return o0;
    }

    /** getMinute()Ljava/lang/Integer; */
    public static Object getMinute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).minute;
        return o0;
    }

    /** getNanosecond()Ljava/lang/Integer; */
    public static Object getNanosecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).nanosecond;
        return o0;
    }

    /** getSecond()Ljava/lang/Integer; */
    public static Object getSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).second;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHour();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHourOfAmPm();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i2 = i2 * 31;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getAmPm();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i2 = i2 * 31;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getMinute();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    i2 = i2 * 31;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getSecond();
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    block = 15; continue;
                case 14:
                    i2 = i1;
                case 15:
                    i2 = i2 * 31;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getNanosecond();
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    i1 = ((api.java.lang.Integer) o2).intValue();
                case 17:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** populateFrom(Lkotlinx/datetime/LocalTime;)V */
    public static void populateFrom(Object self, Object localTime) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "localTime";
                    api.kotlin.jvm.internal.Intrinsics.f(localTime, o0);
                    i0 = ((api.kotlinx.datetime.LocalTime) localTime).getHour();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setHour(o0);
                    i0 = ((api.kotlinx.datetime.LocalTime) localTime).getHour();
                    i0 = i0 + 11;
                    i1 = 12;
                    i0 = i0 % i1;
                    i0 = i0 + 1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setHourOfAmPm(o0);
                    i0 = ((api.kotlinx.datetime.LocalTime) localTime).getHour();
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.kotlinx.datetime.format.AmPmMarker.PM;
                    block = 3; continue;
                case 2:
                    o0 = api.kotlinx.datetime.format.AmPmMarker.AM;
                case 3:
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setAmPm(o0);
                    i0 = ((api.kotlinx.datetime.LocalTime) localTime).getMinute();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setMinute(o0);
                    i0 = ((api.kotlinx.datetime.LocalTime) localTime).getSecond();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setSecond(o0);
                    iA1 = ((api.kotlinx.datetime.LocalTime) localTime).getNanosecond();
                    localTime = api.java.lang.Integer.valueOf(iA1);
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) self).setNanosecond(localTime);
                    return;
            }
        }
    }

    /** setAmPm(Lkotlinx/datetime/format/AmPmMarker;)V */
    public static void setAmPm(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).amPm = arg1;
        return;
    }

    /** setFractionOfSecond(Lkotlinx/datetime/internal/DecimalFraction;)V */
    public static void setFractionOfSecond(Object self, Object arg1) throws Throwable {
        api.kotlinx.datetime.format.TimeFieldContainer$DefaultImpls.setFractionOfSecond(self, arg1);
        return;
    }

    /** setHour(Ljava/lang/Integer;)V */
    public static void setHour(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hour = arg1;
        return;
    }

    /** setHourOfAmPm(Ljava/lang/Integer;)V */
    public static void setHourOfAmPm(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).hourOfAmPm = arg1;
        return;
    }

    /** setMinute(Ljava/lang/Integer;)V */
    public static void setMinute(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).minute = arg1;
        return;
    }

    /** setNanosecond(Ljava/lang/Integer;)V */
    public static void setNanosecond(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).nanosecond = arg1;
        return;
    }

    /** setSecond(Ljava/lang/Integer;)V */
    public static void setSecond(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalTime) self).second = arg1;
        return;
    }

    /** toLocalTime()Lkotlinx/datetime/LocalTime; */
    public static Object toLocalTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHour();
                    i1 = 12;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 15; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHourOfAmPm();
                    i4 = 1;
                    if (o3 == null) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i5 = i0 + 11;
                    i5 = i5 % i1;
                    i5 = i5 + i4;
                    if (i5 != i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistent hour and hour-of-am-pm: hour is ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", but hour-of-am-pm is ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 5:
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getAmPm();
                    if (o3 == null) { block = 25; continue; }
                case 6:
                    o5 = api.kotlinx.datetime.format.AmPmMarker.PM;
                    if (o3 != o5) { block = 8; continue; }
                case 7:
                    i5 = i4;
                    block = 9; continue;
                case 8:
                    i5 = i2;
                case 9:
                    if (i0 < i1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i4 = i2;
                case 12:
                    if (i5 != i4) { block = 14; continue; }
                case 13:
                    block = 25; continue;
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistent hour and the AM/PM marker: hour is ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", but the AM/PM marker is ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 15:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHourOfAmPm();
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 23; continue; }
                case 16:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o4 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getAmPm();
                    if (o4 == null) { block = 23; continue; }
                case 17:
                    if (i0 != i1) { block = 19; continue; }
                case 18:
                    i0 = i2;
                case 19:
                    o3 = api.kotlinx.datetime.format.AmPmMarker.PM;
                    if (o4 != o3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i1 = i2;
                case 22:
                    i0 = i0 + i1;
                    o3 = api.java.lang.Integer.valueOf(i0);
                case 23:
                    if (o3 == null) { block = 31; continue; }
                case 24:
                    i0 = ((api.java.lang.Integer) o3).intValue();
                case 25:
                    o1 = api.kotlinx.datetime.LocalTime.$allocate();
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getMinute();
                    o4 = "minute";
                    o3 = api.kotlinx.datetime.format.LocalDateFormatKt.requireParsedField(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getSecond();
                    if (o4 == null) { block = 27; continue; }
                case 26:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    block = 28; continue;
                case 27:
                    i4 = i2;
                case 28:
                    o5 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getNanosecond();
                    if (o5 == null) { block = 30; continue; }
                case 29:
                    i2 = ((api.java.lang.Integer) o5).intValue();
                case 30:
                    ((api.kotlinx.datetime.LocalTime) o1).$init(i0, i3, i4, i2);
                    return o1;
                case 31:
                    o0 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o1 = "Incomplete time: missing hour";
                    ((api.kotlinx.datetime.DateTimeFormatException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getHour();
                    o2 = "??";
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = o2;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getMinute();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = o2;
                case 4:
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getSecond();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) self).getNanosecond();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.String.valueOf$2(i1);
                    i2 = ((api.java.lang.String) o1).length();
                    i2 = 9 - i2;
                    i3 = 48;
                    o1 = api.V7.o.m0(o1, i2, i3);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = "???";
                case 10:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
