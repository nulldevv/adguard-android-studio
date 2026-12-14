package kotlinx.datetime;

/** Clock.kt */
public final class ClockKt {
    private ClockKt() {}

    public static final kotlinx.datetime.Clock asClock(O8.h item, kotlinx.datetime.Instant origin) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) origin, "origin");
        kotlinx.datetime.ClockKt$asClock$1 item2 = new kotlinx.datetime.ClockKt$asClock$1(item, origin);
        return item2;
    }

    public static final O8.h$a asTimeSource(kotlinx.datetime.Clock clock) {
        kotlin.jvm.internal.p.g((Object) clock, "<this>");
        kotlinx.datetime.ClockKt$asTimeSource$1 item = new kotlinx.datetime.ClockKt$asTimeSource$1(clock);
        return item;
    }

    public static final kotlinx.datetime.LocalDate todayAt(kotlinx.datetime.Clock clock, kotlinx.datetime.TimeZone timeZone) {
        kotlin.jvm.internal.p.g((Object) clock, "<this>");
        kotlin.jvm.internal.p.g((Object) timeZone, "timeZone");
        return kotlinx.datetime.ClockKt.todayIn(clock, timeZone);
    }

    public static final kotlinx.datetime.LocalDate todayIn(kotlinx.datetime.Clock clock, kotlinx.datetime.TimeZone timeZone) {
        kotlin.jvm.internal.p.g((Object) clock, "<this>");
        kotlin.jvm.internal.p.g((Object) timeZone, "timeZone");
        kotlinx.datetime.Instant instant = clock.now();
        kotlinx.datetime.LocalDateTime localDateTime = kotlinx.datetime.TimeZoneKt.toLocalDateTime(instant, timeZone);
        return localDateTime.getDate();
    }
}
