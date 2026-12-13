package p243a8;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.o, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003R\u001c\u0010\b\u001a\u00028\u00008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m19802d2 = {"La8/o;", "T", "La8/w;", "La8/n;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface StateFlow<T> extends StateFlow2<T>, SharedFlow<T> {
    @Override // p243a8.StateFlow2
    T getValue();

    void setValue(T t9);
}
