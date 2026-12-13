package p215X7;

import p267c8.DispatchedContinuation;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.o, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"T", "Lr6/d;", "delegate", "LX7/m;", "b", "(Lr6/d;)LX7/m;", "LX7/l;", "LX7/U;", "handle", "Lm6/E;", "a", "(LX7/l;LX7/U;)V", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class CancellableContinuation3 {
    /* JADX INFO: renamed from: a */
    public static final void m7997a(CancellableContinuation2<?> cancellableContinuation2, Job2 job2) {
        cancellableContinuation2.mo7950b(new CancellableContinuation(job2));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> CancellableContinuationImpl5<T> m7998b(Continuation<? super T> continuation) {
        if (!(continuation instanceof DispatchedContinuation)) {
            return new CancellableContinuationImpl5<>(continuation, 1);
        }
        CancellableContinuationImpl5<T> cancellableContinuationImpl5M10378m = ((DispatchedContinuation) continuation).m10378m();
        if (cancellableContinuationImpl5M10378m != null) {
            if (!cancellableContinuationImpl5M10378m.m7965J()) {
                cancellableContinuationImpl5M10378m = null;
            }
            if (cancellableContinuationImpl5M10378m != null) {
                return cancellableContinuationImpl5M10378m;
            }
        }
        return new CancellableContinuationImpl5<>(continuation, 2);
    }
}
