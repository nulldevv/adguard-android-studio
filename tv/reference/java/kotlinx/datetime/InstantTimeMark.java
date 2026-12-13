package kotlinx.datetime;

import ch.qos.logback.core.CoreConstants;
import p206W7.Duration2;
import p206W7.TimeSource2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u000bH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u001e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m19802d2 = {"Lkotlinx/datetime/InstantTimeMark;", "LW7/a;", "Lkotlinx/datetime/Instant;", "instant", "Lkotlinx/datetime/Clock;", "clock", "<init>", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Clock;)V", "", "isSaturated", "(Lkotlinx/datetime/Instant;)Z", "LW7/b;", "duration", "saturatingAdd-HG0u8IE", "(Lkotlinx/datetime/Instant;J)Lkotlinx/datetime/Instant;", "saturatingAdd", "instant1", "instant2", "saturatingDiff-3nIYWDw", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;)J", "saturatingDiff", "elapsedNow-UwyO8pc", "()J", "elapsedNow", "plus-LRDsOJo", "(J)LW7/a;", "plus", "minus-LRDsOJo", "minus", "other", "minus-5sfh64U", "(LW7/a;)J", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/Clock;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
final class InstantTimeMark implements TimeSource2 {
    private final Clock clock;
    private final Instant instant;

    public InstantTimeMark(Instant instant, Clock clock) {
        Intrinsics.m19859f(instant, "instant");
        Intrinsics.m19859f(clock, "clock");
        this.instant = instant;
        this.clock = clock;
    }

    private final boolean isSaturated(Instant instant) {
        Instant.Companion companion = Instant.INSTANCE;
        return Intrinsics.m19854a(instant, companion.getMAX$kotlinx_datetime()) || Intrinsics.m19854a(instant, companion.getMIN$kotlinx_datetime());
    }

    /* JADX INFO: renamed from: saturatingAdd-HG0u8IE, reason: not valid java name */
    private final Instant m26548saturatingAddHG0u8IE(Instant instant, long j9) {
        if (!isSaturated(instant)) {
            return instant.m26547plusLRDsOJo(j9);
        }
        if (!Duration2.m7412r(j9) || Duration2.m7414t(j9) == Instant3.isDistantFuture(instant)) {
            return instant;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    /* JADX INFO: renamed from: saturatingDiff-3nIYWDw, reason: not valid java name */
    private final long m26549saturatingDiff3nIYWDw(Instant instant1, Instant instant2) {
        if (Intrinsics.m19854a(instant1, instant2)) {
            return Duration2.INSTANCE.m7421a();
        }
        return (isSaturated(instant1) || isSaturated(instant2)) ? Duration2.m7416v(instant1.m26545minus5sfh64U(instant2), Double.POSITIVE_INFINITY) : instant1.m26545minus5sfh64U(instant2);
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeSource2 timeSource2) {
        return TimeSource2.a.m7396a(this, timeSource2);
    }

    @Override // p206W7.TimeSource3
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    public long mo26416elapsedNowUwyO8pc() {
        return m26549saturatingDiff3nIYWDw(this.clock.now(), this.instant);
    }

    public boolean equals(Object other) {
        if (other instanceof InstantTimeMark) {
            InstantTimeMark instantTimeMark = (InstantTimeMark) other;
            if (Intrinsics.m19854a(this.clock, instantTimeMark.clock) && Intrinsics.m19854a(this.instant, instantTimeMark.instant)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasNotPassedNow() {
        return TimeSource2.a.m7397b(this);
    }

    public boolean hasPassedNow() {
        return TimeSource2.a.m7398c(this);
    }

    public int hashCode() {
        return this.instant.hashCode();
    }

    @Override // p206W7.TimeSource2
    /* JADX INFO: renamed from: minus-5sfh64U, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo26415minusUwyO8pc(TimeSource2 other) {
        Intrinsics.m19859f(other, "other");
        if (other instanceof InstantTimeMark) {
            InstantTimeMark instantTimeMark = (InstantTimeMark) other;
            if (Intrinsics.m19854a(instantTimeMark.clock, this.clock)) {
                return m26549saturatingDiff3nIYWDw(this.instant, instantTimeMark.instant);
            }
        }
        throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
    }

    public String toString() {
        return "InstantTimeMark(" + this.instant + ", " + this.clock + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name and merged with bridge method [inline-methods] */
    public TimeSource2 m26552minusLRDsOJo(long duration) {
        return new InstantTimeMark(m26548saturatingAddHG0u8IE(this.instant, Duration2.m7420z(duration)), this.clock);
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name and merged with bridge method [inline-methods] */
    public TimeSource2 m26554plusLRDsOJo(long duration) {
        return new InstantTimeMark(m26548saturatingAddHG0u8IE(this.instant, duration), this.clock);
    }
}
