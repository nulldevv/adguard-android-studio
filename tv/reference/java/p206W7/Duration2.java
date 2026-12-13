package p206W7;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlinx.datetime.internal.dateCalculations;
import p034D6.MathJVM;
import p070H6.PrimitiveRanges3;
import p070H6._Ranges;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W7.b, reason: use source file name */
/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087@\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00015B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\n\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010)\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\u00020\u00128@X\u0081\u0004¢\u0006\f\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0011\u00100\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0005R\u0011\u00104\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u00066"}, m19802d2 = {"LW7/b;", "", "", "rawValue", "g", "(J)J", "", "q", "(J)Z", "p", "z", "other", "u", "(JJ)J", "thisMillis", "otherNanos", "e", "(JJJ)J", "", "scale", "w", "(JI)J", "", "v", "(JD)J", "s", "t", "r", "o", "f", "(JJ)I", "LW7/e;", "unit", "x", "(JLW7/e;)D", "y", "(JLW7/e;)J", "n", "value", "m", "(J)LW7/e;", "storageUnit", "l", "(J)I", "getNanosecondsComponent$annotations", "()V", "nanosecondsComponent", IntegerTokenConverter.CONVERTER_KEY, "inWholeHours", "k", "inWholeSeconds", "j", "inWholeNanoseconds", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Duration2 implements Comparable<Duration2> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final long f6149i = m7402g(0);

    /* JADX INFO: renamed from: j */
    public static final long f6150j = Duration3.m7431i(4611686018427387903L);

    /* JADX INFO: renamed from: k */
    public static final long f6151k = Duration3.m7431i(-4611686018427387903L);

    /* JADX INFO: renamed from: W7.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!¨\u0006\t"}, m19802d2 = {"LW7/b$a;", "", "<init>", "()V", "LW7/b;", "ZERO", "J", "a", "()J", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final long m7421a() {
            return Duration2.f6149i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final long m7400e(long j9, long j10, long j11) {
        long jM7436n = Duration3.m7436n(j11);
        long j12 = j10 + jM7436n;
        if (!new PrimitiveRanges3(-4611686018426L, 4611686018426L).m2259h(j12)) {
            return Duration3.m7431i(_Ranges.m2286j(j12, -4611686018427387903L, 4611686018427387903L));
        }
        return Duration3.m7433k(Duration3.m7435m(j12) + (j11 - Duration3.m7435m(jM7436n)));
    }

    /* JADX INFO: renamed from: f */
    public static int m7401f(long j9, long j10) {
        long j11 = j9 ^ j10;
        if (j11 < 0 || (((int) j11) & 1) == 0) {
            return Intrinsics.m19862i(j9, j10);
        }
        int i9 = (((int) j9) & 1) - (((int) j10) & 1);
        return m7413s(j9) ? -i9 : i9;
    }

    /* JADX INFO: renamed from: g */
    public static long m7402g(long j9) {
        if (DurationJvm.m7422a()) {
            if (m7411q(j9)) {
                if (!new PrimitiveRanges3(-4611686018426999999L, 4611686018426999999L).m2259h(m7408n(j9))) {
                    throw new AssertionError(m7408n(j9) + " ns is out of nanoseconds range");
                }
            } else {
                if (!new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L).m2259h(m7408n(j9))) {
                    throw new AssertionError(m7408n(j9) + " ms is out of milliseconds range");
                }
                if (new PrimitiveRanges3(-4611686018426L, 4611686018426L).m2259h(m7408n(j9))) {
                    throw new AssertionError(m7408n(j9) + " ms is denormalized");
                }
            }
        }
        return j9;
    }

    /* JADX INFO: renamed from: i */
    public static final long m7403i(long j9) {
        return m7419y(j9, DurationUnitJvm.HOURS);
    }

    /* JADX INFO: renamed from: j */
    public static final long m7404j(long j9) {
        long jM7408n = m7408n(j9);
        if (m7411q(j9)) {
            return jM7408n;
        }
        if (jM7408n > 9223372036854L) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (jM7408n < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return Duration3.m7435m(jM7408n);
    }

    /* JADX INFO: renamed from: k */
    public static final long m7405k(long j9) {
        return m7419y(j9, DurationUnitJvm.SECONDS);
    }

    /* JADX INFO: renamed from: l */
    public static final int m7406l(long j9) {
        if (m7412r(j9)) {
            return 0;
        }
        return (int) (m7410p(j9) ? Duration3.m7435m(m7408n(j9) % ((long) 1000)) : m7408n(j9) % ((long) dateCalculations.NANOS_PER_ONE));
    }

    /* JADX INFO: renamed from: m */
    public static final DurationUnitJvm m7407m(long j9) {
        return m7411q(j9) ? DurationUnitJvm.NANOSECONDS : DurationUnitJvm.MILLISECONDS;
    }

    /* JADX INFO: renamed from: n */
    public static final long m7408n(long j9) {
        return j9 >> 1;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m7409o(long j9) {
        return !m7412r(j9);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m7410p(long j9) {
        return (((int) j9) & 1) == 1;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m7411q(long j9) {
        return (((int) j9) & 1) == 0;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m7412r(long j9) {
        return j9 == f6150j || j9 == f6151k;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m7413s(long j9) {
        return j9 < 0;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m7414t(long j9) {
        return j9 > 0;
    }

    /* JADX INFO: renamed from: u */
    public static final long m7415u(long j9, long j10) {
        if (m7412r(j9)) {
            if (m7409o(j10) || (j10 ^ j9) >= 0) {
                return j9;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m7412r(j10)) {
            return j10;
        }
        if ((((int) j9) & 1) != (((int) j10) & 1)) {
            return m7410p(j9) ? m7400e(j9, m7408n(j9), m7408n(j10)) : m7400e(j9, m7408n(j10), m7408n(j9));
        }
        long jM7408n = m7408n(j9) + m7408n(j10);
        return m7411q(j9) ? Duration3.m7434l(jM7408n) : Duration3.m7432j(jM7408n);
    }

    /* JADX INFO: renamed from: v */
    public static final long m7416v(long j9, double d9) {
        int iM811c = MathJVM.m811c(d9);
        if (iM811c == d9) {
            return m7417w(j9, iM811c);
        }
        DurationUnitJvm durationUnitJvmM7407m = m7407m(j9);
        return Duration3.m7437o(m7418x(j9, durationUnitJvmM7407m) * d9, durationUnitJvmM7407m);
    }

    /* JADX INFO: renamed from: w */
    public static final long m7417w(long j9, int i9) {
        if (m7412r(j9)) {
            if (i9 != 0) {
                return i9 > 0 ? j9 : m7420z(j9);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i9 == 0) {
            return f6149i;
        }
        long jM7408n = m7408n(j9);
        long j10 = i9;
        long j11 = jM7408n * j10;
        if (!m7411q(j9)) {
            if (j11 / j10 == jM7408n) {
                return Duration3.m7431i(_Ranges.m2287k(j11, new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L)));
            }
            return MathJVM.m810b(jM7408n) * MathJVM.m809a(i9) > 0 ? f6150j : f6151k;
        }
        if (new PrimitiveRanges3(-2147483647L, 2147483647L).m2259h(jM7408n)) {
            return Duration3.m7433k(j11);
        }
        if (j11 / j10 == jM7408n) {
            return Duration3.m7434l(j11);
        }
        long jM7436n = Duration3.m7436n(jM7408n);
        long j12 = jM7436n * j10;
        long jM7436n2 = Duration3.m7436n((jM7408n - Duration3.m7435m(jM7436n)) * j10) + j12;
        if (j12 / j10 != jM7436n || (jM7436n2 ^ j12) < 0) {
            return MathJVM.m810b(jM7408n) * MathJVM.m809a(i9) > 0 ? f6150j : f6151k;
        }
        return Duration3.m7431i(_Ranges.m2287k(jM7436n2, new PrimitiveRanges3(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: x */
    public static final double m7418x(long j9, DurationUnitJvm unit) {
        Intrinsics.m19859f(unit, "unit");
        if (j9 == f6150j) {
            return Double.POSITIVE_INFINITY;
        }
        if (j9 == f6151k) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitJvm2.m7440a(m7408n(j9), m7407m(j9), unit);
    }

    /* JADX INFO: renamed from: y */
    public static final long m7419y(long j9, DurationUnitJvm unit) {
        Intrinsics.m19859f(unit, "unit");
        if (j9 == f6150j) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j9 == f6151k) {
            return Long.MIN_VALUE;
        }
        return DurationUnitJvm2.m7441b(m7408n(j9), m7407m(j9), unit);
    }

    /* JADX INFO: renamed from: z */
    public static final long m7420z(long j9) {
        return Duration3.m7430h(-m7408n(j9), ((int) j9) & 1);
    }
}
