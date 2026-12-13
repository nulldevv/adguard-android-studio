package p243a8;

import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.f, reason: use source file name */
/* JADX INFO: compiled from: FlowCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m19802d2 = {"La8/f;", "T", "", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface FlowCollector<T> {
    Object emit(T t9, Continuation<? super Unit> continuation);
}
