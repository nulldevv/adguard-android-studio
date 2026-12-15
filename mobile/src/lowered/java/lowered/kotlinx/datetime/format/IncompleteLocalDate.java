package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.IncompleteLocalDate) */
public final class IncompleteLocalDate {
    /** Ljava/lang/Integer; */
    public Object dayOfMonth;
    /** Ljava/lang/Integer; */
    public Object dayOfYear;
    /** Ljava/lang/Integer; */
    public Object isoDayOfWeek;
    /** Ljava/lang/Integer; */
    public Object monthNumber;
    /** Ljava/lang/Integer; */
    public Object year;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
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
        o0 = self;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).$init(o1, o2, o3, o4, o5, i6, o7);
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V */
    public static void initialize$2(Object self, Object year, Object monthNumber, Object dayOfMonth, Object isoDayOfWeek, Object dayOfYear) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).year = year;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).monthNumber = monthNumber;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfMonth = dayOfMonth;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).isoDayOfWeek = isoDayOfWeek;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfYear = dayOfYear;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA6 = null;
        int i0 = 0, iA1 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg7 = o0;
                    block = 3; continue;
                case 2:
                    arg7 = arg1;
                case 3:
                    iA1 = arg6 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    iA1 = arg6 & 4;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    o2 = o0;
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    iA1 = arg6 & 8;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o3 = o0;
                    block = 12; continue;
                case 11:
                    o3 = arg4;
                case 12:
                    iA1 = arg6 & 16;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    oA6 = o0;
                    block = 15; continue;
                case 14:
                    oA6 = arg5;
                case 15:
                    arg1 = self;
                    arg2 = arg7;
                    arg3 = o1;
                    arg4 = o2;
                    arg5 = o3;
                    ((api.kotlinx.datetime.format.IncompleteLocalDate) arg1).$init(arg2, arg3, arg4, arg5, oA6);
                    return;
            }
        }
    }

    /** copy()Ljava/lang/Object; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).copy();
        return o0;
    }

    /** copy()Lkotlinx/datetime/format/IncompleteLocalDate; */
    public static Object copy2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.kotlinx.datetime.format.IncompleteLocalDate.$allocate();
        o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getYear();
        o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
        o3 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
        o4 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getIsoDayOfWeek();
        o5 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfYear();
        o0 = o6;
        ((api.kotlinx.datetime.format.IncompleteLocalDate) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.IncompleteLocalDate ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getYear();
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.IncompleteLocalDate.class);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) other).getYear();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) other).getMonthNumber();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) other).getDayOfMonth();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getIsoDayOfWeek();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) other).getIsoDayOfWeek();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfYear();
                    other = ((api.kotlinx.datetime.format.IncompleteLocalDate) other).getDayOfYear();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    other = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** getDayOfMonth()Ljava/lang/Integer; */
    public static Object getDayOfMonth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfMonth;
        return o0;
    }

    /** getDayOfYear()Ljava/lang/Integer; */
    public static Object getDayOfYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfYear;
        return o0;
    }

    /** getIsoDayOfWeek()Ljava/lang/Integer; */
    public static Object getIsoDayOfWeek(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).isoDayOfWeek;
        return o0;
    }

    /** getMonthNumber()Ljava/lang/Integer; */
    public static Object getMonthNumber(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).monthNumber;
        return o0;
    }

    /** getYear()Ljava/lang/Integer; */
    public static Object getYear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).year;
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
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getYear();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i2 = 0xe1781;
                    i0 = i0 * i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i2 = i2 * 29791;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i2 = i2 * 961;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getIsoDayOfWeek();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    i2 = i2 * 31;
                    i0 = i0 + i2;
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfYear();
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 14:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** populateFrom(Lkotlinx/datetime/LocalDate;)V */
    public static void populateFrom(Object self, Object date) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "date";
        api.kotlin.jvm.internal.Intrinsics.g(date, o0);
        i0 = ((api.kotlinx.datetime.LocalDate) date).getYear();
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).setYear(o0);
        i0 = ((api.kotlinx.datetime.LocalDate) date).getMonthNumber();
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).setMonthNumber(o0);
        i0 = ((api.kotlinx.datetime.LocalDate) date).getDayOfMonth();
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).setDayOfMonth(o0);
        o0 = ((api.kotlinx.datetime.LocalDate) date).getDayOfWeek();
        i0 = api.kotlinx.datetime.DayOfWeekKt.getIsoDayNumber(o0);
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).setIsoDayOfWeek(o0);
        iA1 = ((api.kotlinx.datetime.LocalDate) date).getDayOfYear();
        date = api.java.lang.Integer.valueOf(iA1);
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).setDayOfYear(date);
        return;
    }

    /** setDayOfMonth(Ljava/lang/Integer;)V */
    public static void setDayOfMonth(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfMonth = arg1;
        return;
    }

    /** setDayOfYear(Ljava/lang/Integer;)V */
    public static void setDayOfYear(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).dayOfYear = arg1;
        return;
    }

    /** setIsoDayOfWeek(Ljava/lang/Integer;)V */
    public static void setIsoDayOfWeek(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).isoDayOfWeek = arg1;
        return;
    }

    /** setMonthNumber(Ljava/lang/Integer;)V */
    public static void setMonthNumber(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).monthNumber = arg1;
        return;
    }

    /** setYear(Ljava/lang/Integer;)V */
    public static void setYear(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.format.IncompleteLocalDate) self).year = arg1;
        return;
    }

    /** toLocalDate()Lkotlinx/datetime/LocalDate; */
    public static Object toLocalDate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getYear();
                    o1 = "year";
                    o0 = api.kotlinx.datetime.format.LocalDateFormatKt.requireParsedField(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfYear();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.kotlinx.datetime.LocalDate.$allocate();
                    o2 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    o3 = "monthNumber";
                    o2 = api.kotlinx.datetime.format.LocalDateFormatKt.requireParsedField(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    o4 = "dayOfMonth";
                    o3 = api.kotlinx.datetime.format.LocalDateFormatKt.requireParsedField(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    ((api.kotlinx.datetime.LocalDate) o1).$init(i0, i2, i3);
                    block = 14; continue;
                case 2:
                    o2 = api.kotlinx.datetime.LocalDate.$allocate();
                    i3 = 1;
                    ((api.kotlinx.datetime.LocalDate) o2).$init(i0, i3, i3);
                    i4 = ((api.java.lang.Integer) o1).intValue();
                    i4 = i4 - i3;
                    o3 = api.kotlinx.datetime.DateTimeUnit.Companion;
                    o3 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o3).getDAY();
                    o2 = api.kotlinx.datetime.LocalDateJvmKt.plus(o2, i4, o3);
                    i3 = ((api.kotlinx.datetime.LocalDate) o2).getYear();
                    o4 = "Can not create a LocalDate from the given input: the day of year is ";
                    if (i3 != i0) { block = 19; continue; }
                case 3:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    o3 = ", but ";
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.kotlinx.datetime.LocalDate) o2).getMonthNumber();
                    o5 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    if (o5 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    if (i0 != i5) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    o1 = ", which is ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.kotlinx.datetime.LocalDate) o2).getMonth();
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    o1 = " was specified as the month number";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    if (o0 == null) { block = 13; continue; }
                case 9:
                    i0 = ((api.kotlinx.datetime.LocalDate) o2).getDayOfMonth();
                    o5 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    if (o5 == null) { block = 12; continue; }
                case 10:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    if (i0 != i5) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    o1 = ", which is the day ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    i1 = ((api.kotlinx.datetime.LocalDate) o2).getDayOfMonth();
                    ((api.java.lang.StringBuilder) o5).append(i1);
                    o1 = " of ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.kotlinx.datetime.LocalDate) o2).getMonth();
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    o1 = " was specified as the day of month";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o1 = o2;
                case 14:
                    o0 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getIsoDayOfWeek();
                    if (o0 == null) { block = 18; continue; }
                case 15:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.kotlinx.datetime.LocalDate) o1).getDayOfWeek();
                    i2 = api.kotlinx.datetime.DayOfWeekKt.getIsoDayNumber(o2);
                    if (i0 != i2) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o2 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Can not create a LocalDate from the given input: the day of week is ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o0 = api.kotlinx.datetime.DayOfWeekKt.DayOfWeek(i0);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = " but the date is ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o0 = ", which is a ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.kotlinx.datetime.LocalDate) o1).getDayOfWeek();
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o2).$init(o0);
                    throw (Throwable) o2;
                case 18:
                    return o1;
                case 19:
                    o2 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ", which is not a valid day of year for the year ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o2).$init(o0);
                    throw (Throwable) o2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getYear();
                    o2 = "??";
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = o2;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 45;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o3 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getMonthNumber();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = o2;
                case 4:
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getDayOfMonth();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " (day of week is ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlinx.datetime.format.IncompleteLocalDate) self).getIsoDayOfWeek();
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
