package lowered.kotlinx.datetime.format;

/** DateTimeComponents.kt (kotlinx.datetime.format.DateTimeComponentsContents) */
public final class DateTimeComponentsContents {
    /** Lkotlinx/datetime/format/IncompleteLocalDate; */
    public Object date;
    /** Lkotlinx/datetime/format/IncompleteUtcOffset; */
    public Object offset;
    /** Lkotlinx/datetime/format/IncompleteLocalTime; */
    public Object time;
    public String timeZoneId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) o0).$init(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Lkotlinx/datetime/format/IncompleteLocalDate;Lkotlinx/datetime/format/IncompleteLocalTime;Lkotlinx/datetime/format/IncompleteUtcOffset;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object date, Object time, Object offset, Object timeZoneId) throws Throwable {
        Object o0 = null;
        o0 = "date";
        api.kotlin.jvm.internal.Intrinsics.f(date, o0);
        o0 = "time";
        api.kotlin.jvm.internal.Intrinsics.f(time, o0);
        o0 = "offset";
        api.kotlin.jvm.internal.Intrinsics.f(offset, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date = date;
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time = time;
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset = offset;
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId = timeZoneId;
        return;
    }

    /** <init>(Lkotlinx/datetime/format/IncompleteLocalDate;Lkotlinx/datetime/format/IncompleteLocalTime;Lkotlinx/datetime/format/IncompleteUtcOffset;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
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
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 4; continue; }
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
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.kotlinx.datetime.format.IncompleteUtcOffset.$allocate();
                    i5 = 15;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg3;
                    ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).$init(o1, o2, o3, o4, i5, o6);
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    iA4 = 0;
                    arg4 = null;
                case 8:
                    ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** copy()Ljava/lang/Object; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).copy();
        return o0;
    }

    /** copy()Lkotlinx/datetime/format/DateTimeComponentsContents; */
    public static Object copy2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.kotlinx.datetime.format.DateTimeComponentsContents.$allocate();
        o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o1).copy();
        o2 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o2).copy();
        o3 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        o3 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o3).copy();
        o4 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId;
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) o0).$init(o1, o2, o3, o4);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.DateTimeComponentsContents ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.DateTimeComponentsContents.class);
                    o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) other).date;
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) other).time;
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) other).offset;
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    other = ((api.kotlinx.datetime.format.DateTimeComponentsContents) other).timeZoneId;
                    o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(other, o0);
                    if (iA1 == 0) { block = 6; continue; }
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

    /** getAmPm()Lkotlinx/datetime/format/AmPmMarker; */
    public static Object getAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getAmPm();
        return o0;
    }

    /** getDate()Lkotlinx/datetime/format/IncompleteLocalDate; */
    public static Object getDate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        return o0;
    }

    /** getDayOfMonth()Ljava/lang/Integer; */
    public static Object getDayOfMonth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getDayOfMonth();
        return o0;
    }

    /** getDayOfYear()Ljava/lang/Integer; */
    public static Object getDayOfYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getDayOfYear();
        return o0;
    }

    /** getFractionOfSecond()Lkotlinx/datetime/internal/DecimalFraction; */
    public static Object getFractionOfSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getFractionOfSecond();
        return o0;
    }

    /** getHour()Ljava/lang/Integer; */
    public static Object getHour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getHour();
        return o0;
    }

    /** getHourOfAmPm()Ljava/lang/Integer; */
    public static Object getHourOfAmPm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getHourOfAmPm();
        return o0;
    }

    /** getIsoDayOfWeek()Ljava/lang/Integer; */
    public static Object getIsoDayOfWeek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getIsoDayOfWeek();
        return o0;
    }

    /** getMinute()Ljava/lang/Integer; */
    public static Object getMinute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getMinute();
        return o0;
    }

    /** getMinutesOfHour()Ljava/lang/Integer; */
    public static Object getMinutesOfHour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).getMinutesOfHour();
        return o0;
    }

    /** getMonthNumber()Ljava/lang/Integer; */
    public static Object getMonthNumber(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getMonthNumber();
        return o0;
    }

    /** getNanosecond()Ljava/lang/Integer; */
    public static Object getNanosecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getNanosecond();
        return o0;
    }

    /** getOffset()Lkotlinx/datetime/format/IncompleteUtcOffset; */
    public static Object getOffset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        return o0;
    }

    /** getSecond()Ljava/lang/Integer; */
    public static Object getSecond(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).getSecond();
        return o0;
    }

    /** getSecondsOfMinute()Ljava/lang/Integer; */
    public static Object getSecondsOfMinute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).getSecondsOfMinute();
        return o0;
    }

    /** getTime()Lkotlinx/datetime/format/IncompleteLocalTime; */
    public static Object getTime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        return o0;
    }

    /** getTimeZoneId()Ljava/lang/String; */
    public static Object getTimeZoneId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId;
        return o0;
    }

    /** getTotalHoursAbs()Ljava/lang/Integer; */
    public static Object getTotalHoursAbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).getTotalHoursAbs();
        return o0;
    }

    /** getYear()Ljava/lang/Integer; */
    public static Object getYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).getYear();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
                    i0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).$hashCode();
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
                    i1 = ((api.kotlinx.datetime.format.IncompleteLocalTime) o1).$hashCode();
                    i0 = i0 ^ i1;
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
                    i1 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o1).$hashCode();
                    i0 = i0 ^ i1;
                    o1 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** isNegative()Ljava/lang/Boolean; */
    public static Object isNegative(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        o0 = ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).isNegative();
        return o0;
    }

    /** setAmPm(Lkotlinx/datetime/format/AmPmMarker;)V */
    public static void setAmPm(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setAmPm(arg1);
        return;
    }

    /** setDayOfMonth(Ljava/lang/Integer;)V */
    public static void setDayOfMonth(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setDayOfMonth(arg1);
        return;
    }

    /** setDayOfYear(Ljava/lang/Integer;)V */
    public static void setDayOfYear(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setDayOfYear(arg1);
        return;
    }

    /** setFractionOfSecond(Lkotlinx/datetime/internal/DecimalFraction;)V */
    public static void setFractionOfSecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setFractionOfSecond(arg1);
        return;
    }

    /** setHour(Ljava/lang/Integer;)V */
    public static void setHour(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setHour(arg1);
        return;
    }

    /** setHourOfAmPm(Ljava/lang/Integer;)V */
    public static void setHourOfAmPm(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setHourOfAmPm(arg1);
        return;
    }

    /** setIsoDayOfWeek(Ljava/lang/Integer;)V */
    public static void setIsoDayOfWeek(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setIsoDayOfWeek(arg1);
        return;
    }

    /** setMinute(Ljava/lang/Integer;)V */
    public static void setMinute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setMinute(arg1);
        return;
    }

    /** setMinutesOfHour(Ljava/lang/Integer;)V */
    public static void setMinutesOfHour(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).setMinutesOfHour(arg1);
        return;
    }

    /** setMonthNumber(Ljava/lang/Integer;)V */
    public static void setMonthNumber(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setMonthNumber(arg1);
        return;
    }

    /** setNanosecond(Ljava/lang/Integer;)V */
    public static void setNanosecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setNanosecond(arg1);
        return;
    }

    /** setNegative(Ljava/lang/Boolean;)V */
    public static void setIsNegative(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).setIsNegative(arg1);
        return;
    }

    /** setSecond(Ljava/lang/Integer;)V */
    public static void setSecond(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).time;
        ((api.kotlinx.datetime.format.IncompleteLocalTime) o0).setSecond(arg1);
        return;
    }

    /** setSecondsOfMinute(Ljava/lang/Integer;)V */
    public static void setSecondsOfMinute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).setSecondsOfMinute(arg1);
        return;
    }

    /** setTimeZoneId(Ljava/lang/String;)V */
    public static void setTimeZoneId(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).timeZoneId = arg1;
        return;
    }

    /** setTotalHoursAbs(Ljava/lang/Integer;)V */
    public static void setTotalHoursAbs(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).offset;
        ((api.kotlinx.datetime.format.IncompleteUtcOffset) o0).setTotalHoursAbs(arg1);
        return;
    }

    /** setYear(Ljava/lang/Integer;)V */
    public static void setYear(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.DateTimeComponentsContents) self).date;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).setYear(arg1);
        return;
    }
}
