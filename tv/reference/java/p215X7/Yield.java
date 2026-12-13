package p215X7;

import p267c8.DispatchedContinuation;
import p267c8.DispatchedContinuation2;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.O0, reason: use source file name */
/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"}, m19802d2 = {"Lm6/E;", "a", "(Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Yield {
    /* JADX INFO: renamed from: a */
    public static final Object m7863a(Continuation<? super Unit> continuation) {
        Object objM23916d;
        CoroutineContext4 context = continuation.getContext();
        C1846r0.m8009f(context);
        Continuation continuationM23915c = IntrinsicsJvm.m23915c(continuation);
        DispatchedContinuation dispatchedContinuation = continuationM23915c instanceof DispatchedContinuation ? (DispatchedContinuation) continuationM23915c : null;
        if (dispatchedContinuation == null) {
            objM23916d = Unit.f18551a;
        } else {
            if (dispatchedContinuation.dispatcher.isDispatchNeeded(context)) {
                dispatchedContinuation.m10379n(context, Unit.f18551a);
            } else {
                Unconfined2 unconfined2 = new Unconfined2();
                CoroutineContext4 coroutineContext4Plus = context.plus(unconfined2);
                Unit unit = Unit.f18551a;
                dispatchedContinuation.m10379n(coroutineContext4Plus, unit);
                objM23916d = (!unconfined2.dispatcherWasUnconfined || DispatchedContinuation2.m10388d(dispatchedContinuation)) ? Intrinsics3.m23916d() : unit;
            }
            objM23916d = Intrinsics3.m23916d();
        }
        if (objM23916d == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM23916d == Intrinsics3.m23916d() ? objM23916d : Unit.f18551a;
    }
}
