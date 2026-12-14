package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public final class UtcOffsetFormatKt {
    private static final e7.g FOUR_DIGIT_OFFSET$delegate;
    private static final e7.g ISO_OFFSET$delegate;
    private static final e7.g ISO_OFFSET_BASIC$delegate;
    private static final kotlinx.datetime.format.IncompleteUtcOffset emptyIncompleteUtcOffset;

    private UtcOffsetFormatKt() {}

    static {
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET$2 item = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET$2.INSTANCE;
        e7.g item2 = e7.h.b((t7.a) item);
        ISO_OFFSET$delegate = item2;
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2 item3 = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2.INSTANCE;
        e7.g item4 = e7.h.b((t7.a) item3);
        ISO_OFFSET_BASIC$delegate = item4;
        kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2 item5 = kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2.INSTANCE;
        e7.g item6 = e7.h.b((t7.a) item5);
        FOUR_DIGIT_OFFSET$delegate = item6;
        kotlinx.datetime.format.IncompleteUtcOffset incompleteUtcOffset = new kotlinx.datetime.format.IncompleteUtcOffset((Boolean) null, (Integer) null, (Integer) null, (Integer) null, 15, (kotlin.jvm.internal.h) null);
        emptyIncompleteUtcOffset = incompleteUtcOffset;
    }

    public static final kotlinx.datetime.format.IncompleteUtcOffset access$getEmptyIncompleteUtcOffset$p() {
        return kotlinx.datetime.format.UtcOffsetFormatKt.emptyIncompleteUtcOffset;
    }

    public static final void access$isoOffset$appendIsoOffsetWithoutZOnZero(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, kotlinx.datetime.format.WhenToOutput whenToOutput, boolean flag, kotlinx.datetime.format.WhenToOutput whenToOutput2) {
        kotlinx.datetime.format.UtcOffsetFormatKt.isoOffset$appendIsoOffsetWithoutZOnZero(withUtcOffset, whenToOutput, flag, whenToOutput2);
    }

    public static final kotlinx.datetime.format.UtcOffsetFormat getFOUR_DIGIT_OFFSET() {
        e7.g item = kotlinx.datetime.format.UtcOffsetFormatKt.FOUR_DIGIT_OFFSET$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.UtcOffsetFormat) object;
    }

    public static final kotlinx.datetime.format.UtcOffsetFormat getISO_OFFSET() {
        e7.g item = kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.UtcOffsetFormat) object;
    }

    public static final kotlinx.datetime.format.UtcOffsetFormat getISO_OFFSET_BASIC() {
        e7.g item = kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.UtcOffsetFormat) object;
    }

    public static final void isoOffset(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, boolean flag, boolean flag2, kotlinx.datetime.format.WhenToOutput outputMinute, kotlinx.datetime.format.WhenToOutput outputSecond) {
        kotlin.jvm.internal.p.g((Object) withUtcOffset, "<this>");
        kotlin.jvm.internal.p.g((Object) outputMinute, "outputMinute");
        kotlin.jvm.internal.p.g((Object) outputSecond, "outputSecond");
        int value = ((Enum) outputMinute).compareTo((Enum) outputSecond);
        if (value < 0) {
            String text = "Seconds cannot be included without minutes".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        if (!flag) {
            kotlinx.datetime.format.UtcOffsetFormatKt.isoOffset$appendIsoOffsetWithoutZOnZero(withUtcOffset, outputMinute, flag2, outputSecond);
            return;
        }
        kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2 item = new kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2(outputMinute, flag2, outputSecond);
        kotlinx.datetime.format.DateTimeFormatBuilderKt.optional((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, "Z", (kotlin.jvm.functions.Function1) item);
    }

    private static final void isoOffset$appendIsoOffsetWithoutZOnZero(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, kotlinx.datetime.format.WhenToOutput whenToOutput, boolean flag, kotlinx.datetime.format.WhenToOutput whenToOutput2) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset$DefaultImpls.offsetHours$default(withUtcOffset, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
        kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1 item = new kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1(flag, whenToOutput2);
        kotlinx.datetime.format.UtcOffsetFormatKt.outputIfNeeded((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, whenToOutput, (kotlin.jvm.functions.Function1) item);
    }

    public static final void outputIfNeeded(kotlinx.datetime.format.DateTimeFormatBuilder dateTimeFormatBuilder, kotlinx.datetime.format.WhenToOutput whenToOutput, kotlin.jvm.functions.Function1 format) {
        kotlin.jvm.internal.p.g((Object) dateTimeFormatBuilder, "<this>");
        kotlin.jvm.internal.p.g((Object) whenToOutput, "whenToOutput");
        kotlin.jvm.internal.p.g((Object) format, "format");
        int[] array = kotlinx.datetime.format.UtcOffsetFormatKt$WhenMappings.$EnumSwitchMapping$0;
        int value = ((Enum) whenToOutput).ordinal();
        int value2 = array[value];
        if (value2 == 2) {
            kotlinx.datetime.format.UtcOffsetFormatKt$outputIfNeeded$1 item = new kotlinx.datetime.format.UtcOffsetFormatKt$outputIfNeeded$1(format);
            kotlinx.datetime.format.DateTimeFormatBuilderKt.optional$default(dateTimeFormatBuilder, (String) null, (kotlin.jvm.functions.Function1) item, 1, (Object) null);
            return;
        }
        if (value2 == 3) {
            format.invoke((Object) dateTimeFormatBuilder);
            return;
        }
    }
}
