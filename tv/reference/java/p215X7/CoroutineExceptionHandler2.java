package p215X7;

import ch.qos.logback.core.CoreConstants;
import p267c8.C3503h;
import p376m6.C6618b;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.F, reason: use source file name */
/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Lm6/E;", "a", "(Lr6/g;Ljava/lang/Throwable;)V", "originalException", "thrownException", "b", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class CoroutineExceptionHandler2 {
    /* JADX INFO: renamed from: a */
    public static final void m7826a(CoroutineContext4 coroutineContext4, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) coroutineContext4.get(CoroutineExceptionHandler.INSTANCE);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.mo7824J(coroutineContext4, th);
            } else {
                C3503h.m10376a(coroutineContext4, th);
            }
        } catch (Throwable th2) {
            C3503h.m10376a(coroutineContext4, m7827b(th, th2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m7827b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        C6618b.m21597a(runtimeException, th);
        return runtimeException;
    }
}
