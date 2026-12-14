package kotlinx.datetime.format;

/** DateTimeComponents.kt */
public final class DateTimeComponents$Formats {
    public static final kotlinx.datetime.format.DateTimeComponents$Formats INSTANCE;
    private static final kotlinx.datetime.format.DateTimeFormat ISO_DATE_TIME_OFFSET;
    private static final kotlinx.datetime.format.DateTimeFormat RFC_1123;

    static {
        kotlinx.datetime.format.DateTimeComponents$Formats formats = new kotlinx.datetime.format.DateTimeComponents$Formats();
        INSTANCE = formats;
        kotlinx.datetime.format.DateTimeComponents$Companion companion = kotlinx.datetime.format.DateTimeComponents.Companion;
        kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 item = kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = companion.Format((kotlin.jvm.functions.Function1) item);
        ISO_DATE_TIME_OFFSET = dateTimeFormat;
        kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1 item2 = kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat2 = companion.Format((kotlin.jvm.functions.Function1) item2);
        RFC_1123 = dateTimeFormat2;
    }

    private DateTimeComponents$Formats() {}

    public final kotlinx.datetime.format.DateTimeFormat getISO_DATE_TIME_OFFSET() {
        return kotlinx.datetime.format.DateTimeComponents$Formats.ISO_DATE_TIME_OFFSET;
    }

    public final kotlinx.datetime.format.DateTimeFormat getRFC_1123() {
        return kotlinx.datetime.format.DateTimeComponents$Formats.RFC_1123;
    }
}
