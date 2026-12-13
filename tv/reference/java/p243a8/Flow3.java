package p243a8;

import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.e, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J!\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m19802d2 = {"La8/e;", "T", "", "La8/f;", "collector", "Lm6/E;", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface Flow3<T> {
    Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);
}
