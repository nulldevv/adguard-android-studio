package p159P8;

import ch.qos.logback.core.CoreConstants;
import p209U8.CoroutineScope;
import p209U8.Scopes;
import p219V8.Undispatched;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.H, reason: use source file name */
/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m34209d2 = {"R", "Lkotlin/Function2;", "LP8/G;", "Lj7/d;", "", "block", "b", "(Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "a", "(Lj7/g;)LP8/G;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CoroutineScope2 {
    /* JADX INFO: renamed from: a */
    public static final CoroutineScope m9845a(CoroutineContext4 coroutineContext4) {
        if (coroutineContext4.get(Job3.INSTANCE) == null) {
            coroutineContext4 = coroutineContext4.plus(Job5.m10022b(null, 1, null));
        }
        return new CoroutineScope(coroutineContext4);
    }

    /* JADX INFO: renamed from: b */
    public static final <R> Object m9846b(Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        Scopes scopes = new Scopes(continuation.getContext(), continuation);
        Object objM12775c = Undispatched.m12775c(scopes, scopes, function2);
        if (objM12775c == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM12775c;
    }
}
