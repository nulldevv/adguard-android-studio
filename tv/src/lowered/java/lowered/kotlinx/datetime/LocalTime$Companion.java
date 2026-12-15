package lowered.kotlinx.datetime;

/** LocalTime.kt (kotlinx.datetime.LocalTime$Companion) */
public final class LocalTime$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.LocalTime$Companion) self).$init();
        return;
    }

    /** parse$default(Lkotlinx/datetime/LocalTime$Companion;Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;ILjava/lang/Object;)Lkotlinx/datetime/LocalTime; */
    public static Object parse$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.LocalTimeKt.getIsoTimeFormat();
                case 2:
                    arg1 = ((api.kotlinx.datetime.LocalTime$Companion) arg1).parse(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Format(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/DateTimeFormat; */
    public static Object Format(Object self, Object builder) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
        o0 = api.kotlinx.datetime.format.LocalTimeFormat.Companion;
        builder = ((api.kotlinx.datetime.format.LocalTimeFormat$Companion) o0).build(builder);
        return builder;
    }

    /** fromMillisecondOfDay(I)Lkotlinx/datetime/LocalTime; */
    public static Object fromMillisecondOfDay(Object self, int millisecondOfDay) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = (long) millisecondOfDay;
                    l2 = 1000000L;
                    l0 = l0 * l2;
                case 1:
                    try {
                        oA1 = api.java.time.LocalTime.ofNanoOfDay(l0);
                        o0 = api.kotlinx.datetime.LocalTime.$allocate();
                        ((api.kotlinx.datetime.LocalTime) o0).$init(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    oA1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** fromNanosecondOfDay(J)Lkotlinx/datetime/LocalTime; */
    public static Object fromNanosecondOfDay(Object self, long nanosecondOfDay) throws Throwable {
        Object oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = api.java.time.LocalTime.ofNanoOfDay(nanosecondOfDay);
                        oA2 = api.kotlinx.datetime.LocalTime.$allocate();
                        ((api.kotlinx.datetime.LocalTime) oA2).$init(oA1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return oA2;
                case 2:
                    oA1 = caughtError;
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init$2(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** fromSecondOfDay(I)Lkotlinx/datetime/LocalTime; */
    public static Object fromSecondOfDay(Object self, int secondOfDay) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = (long) secondOfDay;
                case 1:
                    try {
                        oA1 = api.java.time.LocalTime.ofSecondOfDay(l0);
                        o0 = api.kotlinx.datetime.LocalTime.$allocate();
                        ((api.kotlinx.datetime.LocalTime) o0).$init(oA1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    oA1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getMAX$kotlinx_datetime()Lkotlinx/datetime/LocalTime; */
    public static Object getMAX(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalTime.access$getMAX$cp();
        return o0;
    }

    /** getMIN$kotlinx_datetime()Lkotlinx/datetime/LocalTime; */
    public static Object getMIN(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalTime.access$getMIN$cp();
        return o0;
    }

    /** parse(Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/LocalTime; */
    public static Object parse(Object self, Object input, Object format) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.f(format, o0);
                    o0 = api.kotlinx.datetime.LocalTime$Formats.INSTANCE;
                    o0 = ((api.kotlinx.datetime.LocalTime$Formats) o0).getISO();
                    if (format != o0) { block = 4; continue; }
                case 1:
                    try {
                        input = api.java.time.LocalTime.parse(input);
                        format = api.kotlinx.datetime.LocalTime.$allocate();
                        ((api.kotlinx.datetime.LocalTime) format).$init(input);
                    } catch (caught.api.java.time.format.DateTimeParseException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    input = caughtError;
                    format = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    ((api.kotlinx.datetime.DateTimeFormatException) format).$init$2(input);
                    throw (Throwable) format;
                case 4:
                    input = ((api.kotlinx.datetime.format.DateTimeFormat) format).parse(input);
                    format = input;
                    format = bridge.Runtime.cast(format, api.kotlinx.datetime.LocalTime.class);
                case 5:
                    return format;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/LocalTime; */
    public static Object parse2(Object self, Object isoString) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "isoString";
        api.kotlin.jvm.internal.Intrinsics.f(isoString, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        isoString = api.kotlinx.datetime.LocalTime$Companion.parse$default(self, isoString, o0, i1, o0);
        return isoString;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.LocalTimeIso8601Serializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
