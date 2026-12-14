package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public interface AbstractWithTimeBuilder extends kotlinx.datetime.format.DateTimeFormatBuilder$WithTime {
    void addFormatStructureForTime(kotlinx.datetime.internal.format.FormatStructure formatStructure);

    void amPmHour(kotlinx.datetime.format.Padding padding);

    void amPmMarker(String text, String text2);

    void hour(kotlinx.datetime.format.Padding padding);

    void minute(kotlinx.datetime.format.Padding padding);

    void second(kotlinx.datetime.format.Padding padding);

    void secondFraction(int value, int value2);

    void time(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);
}
