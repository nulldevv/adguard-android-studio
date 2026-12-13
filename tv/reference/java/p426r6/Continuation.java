package p426r6;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: r6.d, reason: use source file name */
/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m19802d2 = {"Lr6/d;", "T", "", "Lm6/o;", "result", "Lm6/E;", "resumeWith", "(Ljava/lang/Object;)V", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Continuation<T> {
    CoroutineContext4 getContext();

    void resumeWith(Object result);
}
