package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public final class AbstractWithTimeBuilder$DefaultImpls {
    private AbstractWithTimeBuilder$DefaultImpls() {}

    public static void amPmHour(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.AmPmHourDirective amPmHourDirective = new kotlinx.datetime.format.AmPmHourDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) amPmHourDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void amPmMarker(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, String am, String pm) {
        kotlin.jvm.internal.p.f((Object) am, "am");
        kotlin.jvm.internal.p.f((Object) pm, "pm");
        kotlinx.datetime.format.AmPmMarkerDirective amPmMarkerDirective = new kotlinx.datetime.format.AmPmMarkerDirective(am, pm);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) amPmMarkerDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void hour(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.HourDirective hourDirective = new kotlinx.datetime.format.HourDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) hourDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void minute(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.MinuteDirective minuteDirective = new kotlinx.datetime.format.MinuteDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) minuteDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void second(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.f((Object) padding, "padding");
        kotlinx.datetime.format.SecondDirective secondDirective = new kotlinx.datetime.format.SecondDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) secondDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void secondFraction(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, int value) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.secondFraction((kotlinx.datetime.format.DateTimeFormatBuilder$WithTime) abstractWithTimeBuilder, value);
    }

    public static void secondFraction(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, int value, int value2) {
        kotlinx.datetime.format.FractionalSecondDirective fractionalSecondDirective = new kotlinx.datetime.format.FractionalSecondDirective(value, value2, (java.util.List) null, 4, (kotlin.jvm.internal.h) null);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) fractionalSecondDirective);
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void time(kotlinx.datetime.format.AbstractWithTimeBuilder abstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.LocalTimeFormat;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.LocalTimeFormat localTimeFormat = (kotlinx.datetime.format.LocalTimeFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = localTimeFormat.getActualFormat();
        abstractWithTimeBuilder.addFormatStructureForTime((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure);
    }
}
