package p189S8;

import p323e7.Unit;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.e, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J!\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m34209d2 = {"LS8/e;", "T", "", "LS8/f;", "collector", "Le7/E;", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Flow3<T> {
    Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);
}
