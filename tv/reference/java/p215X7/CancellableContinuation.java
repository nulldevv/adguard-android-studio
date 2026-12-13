package p215X7;

import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.V, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"LX7/V;", "LX7/j;", "LX7/U;", "handle", "<init>", "(LX7/U;)V", "", "cause", "Lm6/E;", "c", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "e", "LX7/U;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class CancellableContinuation extends CancellableContinuationImpl3 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Job2 handle;

    public CancellableContinuation(Job2 job2) {
        this.handle = job2;
    }

    @Override // p215X7.CompletionHandler
    /* JADX INFO: renamed from: c */
    public void mo7878c(Throwable cause) {
        this.handle.dispose();
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo7878c(th);
        return Unit.f18551a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.handle + ']';
    }
}
