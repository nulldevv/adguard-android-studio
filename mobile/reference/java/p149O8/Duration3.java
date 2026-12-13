package p149O8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlinx.datetime.internal.dateCalculations;
import p510v7.MathJVM;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O8.d, reason: use source file name */
/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000e\u001a\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u000e\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, m34209d2 = {"", "LO8/e;", "unit", "LO8/b;", "p", "(ILO8/e;)J", "", "q", "(JLO8/e;)J", "", "o", "(DLO8/e;)J", "nanos", "n", "(J)J", "millis", "m", "normalNanos", "k", "normalMillis", IntegerTokenConverter.CONVERTER_KEY, "normalValue", "unitDiscriminator", "h", "(JI)J", "l", "j", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Duration3 {
    /* JADX INFO: renamed from: h */
    public static final long m9364h(long j10, int i10) {
        return Duration2.m9336f((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: renamed from: i */
    public static final long m9365i(long j10) {
        return Duration2.m9336f((j10 << 1) + 1);
    }

    /* JADX INFO: renamed from: j */
    public static final long m9366j(long j10) {
        return new PrimitiveRanges3(-4611686018426L, 4611686018426L).m40797h(j10) ? m9367k(m9369m(j10)) : m9365i(_Ranges.m40827k(j10, -4611686018427387903L, 4611686018427387903L));
    }

    /* JADX INFO: renamed from: k */
    public static final long m9367k(long j10) {
        return Duration2.m9336f(j10 << 1);
    }

    /* JADX INFO: renamed from: l */
    public static final long m9368l(long j10) {
        return new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m40797h(j10) ? m9367k(j10) : m9365i(m9370n(j10));
    }

    /* JADX INFO: renamed from: m */
    public static final long m9369m(long j10) {
        return j10 * ((long) dateCalculations.NANOS_PER_MILLI);
    }

    /* JADX INFO: renamed from: n */
    public static final long m9370n(long j10) {
        return j10 / ((long) dateCalculations.NANOS_PER_MILLI);
    }

    /* JADX INFO: renamed from: o */
    public static final long m9371o(double d10, DurationUnitJvm unit) {
        Intrinsics3.m34267g(unit, "unit");
        double dM9374a = DurationUnitJvm2.m9374a(d10, unit, DurationUnitJvm.NANOSECONDS);
        if (!(!Double.isNaN(dM9374a))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jM39428e = MathJVM.m39428e(dM9374a);
        return new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m40797h(jM39428e) ? m9367k(jM39428e) : m9366j(MathJVM.m39428e(DurationUnitJvm2.m9374a(d10, unit, DurationUnitJvm.MILLISECONDS)));
    }

    /* JADX INFO: renamed from: p */
    public static final long m9372p(int i10, DurationUnitJvm unit) {
        Intrinsics3.m34267g(unit, "unit");
        return unit.compareTo(DurationUnitJvm.SECONDS) <= 0 ? m9367k(DurationUnitJvm2.m9376c(i10, unit, DurationUnitJvm.NANOSECONDS)) : m9373q(i10, unit);
    }

    /* JADX INFO: renamed from: q */
    public static final long m9373q(long j10, DurationUnitJvm unit) {
        Intrinsics3.m34267g(unit, "unit");
        DurationUnitJvm durationUnitJvm = DurationUnitJvm.NANOSECONDS;
        long jM9376c = DurationUnitJvm2.m9376c(4611686018426999999L, durationUnitJvm, unit);
        return new PrimitiveRanges3(-jM9376c, jM9376c).m40797h(j10) ? m9367k(DurationUnitJvm2.m9376c(j10, unit, durationUnitJvm)) : m9365i(_Ranges.m40827k(DurationUnitJvm2.m9375b(j10, unit, DurationUnitJvm.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
