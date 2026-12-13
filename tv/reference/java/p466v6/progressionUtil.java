package p466v6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: v6.c, reason: use source file name */
/* JADX INFO: compiled from: progressionUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\t\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\n\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m19802d2 = {"", "a", "b", "e", "(II)I", "", "f", "(JJ)J", "c", "(III)I", "(JJJ)J", "start", "end", "step", DateTokenConverter.CONVERTER_KEY, "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class progressionUtil {
    /* JADX INFO: renamed from: a */
    public static final int m25462a(int i9, int i10, int i11) {
        return m25466e(m25466e(i9, i11) - m25466e(i10, i11), i11);
    }

    /* JADX INFO: renamed from: b */
    public static final long m25463b(long j9, long j10, long j11) {
        return m25467f(m25467f(j9, j11) - m25467f(j10, j11), j11);
    }

    /* JADX INFO: renamed from: c */
    public static final int m25464c(int i9, int i10, int i11) {
        if (i11 > 0) {
            return i9 >= i10 ? i10 : i10 - m25462a(i10, i9, i11);
        }
        if (i11 < 0) {
            return i9 <= i10 ? i10 : i10 + m25462a(i9, i10, -i11);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: d */
    public static final long m25465d(long j9, long j10, long j11) {
        if (j11 > 0) {
            return j9 >= j10 ? j10 : j10 - m25463b(j10, j9, j11);
        }
        if (j11 < 0) {
            return j9 <= j10 ? j10 : j10 + m25463b(j9, j10, -j11);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: e */
    public static final int m25466e(int i9, int i10) {
        int i11 = i9 % i10;
        return i11 >= 0 ? i11 : i11 + i10;
    }

    /* JADX INFO: renamed from: f */
    public static final long m25467f(long j9, long j10) {
        long j11 = j9 % j10;
        return j11 >= 0 ? j11 : j11 + j10;
    }
}
