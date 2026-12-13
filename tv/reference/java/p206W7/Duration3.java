package p206W7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlinx.datetime.internal.dateCalculations;
import p034D6.MathJVM;
import p070H6.PrimitiveRanges3;
import p070H6._Ranges;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W7.d, reason: use source file name */
/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000e\u001a\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u000e\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, m19802d2 = {"", "LW7/e;", "unit", "LW7/b;", "p", "(ILW7/e;)J", "", "q", "(JLW7/e;)J", "", "o", "(DLW7/e;)J", "nanos", "n", "(J)J", "millis", "m", "normalNanos", "k", "normalMillis", IntegerTokenConverter.CONVERTER_KEY, "normalValue", "unitDiscriminator", "h", "(JI)J", "l", "j", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Duration3 {
    /* JADX INFO: renamed from: h */
    public static final long m7430h(long j9, int i9) {
        return Duration2.m7402g((j9 << 1) + ((long) i9));
    }

    /* JADX INFO: renamed from: i */
    public static final long m7431i(long j9) {
        return Duration2.m7402g((j9 << 1) + 1);
    }

    /* JADX INFO: renamed from: j */
    public static final long m7432j(long j9) {
        return new PrimitiveRanges3(-4611686018426L, 4611686018426L).m2259h(j9) ? m7433k(m7435m(j9)) : m7431i(_Ranges.m2286j(j9, -4611686018427387903L, 4611686018427387903L));
    }

    /* JADX INFO: renamed from: k */
    public static final long m7433k(long j9) {
        return Duration2.m7402g(j9 << 1);
    }

    /* JADX INFO: renamed from: l */
    public static final long m7434l(long j9) {
        return new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m2259h(j9) ? m7433k(j9) : m7431i(m7436n(j9));
    }

    /* JADX INFO: renamed from: m */
    public static final long m7435m(long j9) {
        return j9 * ((long) dateCalculations.NANOS_PER_MILLI);
    }

    /* JADX INFO: renamed from: n */
    public static final long m7436n(long j9) {
        return j9 / ((long) dateCalculations.NANOS_PER_MILLI);
    }

    /* JADX INFO: renamed from: o */
    public static final long m7437o(double d9, DurationUnitJvm unit) {
        Intrinsics.m19859f(unit, "unit");
        double dM7440a = DurationUnitJvm2.m7440a(d9, unit, DurationUnitJvm.NANOSECONDS);
        if (!(!Double.isNaN(dM7440a))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jM813e = MathJVM.m813e(dM7440a);
        return new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m2259h(jM813e) ? m7433k(jM813e) : m7432j(MathJVM.m813e(DurationUnitJvm2.m7440a(d9, unit, DurationUnitJvm.MILLISECONDS)));
    }

    /* JADX INFO: renamed from: p */
    public static final long m7438p(int i9, DurationUnitJvm unit) {
        Intrinsics.m19859f(unit, "unit");
        return unit.compareTo(DurationUnitJvm.SECONDS) <= 0 ? m7433k(DurationUnitJvm2.m7442c(i9, unit, DurationUnitJvm.NANOSECONDS)) : m7439q(i9, unit);
    }

    /* JADX INFO: renamed from: q */
    public static final long m7439q(long j9, DurationUnitJvm unit) {
        Intrinsics.m19859f(unit, "unit");
        DurationUnitJvm durationUnitJvm = DurationUnitJvm.NANOSECONDS;
        long jM7442c = DurationUnitJvm2.m7442c(4611686018426999999L, durationUnitJvm, unit);
        return new PrimitiveRanges3(-jM7442c, jM7442c).m2259h(j9) ? m7433k(DurationUnitJvm2.m7442c(j9, unit, durationUnitJvm)) : m7431i(_Ranges.m2286j(DurationUnitJvm2.m7441b(j9, unit, DurationUnitJvm.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }
}
