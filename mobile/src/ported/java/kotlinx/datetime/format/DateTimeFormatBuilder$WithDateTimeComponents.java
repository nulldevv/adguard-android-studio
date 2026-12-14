package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public interface DateTimeFormatBuilder$WithDateTimeComponents extends kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTime, kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset {
    void dateTimeComponents(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);

    void timeZoneId();
}
