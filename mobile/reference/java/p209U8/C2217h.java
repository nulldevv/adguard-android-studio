package p209U8;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import p159P8.CoroutineExceptionHandler;
import p159P8.CoroutineExceptionHandler2;
import p323e7.C8050b;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.h */
/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Le7/E;", "a", "(Lj7/g;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class C2217h {
    /* JADX INFO: renamed from: a */
    public static final void m11954a(CoroutineContext4 coroutineContext4, Throwable th) {
        Iterator<CoroutineExceptionHandler> it = CoroutineExceptionHandlerImpl.m11952a().iterator();
        while (it.hasNext()) {
            try {
                it.next().mo9835R(coroutineContext4, th);
            } catch (Throwable th2) {
                CoroutineExceptionHandlerImpl.m11953b(CoroutineExceptionHandler2.m9838b(th, th2));
            }
        }
        try {
            C8050b.m27653a(th, new CoroutineExceptionHandlerImpl2(coroutineContext4));
        } catch (Throwable unused) {
        }
        CoroutineExceptionHandlerImpl.m11953b(th);
    }
}
