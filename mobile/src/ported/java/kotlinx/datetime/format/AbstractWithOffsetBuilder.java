package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public interface AbstractWithOffsetBuilder extends kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset {
    void addFormatStructureForOffset(kotlinx.datetime.internal.format.FormatStructure formatStructure);

    void offset(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);

    void offsetHours(kotlinx.datetime.format.Padding padding);

    void offsetMinutesOfHour(kotlinx.datetime.format.Padding padding);

    void offsetSecondsOfMinute(kotlinx.datetime.format.Padding padding);
}
