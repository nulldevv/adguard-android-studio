package p149O8;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlinx.datetime.internal.dateCalculations;
import p510v7.MathJVM;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O8.b, reason: use source file name */
/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087@\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00015B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\n\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010)\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\u00020\u00128@X\u0081\u0004¢\u0006\f\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0011\u00100\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0005R\u0011\u00104\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u00066"}, m34209d2 = {"LO8/b;", "", "", "rawValue", "f", "(J)J", "", "q", "(J)Z", "p", "z", "other", "u", "(JJ)J", "thisMillis", "otherNanos", DateTokenConverter.CONVERTER_KEY, "(JJJ)J", "", "scale", "w", "(JI)J", "", "v", "(JD)J", "s", "t", "r", "o", "e", "(JJ)I", "LO8/e;", "unit", "x", "(JLO8/e;)D", "y", "(JLO8/e;)J", "n", "value", "m", "(J)LO8/e;", "storageUnit", "l", "(J)I", "getNanosecondsComponent$annotations", "()V", "nanosecondsComponent", IntegerTokenConverter.CONVERTER_KEY, "inWholeHours", "k", "inWholeSeconds", "j", "inWholeNanoseconds", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Duration2 implements Comparable<Duration2> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final long f7979i = m9336f(0);

    /* JADX INFO: renamed from: j */
    public static final long f7980j = Duration3.m9365i(4611686018427387903L);

    /* JADX INFO: renamed from: k */
    public static final long f7981k = Duration3.m9365i(-4611686018427387903L);

    /* JADX INFO: renamed from: O8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!¨\u0006\t"}, m34209d2 = {"LO8/b$a;", "", "<init>", "()V", "LO8/b;", "ZERO", "J", "a", "()J", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final long m9355a() {
            return Duration2.f7979i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m9334d(long j10, long j11, long j12) {
        long jM9370n = Duration3.m9370n(j12);
        long j13 = j11 + jM9370n;
        if (!new PrimitiveRanges3(-4611686018426L, 4611686018426L).m40797h(j13)) {
            return Duration3.m9365i(_Ranges.m40827k(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return Duration3.m9367k(Duration3.m9369m(j13) + (j12 - Duration3.m9369m(jM9370n)));
    }

    /* JADX INFO: renamed from: e */
    public static int m9335e(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics3.m34270j(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m9347s(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: f */
    public static long m9336f(long j10) {
        if (DurationJvm.m9356a()) {
            if (m9345q(j10)) {
                if (!new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m40797h(m9342n(j10))) {
                    throw new AssertionError(m9342n(j10) + " ns is out of nanoseconds range");
                }
            } else {
                if (!new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L).m40797h(m9342n(j10))) {
                    throw new AssertionError(m9342n(j10) + " ms is out of milliseconds range");
                }
                if (new PrimitiveRanges3(-4611686018426L, 4611686018426L).m40797h(m9342n(j10))) {
                    throw new AssertionError(m9342n(j10) + " ms is denormalized");
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: i */
    public static final long m9337i(long j10) {
        return m9353y(j10, DurationUnitJvm.HOURS);
    }

    /* JADX INFO: renamed from: j */
    public static final long m9338j(long j10) {
        long jM9342n = m9342n(j10);
        if (m9345q(j10)) {
            return jM9342n;
        }
        if (jM9342n > 9223372036854L) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (jM9342n < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return Duration3.m9369m(jM9342n);
    }

    /* JADX INFO: renamed from: k */
    public static final long m9339k(long j10) {
        return m9353y(j10, DurationUnitJvm.SECONDS);
    }

    /* JADX INFO: renamed from: l */
    public static final int m9340l(long j10) {
        if (m9346r(j10)) {
            return 0;
        }
        return (int) (m9344p(j10) ? Duration3.m9369m(m9342n(j10) % ((long) 1000)) : m9342n(j10) % ((long) dateCalculations.NANOS_PER_ONE));
    }

    /* JADX INFO: renamed from: m */
    public static final DurationUnitJvm m9341m(long j10) {
        return m9345q(j10) ? DurationUnitJvm.NANOSECONDS : DurationUnitJvm.MILLISECONDS;
    }

    /* JADX INFO: renamed from: n */
    public static final long m9342n(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m9343o(long j10) {
        return !m9346r(j10);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m9344p(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m9345q(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m9346r(long j10) {
        return j10 == f7980j || j10 == f7981k;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m9347s(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m9348t(long j10) {
        return j10 > 0;
    }

    /* JADX INFO: renamed from: u */
    public static final long m9349u(long j10, long j11) {
        if (m9346r(j10)) {
            if (m9343o(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m9346r(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return m9344p(j10) ? m9334d(j10, m9342n(j10), m9342n(j11)) : m9334d(j10, m9342n(j11), m9342n(j10));
        }
        long jM9342n = m9342n(j10) + m9342n(j11);
        return m9345q(j10) ? Duration3.m9368l(jM9342n) : Duration3.m9366j(jM9342n);
    }

    /* JADX INFO: renamed from: v */
    public static final long m9350v(long j10, double d10) {
        int iM39426c = MathJVM.m39426c(d10);
        if (iM39426c == d10) {
            return m9351w(j10, iM39426c);
        }
        DurationUnitJvm durationUnitJvmM9341m = m9341m(j10);
        return Duration3.m9371o(m9352x(j10, durationUnitJvmM9341m) * d10, durationUnitJvmM9341m);
    }

    /* JADX INFO: renamed from: w */
    public static final long m9351w(long j10, int i10) {
        if (m9346r(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : m9354z(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f7979i;
        }
        long jM9342n = m9342n(j10);
        long j11 = i10;
        long j12 = jM9342n * j11;
        if (!m9345q(j10)) {
            if (j12 / j11 == jM9342n) {
                return Duration3.m9365i(_Ranges.m40828l(j12, new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L)));
            }
            return MathJVM.m39425b(jM9342n) * MathJVM.m39424a(i10) > 0 ? f7980j : f7981k;
        }
        if (new PrimitiveRanges3(-2147483647L, 2147483647L).m40797h(jM9342n)) {
            return Duration3.m9367k(j12);
        }
        if (j12 / j11 == jM9342n) {
            return Duration3.m9368l(j12);
        }
        long jM9370n = Duration3.m9370n(jM9342n);
        long j13 = jM9370n * j11;
        long jM9370n2 = Duration3.m9370n((jM9342n - Duration3.m9369m(jM9370n)) * j11) + j13;
        if (j13 / j11 != jM9370n || (jM9370n2 ^ j13) < 0) {
            return MathJVM.m39425b(jM9342n) * MathJVM.m39424a(i10) > 0 ? f7980j : f7981k;
        }
        return Duration3.m9365i(_Ranges.m40828l(jM9370n2, new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: x */
    public static final double m9352x(long j10, DurationUnitJvm unit) {
        Intrinsics3.m34267g(unit, "unit");
        if (j10 == f7980j) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f7981k) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitJvm2.m9374a(m9342n(j10), m9341m(j10), unit);
    }

    /* JADX INFO: renamed from: y */
    public static final long m9353y(long j10, DurationUnitJvm unit) {
        Intrinsics3.m34267g(unit, "unit");
        if (j10 == f7980j) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j10 == f7981k) {
            return Long.MIN_VALUE;
        }
        return DurationUnitJvm2.m9375b(m9342n(j10), m9341m(j10), unit);
    }

    /* JADX INFO: renamed from: z */
    public static final long m9354z(long j10) {
        return Duration3.m9364h(-m9342n(j10), ((int) j10) & 1);
    }
}
