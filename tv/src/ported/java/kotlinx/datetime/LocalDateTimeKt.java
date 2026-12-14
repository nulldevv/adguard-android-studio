package kotlinx.datetime;

/** LocalDateTime.kt */
public final class LocalDateTimeKt {
    private LocalDateTimeKt() {}

    public static final String format(kotlinx.datetime.LocalDateTime localDateTime, kotlinx.datetime.format.DateTimeFormat format) {
        kotlin.jvm.internal.p.f((Object) localDateTime, "<this>");
        kotlin.jvm.internal.p.f((Object) format, "format");
        return format.format((Object) localDateTime);
    }

    public static final kotlinx.datetime.format.DateTimeFormat getIsoDateTimeFormat() {
        kotlinx.datetime.LocalDateTime$Formats formats = kotlinx.datetime.LocalDateTime$Formats.INSTANCE;
        return formats.getISO();
    }

    public static final kotlinx.datetime.LocalDateTime toLocalDateTime(String text) {
        kotlin.jvm.internal.p.f((Object) text, "<this>");
        kotlinx.datetime.LocalDateTime$Companion companion = kotlinx.datetime.LocalDateTime.Companion;
        return kotlinx.datetime.LocalDateTime$Companion.parse$default(companion, (CharSequence) text, (kotlinx.datetime.format.DateTimeFormat) null, 2, (Object) null);
    }
}
