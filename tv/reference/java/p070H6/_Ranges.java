package p070H6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H6.n, reason: use source file name */
/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000e\u001a\u00020\r*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0006H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0012\u001a\u0019\u0010\u001a\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0014\u001a!\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\u001f\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010\"\u001a\u00020!*\u00020!2\u0006\u0010\u0010\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020!¢\u0006\u0004\b\"\u0010#\u001a1\u0010(\u001a\u00028\u0000\"\u000e\b\u0000\u0010%*\b\u0012\u0004\u0012\u00028\u00000$*\u00028\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0007¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010+\u001a\u00020\u0006*\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060*¢\u0006\u0004\b+\u0010,¨\u0006-"}, m19802d2 = {"", "to", "LH6/f;", "m", "(II)LH6/f;", "LH6/i;", "", "step", "n", "(LH6/i;J)LH6/i;", "LH6/h;", "o", "(II)LH6/h;", "LH6/k;", "p", "(JJ)LH6/k;", "minimumValue", "c", "(II)I", DateTokenConverter.CONVERTER_KEY, "(JJ)J", "", "b", "(FF)F", "maximumValue", "e", "f", IntegerTokenConverter.CONVERTER_KEY, "(III)I", "j", "(JJJ)J", "h", "(FFF)F", "", "g", "(DDD)D", "", "T", "LH6/d;", "range", "l", "(Ljava/lang/Comparable;LH6/d;)Ljava/lang/Comparable;", "LH6/e;", "k", "(JLH6/e;)J", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/ranges/RangesKt")
public class _Ranges extends Ranges2 {
    /* JADX INFO: renamed from: b */
    public static float m2278b(float f9, float f10) {
        return f9 < f10 ? f10 : f9;
    }

    /* JADX INFO: renamed from: c */
    public static int m2279c(int i9, int i10) {
        return i9 < i10 ? i10 : i9;
    }

    /* JADX INFO: renamed from: d */
    public static long m2280d(long j9, long j10) {
        return j9 < j10 ? j10 : j9;
    }

    /* JADX INFO: renamed from: e */
    public static int m2281e(int i9, int i10) {
        return i9 > i10 ? i10 : i9;
    }

    /* JADX INFO: renamed from: f */
    public static long m2282f(long j9, long j10) {
        return j9 > j10 ? j10 : j9;
    }

    /* JADX INFO: renamed from: g */
    public static double m2283g(double d9, double d10, double d11) {
        if (d10 <= d11) {
            if (d9 < d10) {
                return d10;
            }
            return d9 > d11 ? d11 : d9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d11 + " is less than minimum " + d10 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: h */
    public static float m2284h(float f9, float f10, float f11) {
        if (f10 <= f11) {
            if (f9 < f10) {
                return f10;
            }
            return f9 > f11 ? f11 : f9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f11 + " is less than minimum " + f10 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: i */
    public static int m2285i(int i9, int i10, int i11) {
        if (i10 <= i11) {
            if (i9 < i10) {
                return i10;
            }
            return i9 > i11 ? i11 : i9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i11 + " is less than minimum " + i10 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: j */
    public static long m2286j(long j9, long j10, long j11) {
        if (j10 <= j11) {
            if (j9 < j10) {
                return j10;
            }
            return j9 > j11 ? j11 : j9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j11 + " is less than minimum " + j10 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: k */
    public static long m2287k(long j9, Range2<Long> range) {
        Intrinsics.m19859f(range, "range");
        if (range instanceof Ranges) {
            return ((Number) m2288l(Long.valueOf(j9), (Ranges) range)).longValue();
        }
        if (!range.isEmpty()) {
            if (j9 < ((Number) range.getStart()).longValue()) {
                return ((Number) range.getStart()).longValue();
            }
            return j9 > ((Number) range.getEndInclusive()).longValue() ? ((Number) range.getEndInclusive()).longValue() : j9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: l */
    public static final <T extends Comparable<? super T>> T m2288l(T t9, Ranges<T> range) {
        Intrinsics.m19859f(t9, "<this>");
        Intrinsics.m19859f(range, "range");
        if (!range.isEmpty()) {
            if (!range.m2240a(t9, range.getStart()) || range.m2240a(range.getStart(), t9)) {
                return (!range.m2240a(range.getEndInclusive(), t9) || range.m2240a(t9, range.getEndInclusive())) ? t9 : range.getEndInclusive();
            }
            return range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: m */
    public static Progressions2 m2289m(int i9, int i10) {
        return Progressions2.INSTANCE.m2247a(i9, i10, -1);
    }

    /* JADX INFO: renamed from: n */
    public static Progressions3 m2290n(Progressions3 progressions3, long j9) {
        Intrinsics.m19859f(progressions3, "<this>");
        Ranges2.m2277a(j9 > 0, Long.valueOf(j9));
        Progressions3.Companion companion = Progressions3.INSTANCE;
        long first = progressions3.getFirst();
        long last = progressions3.getLast();
        if (progressions3.getStep() <= 0) {
            j9 = -j9;
        }
        return companion.m2257a(first, last, j9);
    }

    /* JADX INFO: renamed from: o */
    public static PrimitiveRanges2 m2291o(int i9, int i10) {
        return i10 <= Integer.MIN_VALUE ? PrimitiveRanges2.INSTANCE.m2252a() : new PrimitiveRanges2(i9, i10 - 1);
    }

    /* JADX INFO: renamed from: p */
    public static PrimitiveRanges3 m2292p(long j9, long j10) {
        return j10 <= Long.MIN_VALUE ? PrimitiveRanges3.INSTANCE.m2262a() : new PrimitiveRanges3(j9, j10 - 1);
    }
}
