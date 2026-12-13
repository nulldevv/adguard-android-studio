package p215X7;

import ch.qos.logback.core.CoreConstants;
import p267c8.CoroutineScope;
import p267c8.Scopes;
import p288d8.Undispatched;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.H, reason: use source file name */
/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m19802d2 = {"R", "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "", "block", "b", "(Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "a", "(Lr6/g;)LX7/G;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class CoroutineScope2 {
    /* JADX INFO: renamed from: a */
    public static final CoroutineScope m7834a(CoroutineContext4 coroutineContext4) {
        if (coroutineContext4.get(Job3.INSTANCE) == null) {
            coroutineContext4 = coroutineContext4.plus(Job5.m8011b(null, 1, null));
        }
        return new CoroutineScope(coroutineContext4);
    }

    /* JADX INFO: renamed from: b */
    public static final <R> Object m7835b(Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        Scopes scopes = new Scopes(continuation.getContext(), continuation);
        Object objM14435c = Undispatched.m14435c(scopes, scopes, function2);
        if (objM14435c == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM14435c;
    }
}
