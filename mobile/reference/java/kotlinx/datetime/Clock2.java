package kotlinx.datetime;

import p149O8.TimeSource2;
import p149O8.TimeSource3;
import p149O8.TimeSource4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.ClockKt, reason: use source file name */
/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/Clock;", "Lkotlinx/datetime/TimeZone;", "timeZone", "Lkotlinx/datetime/LocalDate;", "todayIn", "(Lkotlinx/datetime/Clock;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/LocalDate;", "LO8/h$a;", "asTimeSource", "(Lkotlinx/datetime/Clock;)LO8/h$a;", "LO8/h;", "Lkotlinx/datetime/Instant;", "origin", "asClock", "(LO8/h;Lkotlinx/datetime/Instant;)Lkotlinx/datetime/Clock;", "todayAt", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Clock2 {
    public static final Clock asClock(TimeSource4 timeSource4, Instant origin) {
        Intrinsics3.m34267g(timeSource4, "<this>");
        Intrinsics3.m34267g(origin, "origin");
        return new Clock(timeSource4, origin) { // from class: kotlinx.datetime.ClockKt.asClock.1
            final /* synthetic */ Instant $origin;
            private final TimeSource3 startMark;

            {
                this.$origin = origin;
                this.startMark = timeSource4.markNow();
            }

            @Override // kotlinx.datetime.Clock
            public Instant now() {
                return this.$origin.m41022plusLRDsOJo(this.startMark.mo40891elapsedNowUwyO8pc());
            }
        };
    }

    public static final TimeSource4.a asTimeSource(final Clock clock) {
        Intrinsics3.m34267g(clock, "<this>");
        return new TimeSource4.a() { // from class: kotlinx.datetime.ClockKt.asTimeSource.1
            @Override // p149O8.TimeSource4
            public TimeSource2 markNow() {
                return new InstantTimeMark(clock.now(), clock);
            }
        };
    }

    public static final LocalDate todayAt(Clock clock, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(clock, "<this>");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return todayIn(clock, timeZone);
    }

    public static final LocalDate todayIn(Clock clock, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(clock, "<this>");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return TimeZoneKt.toLocalDateTime(clock.now(), timeZone).getDate();
    }
}
