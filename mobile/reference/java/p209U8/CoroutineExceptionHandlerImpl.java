package p209U8;

import java.util.Collection;
import java.util.ServiceLoader;
import p129M8.C1287n;
import p129M8._Sequences;
import p159P8.CoroutineExceptionHandler;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.g, reason: use source file name */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m34209d2 = {"", "exception", "Le7/E;", "b", "(Ljava/lang/Throwable;)V", "", "LP8/E;", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "platformExceptionHandlers", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CoroutineExceptionHandlerImpl {

    /* JADX INFO: renamed from: a */
    public static final Collection<CoroutineExceptionHandler> f10512a = _Sequences.m8222F(C1287n.m8208c(ServiceLoader.load(CoroutineExceptionHandler.class, CoroutineExceptionHandler.class.getClassLoader()).iterator()));

    /* JADX INFO: renamed from: a */
    public static final Collection<CoroutineExceptionHandler> m11952a() {
        return f10512a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m11953b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
