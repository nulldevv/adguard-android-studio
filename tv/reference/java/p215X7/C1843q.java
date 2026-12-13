package p215X7;

import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.q */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LX7/q;", "LX7/p0;", "LX7/m;", "child", "<init>", "(LX7/m;)V", "", "cause", "Lm6/E;", "t", "(Ljava/lang/Throwable;)V", "l", "LX7/m;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1843q extends AbstractC1842p0 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CancellableContinuationImpl5<?> child;

    public C1843q(CancellableContinuationImpl5<?> cancellableContinuationImpl5) {
        this.child = cancellableContinuationImpl5;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo7821t(th);
        return Unit.f18551a;
    }

    @Override // p215X7.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo7821t(Throwable cause) {
        CancellableContinuationImpl5<?> cancellableContinuationImpl5 = this.child;
        cancellableContinuationImpl5.m7963H(cancellableContinuationImpl5.m7979u(m8017u()));
    }
}
