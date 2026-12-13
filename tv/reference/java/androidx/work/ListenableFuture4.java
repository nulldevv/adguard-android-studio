package androidx.work;

import java.util.concurrent.CancellationException;
import p203W4.ListenableFuture;
import p215X7.CancellableContinuation2;
import p376m6.Result2;
import p376m6.Result3;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.work.ListenableFutureKt$await$2$1, reason: use source file name */
/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"R", "Lm6/E;", "run", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
public final class ListenableFuture4 implements Runnable {
    final /* synthetic */ CancellableContinuation2<R> $cancellableContinuation;
    final /* synthetic */ ListenableFuture<R> $this_await;

    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFuture4(CancellableContinuation2<? super R> cancellableContinuation2, ListenableFuture<R> listenableFuture) {
        this.$cancellableContinuation = cancellableContinuation2;
        this.$this_await = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuation = this.$cancellableContinuation;
            Result2.Companion companion = Result2.INSTANCE;
            continuation.resumeWith(Result2.m21612a(this.$this_await.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.$cancellableContinuation.mo7953j(cause);
                return;
            }
            Continuation continuation2 = this.$cancellableContinuation;
            Result2.Companion companion2 = Result2.INSTANCE;
            continuation2.resumeWith(Result2.m21612a(Result3.m21616a(cause)));
        }
    }
}
