package p159P8;

import p209U8.ThreadLocal;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.H0, reason: use source file name */
/* JADX INFO: compiled from: ThreadContextElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"T", "Ljava/lang/ThreadLocal;", "value", "LP8/G0;", "a", "(Ljava/lang/ThreadLocal;Ljava/lang/Object;)LP8/G0;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ThreadContextElement3 {
    /* JADX INFO: renamed from: a */
    public static final <T> ThreadContextElement2<T> m9847a(ThreadLocal<T> threadLocal, T t10) {
        return new ThreadLocal(t10, threadLocal);
    }
}
