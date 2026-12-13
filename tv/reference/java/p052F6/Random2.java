package p052F6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F6.d, reason: use source file name */
/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "bitCount", "e", "(II)I", "from", "until", "Lm6/E;", "b", "(II)V", "", "c", "(JJ)V", "", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Random2 {
    /* JADX INFO: renamed from: a */
    public static final String m1655a(Object from, Object until) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final void m1656b(int i9, int i10) {
        if (i10 <= i9) {
            throw new IllegalArgumentException(m1655a(Integer.valueOf(i9), Integer.valueOf(i10)).toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1657c(long j9, long j10) {
        if (j10 <= j9) {
            throw new IllegalArgumentException(m1655a(Long.valueOf(j9), Long.valueOf(j10)).toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m1658d(int i9) {
        return 31 - Integer.numberOfLeadingZeros(i9);
    }

    /* JADX INFO: renamed from: e */
    public static final int m1659e(int i9, int i10) {
        return (i9 >>> (32 - i10)) & ((-i10) >> 31);
    }
}
