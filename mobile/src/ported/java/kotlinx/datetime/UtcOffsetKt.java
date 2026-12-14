package kotlinx.datetime;

/** UtcOffset.kt */
public final class UtcOffsetKt {
    private UtcOffsetKt() {}

    public static final kotlinx.datetime.UtcOffset UtcOffset() {
        kotlinx.datetime.UtcOffset$Companion companion = kotlinx.datetime.UtcOffset.Companion;
        return companion.getZERO();
    }

    public static final kotlinx.datetime.FixedOffsetTimeZone asTimeZone(kotlinx.datetime.UtcOffset utcOffset) {
        kotlin.jvm.internal.p.g((Object) utcOffset, "<this>");
        return new kotlinx.datetime.FixedOffsetTimeZone(utcOffset);
    }

    public static final String format(kotlinx.datetime.UtcOffset utcOffset, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.g((Object) utcOffset, "<this>");
        kotlin.jvm.internal.p.g((Object) format, "format");
        return format.format((Object) utcOffset);
    }

    public static final kotlinx.datetime.format.DateTimeFormat getIsoUtcOffsetFormat() {
        kotlinx.datetime.UtcOffset$Formats formats = kotlinx.datetime.UtcOffset$Formats.INSTANCE;
        return formats.getISO();
    }
}
