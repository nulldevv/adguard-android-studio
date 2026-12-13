package p159P8;

import ch.qos.logback.core.CoreConstants;
import p209U8.Scopes;
import p209U8.ThreadContext;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.K0, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"LP8/K0;", "T", "LU8/B;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lj7/d;", "uCont", "<init>", "(Lj7/g;Lj7/d;)V", "", "oldValue", "Le7/E;", "K0", "(Lj7/g;Ljava/lang/Object;)V", "", "J0", "()Z", "state", "F0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Le7/n;", "l", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class CoroutineContext2<T> extends Scopes<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ThreadLocal<Tuples<CoroutineContext4, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public CoroutineContext2(CoroutineContext4 coroutineContext4, Continuation<? super T> continuation) {
        CoroutineContext3 coroutineContext3 = CoroutineContext3.f8475e;
        super(coroutineContext4.get(coroutineContext3) == null ? coroutineContext4.plus(coroutineContext3) : coroutineContext4, continuation);
        this.threadStateToRecover = new ThreadLocal<>();
        if (continuation.getContext().get(ContinuationInterceptor.INSTANCE) instanceof CoroutineDispatcher) {
            return;
        }
        Object objM11914c = ThreadContext.m11914c(coroutineContext4, null);
        ThreadContext.m11912a(coroutineContext4, objM11914c);
        m9857K0(coroutineContext4, objM11914c);
    }

    @Override // p209U8.Scopes, p159P8.AbstractCoroutine
    /* JADX INFO: renamed from: F0 */
    public void mo9855F0(Object state) {
        if (this.threadLocalIsSet) {
            Tuples<CoroutineContext4, Object> tuples = this.threadStateToRecover.get();
            if (tuples != null) {
                ThreadContext.m11912a(tuples.m27664a(), tuples.m27665b());
            }
            this.threadStateToRecover.remove();
        }
        Object objM9815a = CompletionState.m9815a(state, this.uCont);
        Continuation<T> continuation = this.uCont;
        CoroutineContext4 context = continuation.getContext();
        Object objM11914c = ThreadContext.m11914c(context, null);
        CoroutineContext2<?> coroutineContext2M9828g = objM11914c != ThreadContext.f10488a ? CoroutineContext.m9828g(continuation, context, objM11914c) : null;
        try {
            this.uCont.resumeWith(objM9815a);
            Unit unit = Unit.f31232a;
        } finally {
            if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                ThreadContext.m11912a(context, objM11914c);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m9856J0() {
        boolean z9 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z9;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m9857K0(CoroutineContext4 context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(Tuples3.m27680a(context, oldValue));
    }
}
