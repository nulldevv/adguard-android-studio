package p159P8;

import p209U8.DispatchedContinuation;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.o, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"T", "Lj7/d;", "delegate", "LP8/m;", "b", "(Lj7/d;)LP8/m;", "LP8/l;", "LP8/U;", "handle", "Le7/E;", "a", "(LP8/l;LP8/U;)V", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CancellableContinuation3 {
    /* JADX INFO: renamed from: a */
    public static final void m10008a(CancellableContinuation2<?> cancellableContinuation2, Job2 job2) {
        cancellableContinuation2.mo9961d(new CancellableContinuation(job2));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> CancellableContinuationImpl5<T> m10009b(Continuation<? super T> continuation) {
        if (!(continuation instanceof DispatchedContinuation)) {
            return new CancellableContinuationImpl5<>(continuation, 1);
        }
        CancellableContinuationImpl5<T> cancellableContinuationImpl5M11956m = ((DispatchedContinuation) continuation).m11956m();
        if (cancellableContinuationImpl5M11956m != null) {
            if (!cancellableContinuationImpl5M11956m.m9976J()) {
                cancellableContinuationImpl5M11956m = null;
            }
            if (cancellableContinuationImpl5M11956m != null) {
                return cancellableContinuationImpl5M11956m;
            }
        }
        return new CancellableContinuationImpl5<>(continuation, 2);
    }
}
