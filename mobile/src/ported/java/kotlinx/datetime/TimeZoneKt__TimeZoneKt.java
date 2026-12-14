package kotlinx.datetime;

/** TimeZone.kt */
final class TimeZoneKt__TimeZoneKt {
    private TimeZoneKt__TimeZoneKt() {}

    public static void ZoneOffset$annotations() {

    }

    public static final kotlinx.datetime.UtcOffset offsetIn(kotlinx.datetime.Instant instant, kotlinx.datetime.TimeZone timeZone) {
        kotlin.jvm.internal.p.g((Object) instant, "<this>");
        kotlin.jvm.internal.p.g((Object) timeZone, "timeZone");
        return kotlinx.datetime.TimeZoneKt.offsetAt(timeZone, instant);
    }
}
