package lowered.kotlinx.datetime;

/** LocalDateTime.kt (kotlinx.datetime.LocalDateTime) */
public final class LocalDateTime {
    /** Lkotlinx/datetime/LocalDateTime$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/LocalDateTime; */
    public static Object MAX;
    /** Lkotlinx/datetime/LocalDateTime; */
    public static Object MIN;
    /** Ljava/time/LocalDateTime; */
    public Object value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.LocalDateTime$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.LocalDateTime$Companion) o0).$init(o1);
        api.kotlinx.datetime.LocalDateTime.Companion = o0;
        o0 = api.kotlinx.datetime.LocalDateTime.$allocate();
        o1 = api.java.time.LocalDateTime.MIN;
        o2 = "MIN";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalDateTime) o0).$init(o1);
        api.kotlinx.datetime.LocalDateTime.MIN = o0;
        o0 = api.kotlinx.datetime.LocalDateTime.$allocate();
        o1 = api.java.time.LocalDateTime.MAX;
        o2 = "MAX";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalDateTime) o0).$init(o1);
        api.kotlinx.datetime.LocalDateTime.MAX = o0;
        return;
    }

    /** <init>(IIIIIII)V */
    public static void initialize(Object self, int year, int monthNumber, int dayOfMonth, int hour, int minute, int second, int nanosecond) throws Throwable {
        Object oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = api.java.time.LocalDateTime.of(year, monthNumber, dayOfMonth, hour, minute, second, nanosecond);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(oA1);
                    ((api.kotlinx.datetime.LocalDateTime) self).$init(oA1);
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init$2(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** <init>(IIIIIIIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 32;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i8 = i1;
                    block = 3; continue;
                case 2:
                    i8 = arg6;
                case 3:
                    i0 = arg8 & 64;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i9 = i1;
                    block = 6; continue;
                case 5:
                    i9 = arg7;
                case 6:
                    o2 = self;
                    i3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    ((api.kotlinx.datetime.LocalDateTime) o2).$init(i3, i4, i5, i6, i7, i8, i9);
                    return;
            }
        }
    }

    /** <init>(ILjava/time/Month;IIIII)V */
    public static void initialize$3(Object self, int year, Object month, int dayOfMonth, int hour, int minute, int second, int nanosecond) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "month";
        o1 = month;
        api.kotlin.jvm.internal.Intrinsics.f(month, o0);
        i3 = api.kotlinx.datetime.MonthKt.getNumber(month);
        o1 = self;
        i2 = year;
        i4 = dayOfMonth;
        i5 = hour;
        i6 = minute;
        i7 = second;
        i8 = nanosecond;
        ((api.kotlinx.datetime.LocalDateTime) o1).$init(i2, i3, i4, i5, i6, i7, i8);
        return;
    }

    /** <init>(ILjava/time/Month;IIIIIILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 32;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i8 = i1;
                    block = 3; continue;
                case 2:
                    i8 = arg6;
                case 3:
                    i0 = arg8 & 64;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i9 = i1;
                    block = 6; continue;
                case 5:
                    i9 = arg7;
                case 6:
                    o2 = self;
                    i3 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    ((api.kotlinx.datetime.LocalDateTime) o2).$init(i3, o4, i5, i6, i7, i8, i9);
                    return;
            }
        }
    }

    /** <init>(Ljava/time/LocalDateTime;)V */
    public static void initialize$5(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.LocalDateTime) self).value = value;
        return;
    }

    /** <init>(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalTime;)V */
    public static void initialize$6(Object self, Object date, Object time) throws Throwable {
        Object o0 = null;
        o0 = "date";
        api.kotlin.jvm.internal.Intrinsics.f(date, o0);
        o0 = "time";
        api.kotlin.jvm.internal.Intrinsics.f(time, o0);
        date = ((api.kotlinx.datetime.LocalDate) date).getValue();
        time = ((api.kotlinx.datetime.LocalTime) time).getValue();
        date = api.java.time.LocalDateTime.of(date, time);
        time = "of(...)";
        api.kotlin.jvm.internal.Intrinsics.e(date, time);
        ((api.kotlinx.datetime.LocalDateTime) self).$init(date);
        return;
    }

    /** access$getMAX$cp()Lkotlinx/datetime/LocalDateTime; */
    public static Object access$getMAX$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDateTime.MAX;
        return o0;
    }

    /** access$getMIN$cp()Lkotlinx/datetime/LocalDateTime; */
    public static Object access$getMIN$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDateTime.MIN;
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.LocalDateTime.class);
        iA1 = ((api.kotlinx.datetime.LocalDateTime) self).compareTo(arg1);
        return iA1;
    }

    /** compareTo(Lkotlinx/datetime/LocalDateTime;)I */
    public static int compareTo2(Object self, Object other) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        other = ((api.kotlinx.datetime.LocalDateTime) other).value;
        iA1 = ((api.java.time.LocalDateTime) o0).compareTo(other);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == other) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.kotlinx.datetime.LocalDateTime ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.LocalDateTime.class);
                    other = ((api.kotlinx.datetime.LocalDateTime) other).value;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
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

    /** getDate()Lkotlinx/datetime/LocalDate; */
    public static Object getDate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlinx.datetime.LocalDate.$allocate();
        o1 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        o1 = ((api.java.time.LocalDateTime) o1).toLocalDate();
        o2 = "toLocalDate(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalDate) o0).$init(o1);
        return o0;
    }

    /** getDayOfMonth()I */
    public static int getDayOfMonth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getDayOfMonth();
        return i0;
    }

    /** getDayOfWeek()Ljava/time/DayOfWeek; */
    public static Object getDayOfWeek(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        o0 = ((api.java.time.LocalDateTime) o0).getDayOfWeek();
        o1 = "getDayOfWeek(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getDayOfYear()I */
    public static int getDayOfYear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getDayOfYear();
        return i0;
    }

    /** getHour()I */
    public static int getHour(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getHour();
        return i0;
    }

    /** getMinute()I */
    public static int getMinute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getMinute();
        return i0;
    }

    /** getMonth()Ljava/time/Month; */
    public static Object getMonth(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        o0 = ((api.java.time.LocalDateTime) o0).getMonth();
        o1 = "getMonth(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getMonthNumber()I */
    public static int getMonthNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getMonthValue();
        return i0;
    }

    /** getNanosecond()I */
    public static int getNanosecond(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getNano();
        return i0;
    }

    /** getSecond()I */
    public static int getSecond(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getSecond();
        return i0;
    }

    /** getTime()Lkotlinx/datetime/LocalTime; */
    public static Object getTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlinx.datetime.LocalTime.$allocate();
        o1 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        o1 = ((api.java.time.LocalDateTime) o1).toLocalTime();
        o2 = "toLocalTime(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalTime) o0).$init(o1);
        return o0;
    }

    /** getValue$kotlinx_datetime()Ljava/time/LocalDateTime; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        return o0;
    }

    /** getYear()I */
    public static int getYear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).getYear();
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        i0 = ((api.java.time.LocalDateTime) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDateTime) self).value;
        o0 = ((api.java.time.LocalDateTime) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
