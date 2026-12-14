package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public final class LocalDateFormat$Builder implements kotlinx.datetime.format.AbstractDateTimeFormatBuilder, kotlinx.datetime.format.AbstractWithDateBuilder {
    private final kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder;

    public LocalDateFormat$Builder(kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder) {
        kotlin.jvm.internal.p.f((Object) actualBuilder, "actualBuilder");
        this.actualBuilder = actualBuilder;
    }

    public void addFormatStructureForDate(kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.f((Object) structure, "structure");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        appendableFormatStructure.add(structure);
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
        kotlinx.datetime.format.LocalDateFormat$Builder builder = this.createEmptyTyped();
        return builder;
    }

    public kotlinx.datetime.format.LocalDateFormat$Builder createEmptyTyped() {
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        return new kotlinx.datetime.format.LocalDateFormat$Builder(appendableFormatStructure);
    }

    public void date(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.date((kotlinx.datetime.format.AbstractWithDateBuilder) this, dateTimeFormat);
    }

    public void dayOfMonth(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfMonth((kotlinx.datetime.format.AbstractWithDateBuilder) this, padding);
    }

    public void dayOfWeek(kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfWeek((kotlinx.datetime.format.AbstractWithDateBuilder) this, dayOfWeekNames);
    }

    public void dayOfYear(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfYear((kotlinx.datetime.format.AbstractWithDateBuilder) this, padding);
    }

    public kotlinx.datetime.internal.format.AppendableFormatStructure getActualBuilder() {
        return this.actualBuilder;
    }

    public void monthName(kotlinx.datetime.format.MonthNames monthNames) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.monthName((kotlinx.datetime.format.AbstractWithDateBuilder) this, monthNames);
    }

    public void monthNumber(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.monthNumber((kotlinx.datetime.format.AbstractWithDateBuilder) this, padding);
    }

    public void year(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.year((kotlinx.datetime.format.AbstractWithDateBuilder) this, padding);
    }

    public void yearTwoDigits(int value) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.yearTwoDigits((kotlinx.datetime.format.AbstractWithDateBuilder) this, value);
    }
}
