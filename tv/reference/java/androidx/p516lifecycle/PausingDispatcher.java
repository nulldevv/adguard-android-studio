package androidx.p516lifecycle;

import ch.qos.logback.core.CoreConstants;
import p215X7.CoroutineDispatcher;
import p215X7.Dispatchers;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PausingDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Landroidx/lifecycle/PausingDispatcher;", "LX7/D;", "<init>", "()V", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isDispatchNeeded", "(Lr6/g;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lm6/E;", "dispatch", "(Lr6/g;Ljava/lang/Runnable;)V", "Landroidx/lifecycle/DispatchQueue;", "dispatchQueue", "Landroidx/lifecycle/DispatchQueue;", "lifecycle-common"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class PausingDispatcher extends CoroutineDispatcher {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // p215X7.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(block, "block");
        this.dispatchQueue.dispatchAndEnqueue(context, block);
    }

    @Override // p215X7.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext4 context) {
        Intrinsics.m19859f(context, "context");
        if (Dispatchers.m7877c().getImmediate().isDispatchNeeded(context)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}
