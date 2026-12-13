package kotlinx.datetime;

import ch.qos.logback.core.CoreConstants;
import p149O8.Duration2;
import p149O8.TimeSource2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u000bH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u001e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m34209d2 = {"Lkotlinx/datetime/InstantTimeMark;", "LO8/a;", "Lkotlinx/datetime/Instant;", "instant", "Lkotlinx/datetime/Clock;", "clock", "<init>", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Clock;)V", "", "isSaturated", "(Lkotlinx/datetime/Instant;)Z", "LO8/b;", "duration", "saturatingAdd-HG0u8IE", "(Lkotlinx/datetime/Instant;J)Lkotlinx/datetime/Instant;", "saturatingAdd", "instant1", "instant2", "saturatingDiff-3nIYWDw", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;)J", "saturatingDiff", "elapsedNow-UwyO8pc", "()J", "elapsedNow", "plus-LRDsOJo", "(J)LO8/a;", "plus", "minus-LRDsOJo", "minus", "other", "minus-5sfh64U", "(LO8/a;)J", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/Clock;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
final class InstantTimeMark implements TimeSource2 {
    private final Clock clock;
    private final Instant instant;

    public InstantTimeMark(Instant instant, Clock clock) {
        Intrinsics3.m34267g(instant, "instant");
        Intrinsics3.m34267g(clock, "clock");
        this.instant = instant;
        this.clock = clock;
    }

    private final boolean isSaturated(Instant instant) {
        Instant.Companion companion = Instant.INSTANCE;
        return Intrinsics3.m34262b(instant, companion.getMAX$kotlinx_datetime()) || Intrinsics3.m34262b(instant, companion.getMIN$kotlinx_datetime());
    }

    /* JADX INFO: renamed from: saturatingAdd-HG0u8IE, reason: not valid java name */
    private final Instant m41023saturatingAddHG0u8IE(Instant instant, long j10) {
        if (!isSaturated(instant)) {
            return instant.m41022plusLRDsOJo(j10);
        }
        if (!Duration2.m9346r(j10) || Duration2.m9348t(j10) == Instant3.isDistantFuture(instant)) {
            return instant;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    /* JADX INFO: renamed from: saturatingDiff-3nIYWDw, reason: not valid java name */
    private final long m41024saturatingDiff3nIYWDw(Instant instant1, Instant instant2) {
        if (Intrinsics3.m34262b(instant1, instant2)) {
            return Duration2.INSTANCE.m9355a();
        }
        return (isSaturated(instant1) || isSaturated(instant2)) ? Duration2.m9350v(instant1.m41020minus5sfh64U(instant2), Double.POSITIVE_INFINITY) : instant1.m41020minus5sfh64U(instant2);
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeSource2 timeSource2) {
        return TimeSource2.a.m9330a(this, timeSource2);
    }

    @Override // p149O8.TimeSource3
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    public long mo40891elapsedNowUwyO8pc() {
        return m41024saturatingDiff3nIYWDw(this.clock.now(), this.instant);
    }

    public boolean equals(Object other) {
        if (other instanceof InstantTimeMark) {
            InstantTimeMark instantTimeMark = (InstantTimeMark) other;
            if (Intrinsics3.m34262b(this.clock, instantTimeMark.clock) && Intrinsics3.m34262b(this.instant, instantTimeMark.instant)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasNotPassedNow() {
        return TimeSource2.a.m9331b(this);
    }

    public boolean hasPassedNow() {
        return TimeSource2.a.m9332c(this);
    }

    public int hashCode() {
        return this.instant.hashCode();
    }

    @Override // p149O8.TimeSource2
    /* JADX INFO: renamed from: minus-5sfh64U, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo40890minusUwyO8pc(TimeSource2 other) {
        Intrinsics3.m34267g(other, "other");
        if (other instanceof InstantTimeMark) {
            InstantTimeMark instantTimeMark = (InstantTimeMark) other;
            if (Intrinsics3.m34262b(instantTimeMark.clock, this.clock)) {
                return m41024saturatingDiff3nIYWDw(this.instant, instantTimeMark.instant);
            }
        }
        throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
    }

    public String toString() {
        return "InstantTimeMark(" + this.instant + ", " + this.clock + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name and merged with bridge method [inline-methods] */
    public TimeSource2 m41027minusLRDsOJo(long duration) {
        return new InstantTimeMark(m41023saturatingAddHG0u8IE(this.instant, Duration2.m9354z(duration)), this.clock);
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name and merged with bridge method [inline-methods] */
    public TimeSource2 m41029plusLRDsOJo(long duration) {
        return new InstantTimeMark(m41023saturatingAddHG0u8IE(this.instant, duration), this.clock);
    }
}
