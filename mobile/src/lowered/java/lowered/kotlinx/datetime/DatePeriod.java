package lowered.kotlinx.datetime;

/** DateTimePeriod.kt (kotlinx.datetime.DatePeriod) */
public final class DatePeriod {
    /** Lkotlinx/datetime/DatePeriod$Companion; */
    public static Object Companion;
    public int days;
    public int totalMonths;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.DatePeriod$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.DatePeriod$Companion) o0).$init(o1);
        api.kotlinx.datetime.DatePeriod.Companion = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int totalMonths, int days) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlinx.datetime.DateTimePeriod) self).$init(o0);
        ((api.kotlinx.datetime.DatePeriod) self).totalMonths = totalMonths;
        ((api.kotlinx.datetime.DatePeriod) self).days = days;
        return;
    }

    /** <init>(III)V */
    public static void initialize$2(Object self, int years, int months, int days) throws Throwable {
        years = api.kotlinx.datetime.DateTimePeriodKt.access$totalMonths(years, months);
        ((api.kotlinx.datetime.DatePeriod) self).$init(years, days);
        return;
    }

    /** <init>(IIIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    ((api.kotlinx.datetime.DatePeriod) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** getDays()I */
    public static int getDays(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.DatePeriod) self).days;
        return i0;
    }

    /** getHours()I */
    public static int getHours(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getMinutes()I */
    public static int getMinutes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getNanoseconds()I */
    public static int getNanoseconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getSeconds()I */
    public static int getSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getTotalMonths$kotlinx_datetime()I */
    public static int getTotalMonths(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.DatePeriod) self).totalMonths;
        return i0;
    }

    /** getTotalNanoseconds$kotlinx_datetime()J */
    public static long getTotalNanoseconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        return l0;
    }
}
