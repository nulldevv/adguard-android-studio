package p159P8;

import p323e7.Unit;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.q */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LP8/q;", "LP8/p0;", "LP8/m;", "child", "<init>", "(LP8/m;)V", "", "cause", "Le7/E;", "t", "(Ljava/lang/Throwable;)V", "l", "LP8/m;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1768q extends AbstractC1767p0 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CancellableContinuationImpl5<?> child;

    public C1768q(CancellableContinuationImpl5<?> cancellableContinuationImpl5) {
        this.child = cancellableContinuationImpl5;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo9832t(th);
        return Unit.f31232a;
    }

    @Override // p159P8.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo9832t(Throwable cause) {
        CancellableContinuationImpl5<?> cancellableContinuationImpl5 = this.child;
        cancellableContinuationImpl5.m9974H(cancellableContinuationImpl5.m9990u(m10028u()));
    }
}
