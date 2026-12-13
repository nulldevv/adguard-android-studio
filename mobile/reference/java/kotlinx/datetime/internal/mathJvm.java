package kotlinx.datetime.internal;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.MathJvmKt, reason: use source file name */
/* JADX INFO: compiled from: mathJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, m34209d2 = {"safeAdd", "", "a", "b", "", "safeMultiply", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class mathJvm {
    public static final int safeAdd(int i10, int i11) {
        return Math.addExact(i10, i11);
    }

    public static final long safeMultiply(long j10, long j11) {
        return Math.multiplyExact(j10, j11);
    }

    public static final long safeAdd(long j10, long j11) {
        return Math.addExact(j10, j11);
    }

    public static final int safeMultiply(int i10, int i11) {
        return Math.multiplyExact(i10, i11);
    }
}
