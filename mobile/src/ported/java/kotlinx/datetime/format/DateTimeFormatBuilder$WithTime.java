package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public interface DateTimeFormatBuilder$WithTime extends kotlinx.datetime.format.DateTimeFormatBuilder {
    void amPmHour(kotlinx.datetime.format.Padding padding);

    void amPmMarker(String text, String text2);

    void hour(kotlinx.datetime.format.Padding padding);

    void minute(kotlinx.datetime.format.Padding padding);

    void second(kotlinx.datetime.format.Padding padding);

    void secondFraction(int value);

    void secondFraction(int value, int value2);

    void time(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);
}
