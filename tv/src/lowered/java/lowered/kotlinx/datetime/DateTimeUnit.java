package lowered.kotlinx.datetime;

/** DateTimeUnit.kt (kotlinx.datetime.DateTimeUnit) */
public abstract class DateTimeUnit {
    /** Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object CENTURY;
    /** Lkotlinx/datetime/DateTimeUnit$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object DAY;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object HOUR;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object MICROSECOND;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object MILLISECOND;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object MINUTE;
    /** Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object MONTH;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object NANOSECOND;
    /** Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object QUARTER;
    /** Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object SECOND;
    /** Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object WEEK;
    /** Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object YEAR;

    /** times(I)Lkotlinx/datetime/DateTimeUnit; */
    public abstract Object times(int scalar);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L;
        o0 = api.kotlinx.datetime.DateTimeUnit$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.DateTimeUnit$Companion) o0).$init(o1);
        api.kotlinx.datetime.DateTimeUnit.Companion = o0;
        o0 = api.kotlinx.datetime.DateTimeUnit$TimeBased.$allocate();
        l1 = 1L;
        ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).$init(l1);
        api.kotlinx.datetime.DateTimeUnit.NANOSECOND = o0;
        i1 = 1000;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.MICROSECOND = o0;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.MILLISECOND = o0;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.SECOND = o0;
        i1 = 60;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.MINUTE = o0;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.HOUR = o0;
        o0 = api.kotlinx.datetime.DateTimeUnit$DayBased.$allocate();
        i1 = 1;
        ((api.kotlinx.datetime.DateTimeUnit$DayBased) o0).$init(i1);
        api.kotlinx.datetime.DateTimeUnit.DAY = o0;
        i2 = 7;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$DayBased) o0).times(i2);
        api.kotlinx.datetime.DateTimeUnit.WEEK = o0;
        o0 = api.kotlinx.datetime.DateTimeUnit$MonthBased.$allocate();
        ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o0).$init(i1);
        api.kotlinx.datetime.DateTimeUnit.MONTH = o0;
        i1 = 3;
        o1 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.QUARTER = o1;
        i1 = 12;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.YEAR = o0;
        i1 = 100;
        o0 = ((api.kotlinx.datetime.DateTimeUnit$MonthBased) o0).times(i1);
        api.kotlinx.datetime.DateTimeUnit.CENTURY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DateTimeUnit) self).$init();
        return;
    }

    /** access$getCENTURY$cp()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object access$getCENTURY$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.CENTURY;
        return o0;
    }

    /** access$getDAY$cp()Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object access$getDAY$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.DAY;
        return o0;
    }

    /** access$getHOUR$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getHOUR$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.HOUR;
        return o0;
    }

    /** access$getMICROSECOND$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getMICROSECOND$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.MICROSECOND;
        return o0;
    }

    /** access$getMILLISECOND$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getMILLISECOND$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.MILLISECOND;
        return o0;
    }

    /** access$getMINUTE$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getMINUTE$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.MINUTE;
        return o0;
    }

    /** access$getMONTH$cp()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object access$getMONTH$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.MONTH;
        return o0;
    }

    /** access$getNANOSECOND$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getNANOSECOND$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.NANOSECOND;
        return o0;
    }

    /** access$getQUARTER$cp()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object access$getQUARTER$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.QUARTER;
        return o0;
    }

    /** access$getSECOND$cp()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object access$getSECOND$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.SECOND;
        return o0;
    }

    /** access$getWEEK$cp()Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object access$getWEEK$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.WEEK;
        return o0;
    }

    /** access$getYEAR$cp()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object access$getYEAR$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.YEAR;
        return o0;
    }

    /** formatToString(ILjava/lang/String;)Ljava/lang/String; */
    public static Object formatToString(Object self, int value, Object unit) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(unit, o0);
                    i0 = 1;
                    if (value != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(value);
                    value = 45;
                    ((api.java.lang.StringBuilder) o0).append$2(value);
                    ((api.java.lang.StringBuilder) o0).append(unit);
                    unit = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return unit;
            }
        }
    }

    /** formatToString(JLjava/lang/String;)Ljava/lang/String; */
    public static Object formatToString2(Object self, long value, Object unit) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(unit, o0);
                    l0 = 1L;
                    i0 = Long.compare(value, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(value);
                    iA1 = 45;
                    ((api.java.lang.StringBuilder) o0).append$2(iA1);
                    ((api.java.lang.StringBuilder) o0).append(unit);
                    unit = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return unit;
            }
        }
    }
}
