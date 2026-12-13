package p215X7;

import java.util.concurrent.Executor;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.S, reason: use source file name */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"LX7/S;", "Ljava/util/concurrent/Executor;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lm6/E;", "execute", "(Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "LX7/D;", "e", "LX7/D;", "dispatcher", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Executors implements Executor {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineDispatcher dispatcher;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable block) {
        CoroutineDispatcher coroutineDispatcher = this.dispatcher;
        CoroutineContextImpl4 coroutineContextImpl4 = CoroutineContextImpl4.f20125e;
        if (coroutineDispatcher.isDispatchNeeded(coroutineContextImpl4)) {
            this.dispatcher.dispatch(coroutineContextImpl4, block);
        } else {
            block.run();
        }
    }

    public String toString() {
        return this.dispatcher.toString();
    }
}
