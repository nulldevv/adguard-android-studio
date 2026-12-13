package kotlinx.datetime.internal;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.MathJvmKt, reason: use source file name */
/* JADX INFO: compiled from: mathJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, m19802d2 = {"safeAdd", "", "a", "b", "", "safeMultiply", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class mathJvm {
    public static final int safeAdd(int i9, int i10) {
        return Math.addExact(i9, i10);
    }

    public static final long safeMultiply(long j9, long j10) {
        return Math.multiplyExact(j9, j10);
    }

    public static final long safeAdd(long j9, long j10) {
        return Math.addExact(j9, j10);
    }

    public static final int safeMultiply(int i9, int i10) {
        return Math.multiplyExact(i9, i10);
    }
}
