package p159P8;

import ch.qos.logback.core.CoreConstants;
import p209U8.C2217h;
import p323e7.C8050b;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.F, reason: use source file name */
/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Le7/E;", "a", "(Lj7/g;Ljava/lang/Throwable;)V", "originalException", "thrownException", "b", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CoroutineExceptionHandler2 {
    /* JADX INFO: renamed from: a */
    public static final void m9837a(CoroutineContext4 coroutineContext4, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) coroutineContext4.get(CoroutineExceptionHandler.INSTANCE);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.mo9835R(coroutineContext4, th);
            } else {
                C2217h.m11954a(coroutineContext4, th);
            }
        } catch (Throwable th2) {
            C2217h.m11954a(coroutineContext4, m9838b(th, th2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m9838b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        C8050b.m27653a(runtimeException, th);
        return runtimeException;
    }
}
