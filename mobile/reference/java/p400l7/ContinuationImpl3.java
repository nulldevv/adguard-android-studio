package p400l7;

import ch.qos.logback.core.CoreConstants;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l7.d, reason: use source file name */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Ll7/d;", "Ll7/a;", "Lj7/d;", "", "completion", "Lj7/g;", "_context", "<init>", "(Lj7/d;Lj7/g;)V", "(Lj7/d;)V", "intercepted", "()Lj7/d;", "Le7/E;", "releaseIntercepted", "()V", "Lj7/g;", "Lj7/d;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ContinuationImpl3 extends ContinuationImpl {
    private final CoroutineContext4 _context;
    private transient Continuation<Object> intercepted;

    public ContinuationImpl3(Continuation<Object> continuation, CoroutineContext4 coroutineContext4) {
        super(continuation);
        this._context = coroutineContext4;
    }

    @Override // p378j7.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext4 getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String() {
        CoroutineContext4 coroutineContext4 = this._context;
        Intrinsics3.m34264d(coroutineContext4);
        return coroutineContext4;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuationInterceptContinuation = this.intercepted;
        if (continuationInterceptContinuation == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String().get(ContinuationInterceptor.INSTANCE);
            if (continuationInterceptor == null || (continuationInterceptContinuation = continuationInterceptor.interceptContinuation(this)) == null) {
                continuationInterceptContinuation = this;
            }
            this.intercepted = continuationInterceptContinuation;
        }
        return continuationInterceptContinuation;
    }

    @Override // p400l7.ContinuationImpl
    public void releaseIntercepted() {
        Continuation<?> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            CoroutineContext4.b bVar = getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String().get(ContinuationInterceptor.INSTANCE);
            Intrinsics3.m34264d(bVar);
            ((ContinuationInterceptor) bVar).releaseInterceptedContinuation(continuation);
        }
        this.intercepted = ContinuationImpl2.f37010e;
    }

    public ContinuationImpl3(Continuation<Object> continuation) {
        this(continuation, continuation != null ? continuation.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String() : null);
    }
}
