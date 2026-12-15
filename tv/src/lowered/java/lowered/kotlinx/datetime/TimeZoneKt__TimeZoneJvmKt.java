package lowered.kotlinx.datetime;

/** TimeZoneJvm.kt (kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt) */
public final class TimeZoneKt__TimeZoneJvmKt {

    /** access$isFixedOffset(Ljava/time/ZoneId;)Z */
    public static int access$isFixedOffset(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt.isFixedOffset(arg1);
        return iA0;
    }

    /** atStartOfDayIn(Lkotlinx/datetime/LocalDate;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object atStartOfDayIn(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDate) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.TimeZone) arg2).getZoneId();
        arg1 = ((api.java.time.LocalDate) arg1).atStartOfDay(arg2);
        arg1 = ((api.java.time.chrono.ChronoZonedDateTime) arg1).toInstant();
        arg2 = api.kotlinx.datetime.Instant.$allocate();
        ((api.kotlinx.datetime.Instant) arg2).$init(arg1);
        return arg2;
    }

    /** isFixedOffset$TimeZoneKt__TimeZoneJvmKt(Ljava/time/ZoneId;)Z */
    public static int isFixedOffset(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.time.ZoneId) arg1).getRules();
                        iA0 = ((api.java.time.zone.ZoneRules) arg1).isFixedOffset();
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** offsetAt(Lkotlinx/datetime/TimeZone;Lkotlinx/datetime/Instant;)Lkotlinx/datetime/UtcOffset; */
    public static Object offsetAt(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "instant";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.kotlinx.datetime.TimeZone) arg1).getZoneId();
        arg1 = ((api.java.time.ZoneId) arg1).getRules();
        arg2 = ((api.kotlinx.datetime.Instant) arg2).getValue();
        arg1 = ((api.java.time.zone.ZoneRules) arg1).getOffset$2(arg2);
        arg2 = api.kotlinx.datetime.UtcOffset.$allocate();
        ((api.kotlinx.datetime.UtcOffset) arg2).$init(arg1);
        return arg2;
    }

    /** toInstant(Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant; */
    public static Object toInstant(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "timeZone";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDateTime) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.TimeZone) arg2).getZoneId();
        arg1 = ((api.java.time.LocalDateTime) arg1).atZone(arg2);
        arg1 = ((api.java.time.chrono.ChronoZonedDateTime) arg1).toInstant();
        arg2 = api.kotlinx.datetime.Instant.$allocate();
        ((api.kotlinx.datetime.Instant) arg2).$init(arg1);
        return arg2;
    }

    /** toInstant(Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/UtcOffset;)Lkotlinx/datetime/Instant; */
    public static Object toInstant2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "offset";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.kotlinx.datetime.LocalDateTime) arg1).getValue();
        arg2 = ((api.kotlinx.datetime.UtcOffset) arg2).getZoneOffset();
        arg1 = ((api.java.time.chrono.ChronoLocalDateTime) arg1).toInstant(arg2);
        arg2 = api.kotlinx.datetime.Instant.$allocate();
        ((api.kotlinx.datetime.Instant) arg2).$init(arg1);
        return arg2;
    }

    /** toLocalDateTime(Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/LocalDateTime; */
    public static Object toLocalDateTime(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "timeZone";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        arg1 = ((api.kotlinx.datetime.Instant) arg1).getValue();
                        arg2 = ((api.kotlinx.datetime.TimeZone) arg2).getZoneId();
                        arg1 = api.java.time.LocalDateTime.ofInstant(arg1, arg2);
                        arg2 = api.kotlinx.datetime.LocalDateTime.$allocate();
                        ((api.kotlinx.datetime.LocalDateTime) arg2).$init(arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** toLocalDateTime(Lkotlinx/datetime/Instant;Lkotlinx/datetime/UtcOffset;)Lkotlinx/datetime/LocalDateTime; */
    public static Object toLocalDateTime2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "offset";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        arg1 = ((api.kotlinx.datetime.Instant) arg1).getValue();
                        arg2 = ((api.kotlinx.datetime.UtcOffset) arg2).getZoneOffset();
                        arg1 = api.java.time.LocalDateTime.ofInstant(arg1, arg2);
                        arg2 = api.kotlinx.datetime.LocalDateTime.$allocate();
                        ((api.kotlinx.datetime.LocalDateTime) arg2).$init(arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.kotlinx.datetime.DateTimeArithmeticException.$allocate();
                    ((api.kotlinx.datetime.DateTimeArithmeticException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
