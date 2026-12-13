package p267c8;

import ch.qos.logback.core.CoreConstants;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"Lc8/f;", "LX7/G;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lr6/g;)V", "", "toString", "()Ljava/lang/String;", "e", "Lr6/g;", "getCoroutineContext", "()Lr6/g;", "coroutineContext", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class CoroutineScope implements p215X7.CoroutineScope {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 coroutineContext;

    public CoroutineScope(CoroutineContext4 coroutineContext4) {
        this.coroutineContext = coroutineContext4;
    }

    @Override // p215X7.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.coroutineContext;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
