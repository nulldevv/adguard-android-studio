package p267c8;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.n, reason: use source file name */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"", "Lm6/E;", "a", "(I)V", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class LimitedDispatcher2 {
    /* JADX INFO: renamed from: a */
    public static final void m10396a(int i9) {
        if (i9 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i9).toString());
    }
}
