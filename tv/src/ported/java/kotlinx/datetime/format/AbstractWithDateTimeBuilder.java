package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public interface AbstractWithDateTimeBuilder extends kotlinx.datetime.format.AbstractWithDateBuilder, kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTime {
    void addFormatStructureForDate(kotlinx.datetime.internal.format.FormatStructure formatStructure);

    void addFormatStructureForDateTime(kotlinx.datetime.internal.format.FormatStructure formatStructure);

    void addFormatStructureForTime(kotlinx.datetime.internal.format.FormatStructure formatStructure);

    void dateTime(kotlinx.datetime.format.DateTimeFormat dateTimeFormat);
}
