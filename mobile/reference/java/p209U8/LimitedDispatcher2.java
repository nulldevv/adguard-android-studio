package p209U8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.n, reason: use source file name */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"", "Le7/E;", "a", "(I)V", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class LimitedDispatcher2 {
    /* JADX INFO: renamed from: a */
    public static final void m11974a(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }
}
