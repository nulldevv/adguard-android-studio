package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public final class AbstractWithOffsetBuilder$DefaultImpls {
    private AbstractWithOffsetBuilder$DefaultImpls() {}

    public static void offset(kotlinx.datetime.format.AbstractWithOffsetBuilder abstractWithOffsetBuilder, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) format, "format");
        boolean flag = format instanceof kotlinx.datetime.format.UtcOffsetFormat;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.UtcOffsetFormat utcOffsetFormat = (kotlinx.datetime.format.UtcOffsetFormat) format;
        kotlinx.datetime.internal.format.CachedFormatStructure cachedFormatStructure = utcOffsetFormat.getActualFormat();
        abstractWithOffsetBuilder.addFormatStructureForOffset((kotlinx.datetime.internal.format.FormatStructure) cachedFormatStructure);
    }

    public static void offsetHours(kotlinx.datetime.format.AbstractWithOffsetBuilder abstractWithOffsetBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.g((Object) padding, "padding");
        kotlinx.datetime.format.UtcOffsetWholeHoursDirective utcOffsetWholeHoursDirective = new kotlinx.datetime.format.UtcOffsetWholeHoursDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) utcOffsetWholeHoursDirective);
        kotlinx.datetime.internal.format.SignedFormatStructure signedFormatStructure = new kotlinx.datetime.internal.format.SignedFormatStructure((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure, true);
        abstractWithOffsetBuilder.addFormatStructureForOffset((kotlinx.datetime.internal.format.FormatStructure) signedFormatStructure);
    }

    public static void offsetMinutesOfHour(kotlinx.datetime.format.AbstractWithOffsetBuilder abstractWithOffsetBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.g((Object) padding, "padding");
        kotlinx.datetime.format.UtcOffsetMinuteOfHourDirective utcOffsetMinuteOfHourDirective = new kotlinx.datetime.format.UtcOffsetMinuteOfHourDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) utcOffsetMinuteOfHourDirective);
        abstractWithOffsetBuilder.addFormatStructureForOffset((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static void offsetSecondsOfMinute(kotlinx.datetime.format.AbstractWithOffsetBuilder abstractWithOffsetBuilder, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.g((Object) padding, "padding");
        kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective utcOffsetSecondOfMinuteDirective = new kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective(padding);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) utcOffsetSecondOfMinuteDirective);
        abstractWithOffsetBuilder.addFormatStructureForOffset((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }
}
