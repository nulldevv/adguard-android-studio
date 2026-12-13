package p446t6;

import ch.qos.logback.core.CoreConstants;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t6.j, reason: use source file name */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"Lt6/j;", "Lt6/a;", "Lr6/d;", "", "completion", "<init>", "(Lr6/d;)V", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ContinuationImpl4 extends ContinuationImpl {
    public ContinuationImpl4(Continuation<Object> continuation) {
        super(continuation);
        if (continuation != null && continuation.getContext() != CoroutineContextImpl4.f20125e) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // p426r6.Continuation
    public CoroutineContext4 getContext() {
        return CoroutineContextImpl4.f20125e;
    }
}
