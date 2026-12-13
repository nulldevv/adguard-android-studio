package p159P8;

import ch.qos.logback.core.CoreConstants;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.h, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m34209d2 = {"T", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function2;", "LP8/G;", "Lj7/d;", "", "block", "a", "(Lj7/g;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class Builders2 {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final <T> T m9956a(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) throws Throwable {
        AbstractC1733X abstractC1733XM9848a;
        CoroutineContext4 coroutineContext4M9825d;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext4.get(ContinuationInterceptor.INSTANCE);
        if (continuationInterceptor == null) {
            abstractC1733XM9848a = C1713I0.f8469a.m9849b();
            coroutineContext4M9825d = CoroutineContext.m9825d(CoroutineScope3.f8509e, coroutineContext4.plus(abstractC1733XM9848a));
        } else {
            AbstractC1733X abstractC1733X = continuationInterceptor instanceof AbstractC1733X ? (AbstractC1733X) continuationInterceptor : null;
            if (abstractC1733X == null) {
                abstractC1733XM9848a = C1713I0.f8469a.m9848a();
            } else {
                AbstractC1733X abstractC1733X2 = abstractC1733X.m9903X0() ? abstractC1733X : null;
                if (abstractC1733X2 == null) {
                    abstractC1733XM9848a = C1713I0.f8469a.m9848a();
                } else {
                    abstractC1733XM9848a = abstractC1733X2;
                }
            }
            coroutineContext4M9825d = CoroutineContext.m9825d(CoroutineScope3.f8509e, coroutineContext4);
        }
        Builders builders = new Builders(coroutineContext4M9825d, threadCurrentThread, abstractC1733XM9848a);
        builders.m9927I0(CoroutineStart.DEFAULT, builders, function2);
        return (T) builders.m9946J0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m9957b(CoroutineContext4 coroutineContext4, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f36107e;
        }
        return C1748g.m9953c(coroutineContext4, function2);
    }
}
