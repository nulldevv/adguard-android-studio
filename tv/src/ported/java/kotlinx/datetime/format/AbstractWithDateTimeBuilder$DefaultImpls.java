package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public final class AbstractWithDateTimeBuilder$DefaultImpls {
    private AbstractWithDateTimeBuilder$DefaultImpls() {}

    public static void addFormatStructureForDate(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.f((Object) structure, "structure");
        abstractWithDateTimeBuilder.addFormatStructureForDateTime(structure);
    }

    public static void addFormatStructureForTime(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.f((Object) structure, "structure");
        abstractWithDateTimeBuilder.addFormatStructureForDateTime(structure);
    }

    public static void amPmHour(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.amPmHour((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void amPmMarker(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, String am, String pm) {
        kotlin.jvm.internal.p.f((Object) am, "am");
        kotlin.jvm.internal.p.f((Object) pm, "pm");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.amPmMarker((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, am, pm);
    }

    public static void date(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) format, "format");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.date((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, format);
    }

    public static void dateTime(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.LocalDateTimeFormat;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.LocalDateTimeFormat localDateTimeFormat = (kotlinx.datetime.format.LocalDateTimeFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = localDateTimeFormat.getActualFormat();
        abstractWithDateTimeBuilder.addFormatStructureForDateTime((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure);
    }

    public static void dayOfMonth(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfMonth((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void dayOfWeek(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.DayOfWeekNames names) {
        kotlin.jvm.internal.p.f((Object) names, "names");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfWeek((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, names);
    }

    public static void dayOfYear(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.dayOfYear((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void hour(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.hour((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void minute(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.minute((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void monthName(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.MonthNames names) {
        kotlin.jvm.internal.p.f((Object) names, "names");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.monthName((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, names);
    }

    public static void monthNumber(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.monthNumber((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void second(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.second((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void secondFraction(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, int value) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, value);
    }

    public static void secondFraction(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, int value, int value2) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, value, value2);
    }

    public static void time(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) format, "format");
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.time((kotlinx.datetime.format.AbstractWithTimeBuilder) abstractWithDateTimeBuilder, format);
    }

    public static void year(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.year((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, padding);
    }

    public static void yearTwoDigits(kotlinx.datetime.format.AbstractWithDateTimeBuilder abstractWithDateTimeBuilder, int value) {
        kotlinx.datetime.format.AbstractWithDateBuilder$DefaultImpls.yearTwoDigits((kotlinx.datetime.format.AbstractWithDateBuilder) abstractWithDateTimeBuilder, value);
    }
}
