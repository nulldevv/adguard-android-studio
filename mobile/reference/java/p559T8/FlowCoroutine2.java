package p559T8;

import p159P8.CoroutineScope;
import p219V8.Undispatched;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: T8.l, reason: use source file name */
/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002$\b\u0001\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m34209d2 = {"R", "Lkotlin/Function2;", "LP8/G;", "Lj7/d;", "", "block", "a", "(Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class FlowCoroutine2 {
    /* JADX INFO: renamed from: a */
    public static final <R> Object m11689a(Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        FlowCoroutine flowCoroutine = new FlowCoroutine(continuation.getContext(), continuation);
        Object objM12775c = Undispatched.m12775c(flowCoroutine, flowCoroutine, function2);
        if (objM12775c == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM12775c;
    }
}
