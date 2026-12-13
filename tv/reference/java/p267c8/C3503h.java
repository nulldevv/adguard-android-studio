package p267c8;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import p215X7.CoroutineExceptionHandler;
import p215X7.CoroutineExceptionHandler2;
import p376m6.C6618b;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.h */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Lm6/E;", "a", "(Lr6/g;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class C3503h {
    /* JADX INFO: renamed from: a */
    public static final void m10376a(CoroutineContext4 coroutineContext4, Throwable th) {
        Iterator<CoroutineExceptionHandler> it = CoroutineExceptionHandlerImpl.m10374a().iterator();
        while (it.hasNext()) {
            try {
                it.next().mo7824J(coroutineContext4, th);
            } catch (Throwable th2) {
                CoroutineExceptionHandlerImpl.m10375b(CoroutineExceptionHandler2.m7827b(th, th2));
            }
        }
        try {
            C6618b.m21597a(th, new CoroutineExceptionHandlerImpl2(coroutineContext4));
        } catch (Throwable unused) {
        }
        CoroutineExceptionHandlerImpl.m10375b(th);
    }
}
