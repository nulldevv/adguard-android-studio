package kotlinx.datetime;

/** UtcOffsetJvm.kt */
public final class UtcOffset$Formats {
    public static final kotlinx.datetime.UtcOffset$Formats INSTANCE;

    static {
        kotlinx.datetime.UtcOffset$Formats formats = new kotlinx.datetime.UtcOffset$Formats();
        INSTANCE = formats;
    }

    private UtcOffset$Formats() {}

    public final kotlinx.datetime.format.DateTimeFormat getFOUR_DIGITS() {
        kotlinx.datetime.format.UtcOffsetFormat utcOffsetFormat = kotlinx.datetime.format.UtcOffsetFormatKt.getFOUR_DIGIT_OFFSET();
        return utcOffsetFormat;
    }

    public final kotlinx.datetime.format.DateTimeFormat getISO() {
        kotlinx.datetime.format.UtcOffsetFormat utcOffsetFormat = kotlinx.datetime.format.UtcOffsetFormatKt.getISO_OFFSET();
        return utcOffsetFormat;
    }

    public final kotlinx.datetime.format.DateTimeFormat getISO_BASIC() {
        kotlinx.datetime.format.UtcOffsetFormat utcOffsetFormat = kotlinx.datetime.format.UtcOffsetFormatKt.getISO_OFFSET_BASIC();
        return utcOffsetFormat;
    }
}
