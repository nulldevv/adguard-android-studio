package lowered.kotlinx.datetime;

/** kotlinx.datetime.LocalDateKt */
public final class LocalDateKt {

    /** atTime(Lkotlinx/datetime/LocalDate;IIII)Lkotlinx/datetime/LocalDateTime; */
    public static Object atTime(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlinx.datetime.LocalDateTime.$allocate();
        i2 = ((api.kotlinx.datetime.LocalDate) arg1).getYear();
        i3 = ((api.kotlinx.datetime.LocalDate) arg1).getMonthNumber();
        i4 = ((api.kotlinx.datetime.LocalDate) arg1).getDayOfMonth();
        o1 = o0;
        i5 = arg2;
        i6 = arg3;
        i7 = arg4;
        i8 = arg5;
        ((api.kotlinx.datetime.LocalDateTime) o1).$init(i2, i3, i4, i5, i6, i7, i8);
        return o0;
    }

    /** atTime(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalTime;)Lkotlinx/datetime/LocalDateTime; */
    public static Object atTime$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "time";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.kotlinx.datetime.LocalDateTime.$allocate();
        ((api.kotlinx.datetime.LocalDateTime) o0).$init(arg1, arg2);
        return o0;
    }

    /** atTime$default(Lkotlinx/datetime/LocalDate;IIIIILjava/lang/Object;)Lkotlinx/datetime/LocalDateTime; */
    public static Object atTime$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = i0;
                case 2:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg5 = i0;
                case 4:
                    arg1 = api.kotlinx.datetime.LocalDateKt.atTime(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** format(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/format/DateTimeFormat;)Ljava/lang/String; */
    public static Object format(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "format";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = ((api.kotlinx.datetime.format.DateTimeFormat) arg2).format(arg1);
        return arg1;
    }

    /** getIsoDateFormat()Lkotlinx/datetime/format/DateTimeFormat; */
    public static Object getIsoDateFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDate$Formats.INSTANCE;
        o0 = ((api.kotlinx.datetime.LocalDate$Formats) o0).getISO();
        return o0;
    }

    /** minus(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/LocalDate;)Lkotlinx/datetime/DatePeriod; */
    public static Object minus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.periodUntil(arg2, arg1);
        return arg1;
    }

    /** minus(Lkotlinx/datetime/LocalDate;JLkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object minus$2(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        arg2 = -arg2;
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, arg2, arg3);
        return arg1;
    }

    /** minus(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/DatePeriod;)Lkotlinx/datetime/LocalDate; */
    public static Object minus$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "period";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
                    i1 = -2147483648;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getMonths();
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.kotlinx.datetime.DatePeriod.$allocate();
                    i1 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getYears();
                    i1 = -i1;
                    i2 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getMonths();
                    i2 = -i2;
                    iA1 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
                    iA1 = -iA1;
                    ((api.kotlinx.datetime.DatePeriod) o0).$init(i1, i2, iA1);
                    arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, o0);
                    block = 4; continue;
                case 3:
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getYears();
                    o1 = api.kotlinx.datetime.DateTimeUnit.Companion;
                    o2 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o1).getYEAR();
                    arg1 = api.kotlinx.datetime.LocalDateJvmKt.minus(arg1, i0, o2);
                    i0 = ((api.kotlinx.datetime.DateTimePeriod) arg2).getMonths();
                    o2 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o1).getMONTH();
                    arg1 = api.kotlinx.datetime.LocalDateJvmKt.minus(arg1, i0, o2);
                    iA1 = ((api.kotlinx.datetime.DatePeriod) arg2).getDays();
                    o0 = ((api.kotlinx.datetime.DateTimeUnit$Companion) o1).getDAY();
                    arg1 = api.kotlinx.datetime.LocalDateJvmKt.minus(arg1, iA1, o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** minus(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/DateTimeUnit$DateBased;)Lkotlinx/datetime/LocalDate; */
    public static Object minus$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "unit";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = -1;
        arg1 = api.kotlinx.datetime.LocalDateJvmKt.plus(arg1, i0, arg2);
        return arg1;
    }

    /** toLocalDate(Ljava/lang/String;)Lkotlinx/datetime/LocalDate; */
    public static Object toLocalDate(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlinx.datetime.LocalDate.Companion;
        i1 = 0;
        o1 = null;
        i2 = 2;
        arg1 = api.kotlinx.datetime.LocalDate$Companion.parse$default(o0, arg1, o1, i2, o1);
        return arg1;
    }
}
