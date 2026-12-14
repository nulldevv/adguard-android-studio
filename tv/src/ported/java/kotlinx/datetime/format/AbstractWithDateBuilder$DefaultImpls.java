package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public final class AbstractWithDateBuilder$DefaultImpls {
    private AbstractWithDateBuilder$DefaultImpls() {}

    public static void date(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.LocalDateFormat;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.LocalDateFormat localDateFormat = (kotlinx.datetime.format.LocalDateFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = localDateFormat.getActualFormat();
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure);
    }

    public static void dayOfMonth(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.DayDirective dayDirective = new kotlinx.datetime.format.DayDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) dayDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void dayOfWeek(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.DayOfWeekNames names) {
        kotlin.jvm.internal.p.f((Object) names, "names");
        kotlinx.datetime.format.DayOfWeekDirective dayOfWeekDirective = new kotlinx.datetime.format.DayOfWeekDirective(names);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) dayOfWeekDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void dayOfYear(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.DayOfYearDirective dayOfYearDirective = new kotlinx.datetime.format.DayOfYearDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) dayOfYearDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void monthName(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.MonthNames names) {
        kotlin.jvm.internal.p.f((Object) names, "names");
        kotlinx.datetime.format.MonthNameDirective monthNameDirective = new kotlinx.datetime.format.MonthNameDirective(names);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) monthNameDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void monthNumber(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.MonthDirective monthDirective = new kotlinx.datetime.format.MonthDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) monthDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void year(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.YearDirective yearDirective = new kotlinx.datetime.format.YearDirective(padding, false, 2, (kotlin.jvm.internal.h) null);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) yearDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void yearTwoDigits(kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder, int value) {
        kotlinx.datetime.format.ReducedYearDirective reducedYearDirective = new kotlinx.datetime.format.ReducedYearDirective(value, false, 2, (kotlin.jvm.internal.h) null);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) reducedYearDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }
}
