package lowered.kotlinx.datetime;

/** LocalDate.kt (kotlinx.datetime.LocalDate$Companion) */
public final class LocalDate$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.LocalDate$Companion) self).$init();
        return;
    }

    /** parse$default(Lkotlinx/datetime/LocalDate$Companion;Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;ILjava/lang/Object;)Lkotlinx/datetime/LocalDate; */
    public static Object parse$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.LocalDateKt.getIsoDateFormat();
                case 2:
                    arg1 = ((api.kotlinx.datetime.LocalDate$Companion) arg1).parse(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Format(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/DateTimeFormat; */
    public static Object Format(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.kotlinx.datetime.format.LocalDateFormat.Companion;
        arg1 = ((api.kotlinx.datetime.format.LocalDateFormat$Companion) o0).build(arg1);
        return arg1;
    }

    /** fromEpochDays(I)Lkotlinx/datetime/LocalDate; */
    public static Object fromEpochDays(Object self, int epochDays) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l1 = 0L;
        o0 = api.kotlinx.datetime.LocalDate.$allocate();
        l1 = (long) epochDays;
        oA1 = api.java.time.LocalDate.ofEpochDay(l1);
        o1 = "ofEpochDay(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oA1, o1);
        ((api.kotlinx.datetime.LocalDate) o0).$init(oA1);
        return o0;
    }

    /** getMAX$kotlinx_datetime()Lkotlinx/datetime/LocalDate; */
    public static Object getMAX(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDate.access$getMAX$cp();
        return o0;
    }

    /** getMIN$kotlinx_datetime()Lkotlinx/datetime/LocalDate; */
    public static Object getMIN(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.LocalDate.access$getMIN$cp();
        return o0;
    }

    /** parse(Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/LocalDate; */
    public static Object parse(Object self, Object input, Object format) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.g(format, o0);
                    o0 = api.kotlinx.datetime.LocalDate$Formats.INSTANCE;
                    o0 = ((api.kotlinx.datetime.LocalDate$Formats) o0).getISO();
                    if (format != o0) { block = 4; continue; }
                case 1:
                    try {
                        input = ((api.java.lang.Object) input).$toString();
                        input = api.kotlinx.datetime.internal.UtilKt.removeLeadingZerosFromLongYearFormLocalDate(input);
                        input = api.java.time.LocalDate.parse(input);
                        format = api.kotlinx.datetime.LocalDate.$allocate();
                        ((api.kotlinx.datetime.LocalDate) format).$init(input);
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
                    format = bridge.Runtime.cast(format, api.kotlinx.datetime.LocalDate.class);
                case 5:
                    return format;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/LocalDate; */
    public static Object parse2(Object self, Object isoString) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "isoString";
        api.kotlin.jvm.internal.Intrinsics.g(isoString, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        isoString = api.kotlinx.datetime.LocalDate$Companion.parse$default(self, isoString, o0, i1, o0);
        return isoString;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.LocalDateIso8601Serializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
