package androidx.work;

import androidx.annotation.RestrictTo;
import java.util.concurrent.ExecutionException;
import p203W4.ListenableFuture;
import p215X7.CancellableContinuationImpl5;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.work.ListenableFutureKt, reason: use source file name */
/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, m19802d2 = {"R", "LW4/a;", "await", "(LW4/a;Lr6/d;)Ljava/lang/Object;", "work-runtime_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ListenableFuture3 {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(ListenableFuture<R> listenableFuture, Continuation<? super R> continuation) throws Throwable {
        if (listenableFuture.isDone()) {
            try {
                return listenableFuture.get();
            } catch (ExecutionException e9) {
                Throwable cause = e9.getCause();
                if (cause == null) {
                    throw e9;
                }
                throw cause;
            }
        }
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        listenableFuture.addListener(new ListenableFuture4(cancellableContinuationImpl5, listenableFuture), DirectExecutor.INSTANCE);
        cancellableContinuationImpl5.mo7950b(new ListenableFuture5(listenableFuture));
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(ListenableFuture<R> listenableFuture, Continuation<? super R> continuation) throws Throwable {
        if (listenableFuture.isDone()) {
            try {
                return listenableFuture.get();
            } catch (ExecutionException e9) {
                Throwable cause = e9.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e9;
            }
        }
        InlineMarker.m19853c(0);
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        listenableFuture.addListener(new ListenableFuture4(cancellableContinuationImpl5, listenableFuture), DirectExecutor.INSTANCE);
        cancellableContinuationImpl5.mo7950b(new ListenableFuture5(listenableFuture));
        Unit unit = Unit.f18551a;
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        InlineMarker.m19853c(1);
        return objM7981w;
    }
}
