package lowered.kotlinx.datetime;

/** LocalDate.kt (kotlinx.datetime.LocalDate) */
public final class LocalDate {
    /** Lkotlinx/datetime/LocalDate$Companion; */
    public static Object Companion;
    /** Lkotlinx/datetime/LocalDate; */
    public static Object MAX;
    /** Lkotlinx/datetime/LocalDate; */
    public static Object MIN;
    /** Ljava/time/LocalDate; */
    public Object value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.LocalDate$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.LocalDate$Companion) o0).$init(o1);
        api.kotlinx.datetime.LocalDate.Companion = o0;
        o0 = api.kotlinx.datetime.LocalDate.$allocate();
        o1 = api.java.time.LocalDate.MIN;
        o2 = "MIN";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalDate) o0).$init(o1);
        api.kotlinx.datetime.LocalDate.MIN = o0;
        o0 = api.kotlinx.datetime.LocalDate.$allocate();
        o1 = api.java.time.LocalDate.MAX;
        o2 = "MAX";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        ((api.kotlinx.datetime.LocalDate) o0).$init(o1);
        api.kotlinx.datetime.LocalDate.MAX = o0;
        return;
    }

    /** <init>(III)V */
    public static void initialize(Object self, int year, int monthNumber, int dayOfMonth) throws Throwable {
        Object oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = api.java.time.LocalDate.of(year, monthNumber, dayOfMonth);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(oA1);
                    ((api.kotlinx.datetime.LocalDate) self).$init(oA1);
                    return;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init$2(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** <init>(ILjava/time/Month;I)V */
    public static void initialize$2(Object self, int year, Object month, int dayOfMonth) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "month";
        api.kotlin.jvm.internal.Intrinsics.f(month, o0);
        iA2 = api.kotlinx.datetime.MonthKt.getNumber(month);
        ((api.kotlinx.datetime.LocalDate) self).$init(year, iA2, dayOfMonth);
        return;
    }

    /** <init>(Ljava/time/LocalDate;)V */
    public static void initialize$3(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.LocalDate) self).value = value;
        return;
    }

    /** access$getMAX$cp()Lkotlinx/datetime/LocalDate; */
    public static Object access$getMAX$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDate.MAX;
        return o0;
    }

    /** access$getMIN$cp()Lkotlinx/datetime/LocalDate; */
    public static Object access$getMIN$cp() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDate.MIN;
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.LocalDate.class);
        iA1 = ((api.kotlinx.datetime.LocalDate) self).compareTo(arg1);
        return iA1;
    }

    /** compareTo(Lkotlinx/datetime/LocalDate;)I */
    public static int compareTo2(Object self, Object other) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        other = ((api.kotlinx.datetime.LocalDate) other).value;
        iA1 = ((api.java.time.LocalDate) o0).compareTo(other);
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
                    i0 = (other instanceof api.kotlinx.datetime.LocalDate ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.LocalDate) self).value;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.LocalDate.class);
                    other = ((api.kotlinx.datetime.LocalDate) other).value;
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

    /** getDayOfMonth()I */
    public static int getDayOfMonth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        i0 = ((api.java.time.LocalDate) o0).getDayOfMonth();
        return i0;
    }

    /** getDayOfWeek()Ljava/time/DayOfWeek; */
    public static Object getDayOfWeek(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        o0 = ((api.java.time.LocalDate) o0).getDayOfWeek();
        o1 = "getDayOfWeek(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getDayOfYear()I */
    public static int getDayOfYear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        i0 = ((api.java.time.LocalDate) o0).getDayOfYear();
        return i0;
    }

    /** getMonth()Ljava/time/Month; */
    public static Object getMonth(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        o0 = ((api.java.time.LocalDate) o0).getMonth();
        o1 = "getMonth(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getMonthNumber()I */
    public static int getMonthNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        i0 = ((api.java.time.LocalDate) o0).getMonthValue();
        return i0;
    }

    /** getValue$kotlinx_datetime()Ljava/time/LocalDate; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        return o0;
    }

    /** getYear()I */
    public static int getYear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        i0 = ((api.java.time.LocalDate) o0).getYear();
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        i0 = ((api.java.time.LocalDate) o0).$hashCode();
        return i0;
    }

    /** toEpochDays()I */
    public static int toEpochDays(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        l0 = ((api.java.time.LocalDate) o0).toEpochDay();
        i0 = api.kotlinx.datetime.internal.MathKt.clampToInt(l0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.kotlinx.datetime.LocalDate) self).value;
        o0 = ((api.java.time.LocalDate) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
