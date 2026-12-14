package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public interface DateTimeFormatBuilder$WithDate extends kotlinx.datetime.format.DateTimeFormatBuilder {
    void date(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);

    void dayOfMonth(kotlinx.datetime.format.Padding padding);

    void dayOfWeek(kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames);

    void dayOfYear(kotlinx.datetime.format.Padding padding);

    void monthName(kotlinx.datetime.format.MonthNames monthNames);

    void monthNumber(kotlinx.datetime.format.Padding padding);

    void year(kotlinx.datetime.format.Padding padding);

    void yearTwoDigits(int value);
}
