package kotlinx.datetime;

/** LocalDate.kt */
public final class LocalDate$Formats {
    public static final kotlinx.datetime.LocalDate$Formats INSTANCE;
    private static final kotlinx.datetime.format.DateTimeFormat ISO_BASIC;

    static {
        kotlinx.datetime.LocalDate$Formats formats = new kotlinx.datetime.LocalDate$Formats();
        INSTANCE = formats;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = kotlinx.datetime.format.LocalDateFormatKt.getISO_DATE_BASIC();
        ISO_BASIC = dateTimeFormat;
    }

    private LocalDate$Formats() {}

    public final kotlinx.datetime.format.DateTimeFormat getISO() {
        return kotlinx.datetime.format.LocalDateFormatKt.getISO_DATE();
    }

    public final kotlinx.datetime.format.DateTimeFormat getISO_BASIC() {
        return kotlinx.datetime.LocalDate$Formats.ISO_BASIC;
    }
}
