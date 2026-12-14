package kotlinx.datetime;

/** LocalDateTime.kt */
public final class LocalDateTime$Formats {
    public static final kotlinx.datetime.LocalDateTime$Formats INSTANCE;
    private static final kotlinx.datetime.format.DateTimeFormat ISO;

    static {
        kotlinx.datetime.LocalDateTime$Formats formats = new kotlinx.datetime.LocalDateTime$Formats();
        INSTANCE = formats;
        kotlinx.datetime.format.LocalDateTimeFormat localDateTimeFormat = kotlinx.datetime.format.LocalDateTimeFormatKt.getISO_DATETIME();
        ISO = localDateTimeFormat;
    }

    private LocalDateTime$Formats() {}

    public final kotlinx.datetime.format.DateTimeFormat getISO() {
        return kotlinx.datetime.LocalDateTime$Formats.ISO;
    }
}
