package lowered.kotlinx.datetime.format;

/** LocalDateTimeFormat.kt (kotlinx.datetime.format.IncompleteLocalDateTime) */
public final class IncompleteLocalDateTime {
    /** Lkotlinx/datetime/format/IncompleteLocalDate; */
    public Object date;
    /** Lkotlinx/datetime/format/IncompleteLocalTime; */
    public Object time;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Lkotlinx/datetime/format/IncompleteLocalDate;Lkotlinx/datetime/format/IncompleteLocalTime;)V */
    public static void initialize$2(Object self, Object date, Object time) throws Throwable {
        Object o0 = null;
        o0 = "date";
        api.kotlin.jvm.internal.Intrinsics.f(date, o0);
        o0 = "time";
        api.kotlin.jvm.internal.Intrinsics.f(time, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date = date;
        ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time = time;
        return;
    }

    /** <init>(Lkotlinx/datetime/format/IncompleteLocalDate;Lkotlinx/datetime/format/IncompleteLocalTime;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlinx.datetime.format.IncompleteLocalDate.$allocate();
                    i6 = 31;
                    i7 = 0;
                    o7 = null;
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
                    o0 = arg1;
                    ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).$init(o1, o2, o3, o4, o5, i6, o7);
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.kotlinx.datetime.format.IncompleteLocalTime.$allocate();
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
                    o0 = arg2;
                    ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
                case 4:
                    ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** copy()Ljava/lang/Object; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).copy();
        return o0;
    }

    /** copy()Lkotlinx/datetime/format/IncompleteLocalDateTime; */
    public static Object copy2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlinx.datetime.format.IncompleteLocalDateTime.$allocate();
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o1).copy();
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o2).copy();
        ((api.kotlinx.datetime.format.IncompleteLocalDateTime) o0).$init(o1, o2);
        return o0;
    }

    /** getAmPm()Lkotlinx/datetime/format/AmPmMarker; */
    public static Object getAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getAmPm();
        return o0;
    }

    /** getDate()Lkotlinx/datetime/format/IncompleteLocalDate; */
    public static Object getDate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        return o0;
    }

    /** getDayOfMonth()Ljava/lang/Integer; */
    public static Object getDayOfMonth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getDayOfMonth();
        return o0;
    }

    /** getDayOfYear()Ljava/lang/Integer; */
    public static Object getDayOfYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getDayOfYear();
        return o0;
    }

    /** getFractionOfSecond()Lkotlinx/datetime/internal/DecimalFraction; */
    public static Object getFractionOfSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getFractionOfSecond();
        return o0;
    }

    /** getHour()Ljava/lang/Integer; */
    public static Object getHour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getHour();
        return o0;
    }

    /** getHourOfAmPm()Ljava/lang/Integer; */
    public static Object getHourOfAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getHourOfAmPm();
        return o0;
    }

    /** getIsoDayOfWeek()Ljava/lang/Integer; */
    public static Object getIsoDayOfWeek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getIsoDayOfWeek();
        return o0;
    }

    /** getMinute()Ljava/lang/Integer; */
    public static Object getMinute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getMinute();
        return o0;
    }

    /** getMonthNumber()Ljava/lang/Integer; */
    public static Object getMonthNumber(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getMonthNumber();
        return o0;
    }

    /** getNanosecond()Ljava/lang/Integer; */
    public static Object getNanosecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getNanosecond();
        return o0;
    }

    /** getSecond()Ljava/lang/Integer; */
    public static Object getSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getSecond();
        return o0;
    }

    /** getTime()Lkotlinx/datetime/format/IncompleteLocalTime; */
    public static Object getTime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        return o0;
    }

    /** getYear()Ljava/lang/Integer; */
    public static Object getYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getYear();
        return o0;
    }

    /** populateFrom(Lkotlinx/datetime/LocalDateTime;)V */
    public static void populateFrom(Object self, Object dateTime) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dateTime";
        api.kotlin.jvm.internal.Intrinsics.f(dateTime, o0);
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o1 = ((api.kotlinx.datetime.LocalDateTime) dateTime).getDate();
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).populateFrom(o1);
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        dateTime = ((api.kotlinx.datetime.LocalDateTime) dateTime).getTime();
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).populateFrom(dateTime);
        return;
    }

    /** setAmPm(Lkotlinx/datetime/format/AmPmMarker;)V */
    public static void setAmPm(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setAmPm(arg1);
        return;
    }

    /** setDayOfMonth(Ljava/lang/Integer;)V */
    public static void setDayOfMonth(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setDayOfMonth(arg1);
        return;
    }

    /** setDayOfYear(Ljava/lang/Integer;)V */
    public static void setDayOfYear(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setDayOfYear(arg1);
        return;
    }

    /** setFractionOfSecond(Lkotlinx/datetime/internal/DecimalFraction;)V */
    public static void setFractionOfSecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setFractionOfSecond(arg1);
        return;
    }

    /** setHour(Ljava/lang/Integer;)V */
    public static void setHour(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setHour(arg1);
        return;
    }

    /** setHourOfAmPm(Ljava/lang/Integer;)V */
    public static void setHourOfAmPm(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setHourOfAmPm(arg1);
        return;
    }

    /** setIsoDayOfWeek(Ljava/lang/Integer;)V */
    public static void setIsoDayOfWeek(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setIsoDayOfWeek(arg1);
        return;
    }

    /** setMinute(Ljava/lang/Integer;)V */
    public static void setMinute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setMinute(arg1);
        return;
    }

    /** setMonthNumber(Ljava/lang/Integer;)V */
    public static void setMonthNumber(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setMonthNumber(arg1);
        return;
    }

    /** setNanosecond(Ljava/lang/Integer;)V */
    public static void setNanosecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setNanosecond(arg1);
        return;
    }

    /** setSecond(Ljava/lang/Integer;)V */
    public static void setSecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setSecond(arg1);
        return;
    }

    /** setYear(Ljava/lang/Integer;)V */
    public static void setYear(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setYear(arg1);
        return;
    }

    /** toLocalDateTime()Lkotlinx/datetime/LocalDateTime; */
    public static Object toLocalDateTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlinx.datetime.LocalDateTime.$allocate();
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).date;
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o1).toLocalDate();
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalDateTime) self).time;
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o2).toLocalTime();
        ((api.kotlinx.datetime.LocalDateTime) o0).$init(o1, o2);
        return o0;
    }
}
