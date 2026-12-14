package kotlinx.datetime;

/** LocalTime.kt */
public final class LocalTime$Formats {
    public static final kotlinx.datetime.LocalTime$Formats INSTANCE;

    static {
        kotlinx.datetime.LocalTime$Formats formats = new kotlinx.datetime.LocalTime$Formats();
        INSTANCE = formats;
    }

    private LocalTime$Formats() {}

    public final kotlinx.datetime.format.DateTimeFormat getISO() {
        kotlinx.datetime.format.LocalTimeFormat localTimeFormat = kotlinx.datetime.format.LocalTimeFormatKt.getISO_TIME();
        return localTimeFormat;
    }
}
