package p215X7;

import ch.qos.logback.core.CoreConstants;
import p267c8.Scopes;
import p267c8.ThreadContext;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.K0, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"LX7/K0;", "T", "Lc8/B;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lr6/d;", "uCont", "<init>", "(Lr6/g;Lr6/d;)V", "", "oldValue", "Lm6/E;", "K0", "(Lr6/g;Ljava/lang/Object;)V", "", "J0", "()Z", "state", "F0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lm6/n;", "l", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class CoroutineContext2<T> extends Scopes<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ThreadLocal<Tuples<CoroutineContext4, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public CoroutineContext2(CoroutineContext4 coroutineContext4, Continuation<? super T> continuation) {
        CoroutineContext3 coroutineContext3 = CoroutineContext3.f6422e;
        super(coroutineContext4.get(coroutineContext3) == null ? coroutineContext4.plus(coroutineContext3) : coroutineContext4, continuation);
        this.threadStateToRecover = new ThreadLocal<>();
        if (continuation.getContext().get(ContinuationInterceptor.INSTANCE) instanceof CoroutineDispatcher) {
            return;
        }
        Object objM10336c = ThreadContext.m10336c(coroutineContext4, null);
        ThreadContext.m10334a(coroutineContext4, objM10336c);
        m7846K0(coroutineContext4, objM10336c);
    }

    @Override // p267c8.Scopes, p215X7.AbstractCoroutine
    /* JADX INFO: renamed from: F0 */
    public void mo7844F0(Object state) {
        if (this.threadLocalIsSet) {
            Tuples<CoroutineContext4, Object> tuples = this.threadStateToRecover.get();
            if (tuples != null) {
                ThreadContext.m10334a(tuples.m21608a(), tuples.m21609b());
            }
            this.threadStateToRecover.remove();
        }
        Object objM7804a = CompletionState.m7804a(state, this.uCont);
        Continuation<T> continuation = this.uCont;
        CoroutineContext4 context = continuation.getContext();
        Object objM10336c = ThreadContext.m10336c(context, null);
        CoroutineContext2<?> coroutineContext2M7817g = objM10336c != ThreadContext.f8565a ? CoroutineContext.m7817g(continuation, context, objM10336c) : null;
        try {
            this.uCont.resumeWith(objM7804a);
            Unit unit = Unit.f18551a;
        } finally {
            if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                ThreadContext.m10334a(context, objM10336c);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m7845J0() {
        boolean z9 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z9;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m7846K0(CoroutineContext4 context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(Tuples3.m21624a(context, oldValue));
    }
}
