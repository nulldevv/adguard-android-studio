package p520b8;

import p215X7.CoroutineScope;
import p288d8.Undispatched;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: b8.l, reason: use source file name */
/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002$\b\u0001\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m19802d2 = {"R", "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "", "block", "a", "(Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class FlowCoroutine2 {
    /* JADX INFO: renamed from: a */
    public static final <R> Object m10088a(Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        FlowCoroutine flowCoroutine = new FlowCoroutine(continuation.getContext(), continuation);
        Object objM14435c = Undispatched.m14435c(flowCoroutine, flowCoroutine, function2);
        if (objM14435c == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM14435c;
    }
}
