package p520b8;

import ch.qos.logback.core.CoreConstants;
import p267c8.Scopes;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: b8.k, reason: use source file name */
/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lb8/k;", "T", "Lc8/B;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lr6/d;", "uCont", "<init>", "(Lr6/g;Lr6/d;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class FlowCoroutine<T> extends Scopes<T> {
    public FlowCoroutine(CoroutineContext4 coroutineContext4, Continuation<? super T> continuation) {
        super(coroutineContext4, continuation);
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: D */
    public boolean mo7825D(Throwable cause) {
        if (cause instanceof FlowExceptions) {
            return true;
        }
        return m8060x(cause);
    }
}
