package p308f8;

import ch.qos.logback.core.CoreConstants;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: f8.b, reason: use source file name */
/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bw\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lf8/b;", "R", "", "clauseObject", "result", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "internalResult", "Lm6/E;", "b", "(Ljava/lang/Object;)V", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface Select2<R> {
    /* JADX INFO: renamed from: a */
    boolean mo14976a(Object clauseObject, Object result);

    /* JADX INFO: renamed from: b */
    void mo14977b(Object internalResult);

    CoroutineContext4 getContext();
}
