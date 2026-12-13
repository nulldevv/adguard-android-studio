package p552z7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z7.n, reason: use source file name */
/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\"\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\r\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0010\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0086\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0013\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0017\u001a\u0019\u0010\u001f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010\u0019\u001a\u0019\u0010 \u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001c\u001a!\u0010!\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"\u001a!\u0010#\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&\u001a!\u0010(\u001a\u00020'*\u00020'2\u0006\u0010\u0015\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020'¢\u0006\u0004\b(\u0010)\u001a1\u0010.\u001a\u00028\u0000\"\u000e\b\u0000\u0010+*\b\u0012\u0004\u0012\u00028\u00000**\u00028\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0007¢\u0006\u0004\b.\u0010/\u001a\u001f\u00100\u001a\u00020\u0001*\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b0\u00101¨\u00062"}, m34209d2 = {"Lz7/e;", "", "", "value", "", "o", "(Lz7/e;I)Z", "to", "Lz7/f;", "n", "(II)Lz7/f;", "Lz7/i;", "step", "p", "(Lz7/i;J)Lz7/i;", "Lz7/h;", "q", "(II)Lz7/h;", "Lz7/k;", "r", "(JJ)Lz7/k;", "minimumValue", "c", "(II)I", DateTokenConverter.CONVERTER_KEY, "(JJ)J", "", "b", "(FF)F", "maximumValue", "f", "g", "e", "j", "(III)I", "k", "(JJJ)J", IntegerTokenConverter.CONVERTER_KEY, "(FFF)F", "", "h", "(DDD)D", "", "T", "Lz7/d;", "range", "m", "(Ljava/lang/Comparable;Lz7/d;)Ljava/lang/Comparable;", "l", "(JLz7/e;)J", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/ranges/RangesKt")
public class _Ranges extends Ranges2 {
    /* JADX INFO: renamed from: b */
    public static float m40818b(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: c */
    public static int m40819c(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: d */
    public static long m40820d(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: e */
    public static float m40821e(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: f */
    public static int m40822f(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: g */
    public static long m40823g(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: h */
    public static double m40824h(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: i */
    public static float m40825i(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: j */
    public static int m40826j(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            return i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: k */
    public static long m40827k(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            return j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: l */
    public static long m40828l(long j10, Range3<Long> range) {
        Intrinsics3.m34267g(range, "range");
        if (range instanceof Ranges) {
            return ((Number) m40829m(Long.valueOf(j10), (Ranges) range)).longValue();
        }
        if (!range.isEmpty()) {
            if (j10 < ((Number) range.getStart()).longValue()) {
                return ((Number) range.getStart()).longValue();
            }
            return j10 > ((Number) range.getEndInclusive()).longValue() ? ((Number) range.getEndInclusive()).longValue() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: m */
    public static final <T extends Comparable<? super T>> T m40829m(T t10, Ranges<T> range) {
        Intrinsics3.m34267g(t10, "<this>");
        Intrinsics3.m34267g(range, "range");
        if (!range.isEmpty()) {
            if (!range.m40778a(t10, range.getStart()) || range.m40778a(range.getStart(), t10)) {
                return (!range.m40778a(range.getEndInclusive(), t10) || range.m40778a(t10, range.getEndInclusive())) ? t10 : range.getEndInclusive();
            }
            return range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + CoreConstants.DOT);
    }

    /* JADX INFO: renamed from: n */
    public static Progressions2 m40830n(int i10, int i11) {
        return Progressions2.INSTANCE.m40785a(i10, i11, -1);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m40831o(Range3<Long> range3, int i10) {
        Intrinsics3.m34267g(range3, "<this>");
        return range3.contains(Long.valueOf(i10));
    }

    /* JADX INFO: renamed from: p */
    public static Progressions3 m40832p(Progressions3 progressions3, long j10) {
        Intrinsics3.m34267g(progressions3, "<this>");
        Ranges2.m40817a(j10 > 0, Long.valueOf(j10));
        Progressions3.Companion companion = Progressions3.INSTANCE;
        long first = progressions3.getFirst();
        long last = progressions3.getLast();
        if (progressions3.getStep() <= 0) {
            j10 = -j10;
        }
        return companion.m40795a(first, last, j10);
    }

    /* JADX INFO: renamed from: q */
    public static PrimitiveRanges2 m40833q(int i10, int i11) {
        return i11 <= Integer.MIN_VALUE ? PrimitiveRanges2.INSTANCE.m40790a() : new PrimitiveRanges2(i10, i11 - 1);
    }

    /* JADX INFO: renamed from: r */
    public static PrimitiveRanges3 m40834r(long j10, long j11) {
        return j11 <= Long.MIN_VALUE ? PrimitiveRanges3.INSTANCE.m40800a() : new PrimitiveRanges3(j10, j11 - 1);
    }
}
