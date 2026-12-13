package p267c8;

import java.util.Collection;
import java.util.ServiceLoader;
import p188U7.C1583n;
import p188U7._Sequences;
import p215X7.CoroutineExceptionHandler;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.g, reason: use source file name */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m19802d2 = {"", "exception", "Lm6/E;", "b", "(Ljava/lang/Throwable;)V", "", "LX7/E;", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "platformExceptionHandlers", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class CoroutineExceptionHandlerImpl {

    /* JADX INFO: renamed from: a */
    public static final Collection<CoroutineExceptionHandler> f8589a = _Sequences.m6910E(C1583n.m6897c(ServiceLoader.load(CoroutineExceptionHandler.class, CoroutineExceptionHandler.class.getClassLoader()).iterator()));

    /* JADX INFO: renamed from: a */
    public static final Collection<CoroutineExceptionHandler> m10374a() {
        return f8589a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m10375b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
