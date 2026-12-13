package p159P8;

import p209U8.DispatchedContinuation;
import p209U8.DispatchedContinuation2;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.O0, reason: use source file name */
/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "a", "(Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Yield {
    /* JADX INFO: renamed from: a */
    public static final Object m9874a(Continuation<? super Unit> continuation) {
        Object objM33856d;
        CoroutineContext4 context = continuation.getContext();
        C1771r0.m10020f(context);
        Continuation continuationM33855c = IntrinsicsJvm.m33855c(continuation);
        DispatchedContinuation dispatchedContinuation = continuationM33855c instanceof DispatchedContinuation ? (DispatchedContinuation) continuationM33855c : null;
        if (dispatchedContinuation == null) {
            objM33856d = Unit.f31232a;
        } else {
            if (dispatchedContinuation.dispatcher.isDispatchNeeded(context)) {
                dispatchedContinuation.m11957n(context, Unit.f31232a);
            } else {
                Unconfined2 unconfined2 = new Unconfined2();
                CoroutineContext4 coroutineContext4Plus = context.plus(unconfined2);
                Unit unit = Unit.f31232a;
                dispatchedContinuation.m11957n(coroutineContext4Plus, unit);
                objM33856d = (!unconfined2.dispatcherWasUnconfined || DispatchedContinuation2.m11966d(dispatchedContinuation)) ? Intrinsics2.m33856d() : unit;
            }
            objM33856d = Intrinsics2.m33856d();
        }
        if (objM33856d == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM33856d == Intrinsics2.m33856d() ? objM33856d : Unit.f31232a;
    }
}
