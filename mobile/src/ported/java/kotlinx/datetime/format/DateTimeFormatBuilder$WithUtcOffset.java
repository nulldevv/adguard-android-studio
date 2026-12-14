package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public interface DateTimeFormatBuilder$WithUtcOffset extends kotlinx.datetime.format.DateTimeFormatBuilder {
    void offset(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);

    void offsetHours(kotlinx.datetime.format.Padding padding);

    void offsetMinutesOfHour(kotlinx.datetime.format.Padding padding);

    void offsetSecondsOfMinute(kotlinx.datetime.format.Padding padding);
}
