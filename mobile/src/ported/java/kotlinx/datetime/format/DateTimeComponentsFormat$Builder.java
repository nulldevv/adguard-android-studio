package kotlinx.datetime.format;

/** DateTimeComponents.kt */
public final class DateTimeComponentsFormat$Builder implements kotlinx.datetime.format.AbstractDateTimeFormatBuilder, kotlinx.datetime.format.AbstractWithDateTimeBuilder, kotlinx.datetime.format.AbstractWithOffsetBuilder, kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents {
    private final kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder;

    public DateTimeComponentsFormat$Builder(kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder) {
        kotlin.jvm.internal.p.g((Object) actualBuilder, "actualBuilder");
        this.actualBuilder = actualBuilder;
    }

    public void addFormatStructureForDate(kotlinx.datetime.internal.format.FormatStructure formatStructure) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.addFormatStructureForDate((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, formatStructure);
    }

    public void addFormatStructureForDateTime(kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.g((Object) structure, "structure");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        appendableFormatStructure.add(structure);
    }

    public void addFormatStructureForOffset(kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.g((Object) structure, "structure");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        appendableFormatStructure.add(structure);
    }

    public void addFormatStructureForTime(kotlinx.datetime.internal.format.FormatStructure formatStructure) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.addFormatStructureForTime((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, formatStructure);
    }

    public void amPmHour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.amPmHour((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void amPmMarker(String text, String text2) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.amPmMarker((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, text, text2);
    }

    public void appendAlternativeParsingImpl(kotlin.jvm.functions.Function1[] array, kotlin.jvm.functions.Function1 function1) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.appendAlternativeParsingImpl((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, array, function1);
    }

    public void appendOptionalImpl(String text, kotlin.jvm.functions.Function1 function1) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.appendOptionalImpl((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, text, function1);
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure build() {
        return kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.build((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this);
    }

    public void chars(String text) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.chars((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, text);
    }

    public kotlinx.datetime.format.AbstractDateTimeFormatBuilder createEmpty() {
        kotlinx.datetime.format.DateTimeComponentsFormat$Builder builder = this.createEmptyTyped();
        return builder;
    }

    public kotlinx.datetime.format.DateTimeComponentsFormat$Builder createEmptyTyped() {
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        return new kotlinx.datetime.format.DateTimeComponentsFormat$Builder(appendableFormatStructure);
    }

    public void date(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.date((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, dateTimeFormat);
    }

    public void dateTime(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.dateTime((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, dateTimeFormat);
    }

    public void dateTimeComponents(kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.DateTimeComponentsFormat;
        if (!flag) {
            return;
        }
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        kotlinx.datetime.format.DateTimeComponentsFormat dateTimeComponentsFormat = (kotlinx.datetime.format.DateTimeComponentsFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = dateTimeComponentsFormat.getActualFormat();
        appendableFormatStructure.add((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure);
    }

    public void dayOfMonth(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.dayOfMonth((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void dayOfWeek(kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.dayOfWeek((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, dayOfWeekNames);
    }

    public void dayOfYear(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.dayOfYear((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public kotlinx.datetime.internal.format.AppendableFormatStructure getActualBuilder() {
        return this.actualBuilder;
    }

    public void hour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.hour((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void minute(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.minute((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void monthName(kotlinx.datetime.format.MonthNames monthNames) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.monthName((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, monthNames);
    }

    public void monthNumber(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.monthNumber((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void offset(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offset((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, dateTimeFormat);
    }

    public void offsetHours(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetHours((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }

    public void offsetMinutesOfHour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetMinutesOfHour((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }

    public void offsetSecondsOfMinute(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetSecondsOfMinute((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }

    public void second(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.second((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void secondFraction(int value) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, value);
    }

    public void secondFraction(int value, int value2) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, value, value2);
    }

    public void time(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.time((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, dateTimeFormat);
    }

    public void timeZoneId() {
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        kotlinx.datetime.TimeZone$Companion companion = kotlinx.datetime.TimeZone.Companion;
        java.util.Set set = companion.getAvailableZoneIds();
        kotlinx.datetime.format.TimeZoneIdDirective timeZoneIdDirective = new kotlinx.datetime.format.TimeZoneIdDirective(set);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) timeZoneIdDirective);
        appendableFormatStructure.add((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public void year(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.year((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, padding);
    }

    public void yearTwoDigits(int value) {
        kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls.yearTwoDigits((kotlinx.datetime.format.AbstractWithDateTimeBuilder) this, value);
    }
}
