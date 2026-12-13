package p215X7;

import ch.qos.logback.core.CoreConstants;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.J0, reason: use source file name */
/* JADX INFO: compiled from: Unconfined.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"LX7/J0;", "LX7/D;", "<init>", "()V", "", "parallelism", "limitedParallelism", "(I)LX7/D;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isDispatchNeeded", "(Lr6/g;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lm6/E;", "dispatch", "(Lr6/g;Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Unconfined extends CoroutineDispatcher {

    /* JADX INFO: renamed from: e */
    public static final Unconfined f6418e = new Unconfined();

    @Override // p215X7.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        Unconfined2 unconfined2 = (Unconfined2) context.get(Unconfined2.INSTANCE);
        if (unconfined2 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        unconfined2.dispatcherWasUnconfined = true;
    }

    @Override // p215X7.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext4 context) {
        return false;
    }

    @Override // p215X7.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p215X7.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
