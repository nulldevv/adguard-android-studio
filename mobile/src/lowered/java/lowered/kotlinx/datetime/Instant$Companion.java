package lowered.kotlinx.datetime;

/** Instant.kt (kotlinx.datetime.Instant$Companion) */
public final class Instant$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.Instant$Companion) self).$init();
        return;
    }

    /** fromEpochSeconds$default(Lkotlinx/datetime/Instant$Companion;JJILjava/lang/Object;)Lkotlinx/datetime/Instant; */
    public static Object fromEpochSeconds$default(Object arg1, long arg2, long arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0L;
                case 2:
                    arg1 = ((api.kotlinx.datetime.Instant$Companion) arg1).fromEpochSeconds(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** parse$default(Lkotlinx/datetime/Instant$Companion;Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;ILjava/lang/Object;)Lkotlinx/datetime/Instant; */
    public static Object parse$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.format.DateTimeComponents$Formats.INSTANCE;
                    arg3 = ((api.kotlinx.datetime.format.DateTimeComponents$Formats) arg3).getISO_DATE_TIME_OFFSET();
                case 2:
                    arg1 = ((api.kotlinx.datetime.Instant$Companion) arg1).parse(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** fromEpochMilliseconds(J)Lkotlinx/datetime/Instant; */
    public static Object fromEpochMilliseconds(Object self, long epochMilliseconds) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        oA1 = api.java.time.Instant.ofEpochMilli(epochMilliseconds);
        oA2 = "ofEpochMilli(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oA1, oA2);
        ((api.kotlinx.datetime.Instant) o0).$init(oA1);
        return o0;
    }

    /** fromEpochSeconds(JI)Lkotlinx/datetime/Instant; */
    public static Object fromEpochSeconds(Object self, long epochSeconds, int nanosecondAdjustment) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        l0 = (long) nanosecondAdjustment;
        oA1 = ((api.kotlinx.datetime.Instant$Companion) self).fromEpochSeconds(epochSeconds, l0);
        return oA1;
    }

    /** fromEpochSeconds(JJ)Lkotlinx/datetime/Instant; */
    public static Object fromEpochSeconds2(Object self, long epochSeconds, long nanosecondAdjustment) throws Throwable {
        Object o0 = null, oA1 = null, oA3 = null, oA4 = null;
        int iA1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.kotlinx.datetime.Instant.$allocate();
                        oA3 = api.java.time.Instant.ofEpochSecond(epochSeconds, nanosecondAdjustment);
                        oA4 = "ofEpochSecond(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(oA3, oA4);
                        ((api.kotlinx.datetime.Instant) o0).$init(oA3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    oA3 = caughtError;
                    iA4 = (oA3 instanceof api.java.lang.ArithmeticException ? 1 : 0);
                    if (iA4 != 0) { block = 6; continue; }
                case 3:
                    iA4 = (oA3 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    throw (Throwable) oA3;
                case 6:
                    nanosecondAdjustment = 0L;
                    iA1 = Long.compare(epochSeconds, nanosecondAdjustment);
                    if (iA1 <= 0) { block = 9; continue; }
                case 7:
                    oA1 = ((api.kotlinx.datetime.Instant$Companion) self).getMAX();
                case 8:
                    o0 = oA1;
                    block = 10; continue;
                case 9:
                    oA1 = ((api.kotlinx.datetime.Instant$Companion) self).getMIN();
                    block = 8; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** getDISTANT_FUTURE()Lkotlinx/datetime/Instant; */
    public static Object getDISTANT_FUTURE(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.access$getDISTANT_FUTURE$cp();
        return o0;
    }

    /** getDISTANT_PAST()Lkotlinx/datetime/Instant; */
    public static Object getDISTANT_PAST(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.access$getDISTANT_PAST$cp();
        return o0;
    }

    /** getMAX$kotlinx_datetime()Lkotlinx/datetime/Instant; */
    public static Object getMAX(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.access$getMAX$cp();
        return o0;
    }

    /** getMIN$kotlinx_datetime()Lkotlinx/datetime/Instant; */
    public static Object getMIN(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.Instant.access$getMIN$cp();
        return o0;
    }

    /** now()Lkotlinx/datetime/Instant; */
    public static Object now(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlinx.datetime.Instant.$allocate();
        o1 = api.java.time.Clock.systemUTC();
        o1 = ((api.java.time.Clock) o1).instant();
        o2 = "instant(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.kotlinx.datetime.Instant) o0).$init(o1);
        return o0;
    }

    /** parse(Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/Instant; */
    public static Object parse(Object self, Object input, Object format) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.g(format, o0);
                case 1:
                    try {
                        format = ((api.kotlinx.datetime.format.DateTimeFormat) format).parse(input);
                        format = bridge.Runtime.cast(format, api.kotlinx.datetime.format.DateTimeComponents.class);
                        input = ((api.kotlinx.datetime.format.DateTimeComponents) format).toInstantUsingOffset();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return input;
                case 3:
                    format = caughtError;
                    o0 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to parse an instant from \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(input);
                    iA1 = 39;
                    ((api.java.lang.StringBuilder) o1).append$3(iA1);
                    input = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o0).$init(input, format);
                    throw (Throwable) o0;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/Instant; */
    public static Object parse2(Object self, Object isoString) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "isoString";
        api.kotlin.jvm.internal.Intrinsics.g(isoString, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        isoString = api.kotlinx.datetime.Instant$Companion.parse$default(self, isoString, o0, i1, o0);
        return isoString;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.InstantIso8601Serializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
