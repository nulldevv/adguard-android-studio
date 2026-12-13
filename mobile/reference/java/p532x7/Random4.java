package p532x7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x7.d, reason: use source file name */
/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "bitCount", "e", "(II)I", "from", "until", "Le7/E;", "b", "(II)V", "", "c", "(JJ)V", "", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Random4 {
    /* JADX INFO: renamed from: a */
    public static final String m40005a(Object from, Object until) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final void m40006b(int i10, int i11) {
        if (i11 <= i10) {
            throw new IllegalArgumentException(m40005a(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m40007c(long j10, long j11) {
        if (j11 <= j10) {
            throw new IllegalArgumentException(m40005a(Long.valueOf(j10), Long.valueOf(j11)).toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m40008d(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: e */
    public static final int m40009e(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
