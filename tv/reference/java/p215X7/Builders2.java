package p215X7;

import ch.qos.logback.core.CoreConstants;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.h, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m19802d2 = {"T", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "", "block", "a", "(Lr6/g;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class Builders2 {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final <T> T m7945a(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) throws Throwable {
        AbstractC1808X abstractC1808XM7837a;
        CoroutineContext4 coroutineContext4M7814d;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext4.get(ContinuationInterceptor.INSTANCE);
        if (continuationInterceptor == null) {
            abstractC1808XM7837a = C1788I0.f6416a.m7838b();
            coroutineContext4M7814d = CoroutineContext.m7814d(CoroutineScope3.f6456e, coroutineContext4.plus(abstractC1808XM7837a));
        } else {
            AbstractC1808X abstractC1808X = continuationInterceptor instanceof AbstractC1808X ? (AbstractC1808X) continuationInterceptor : null;
            if (abstractC1808X == null) {
                abstractC1808XM7837a = C1788I0.f6416a.m7837a();
            } else {
                AbstractC1808X abstractC1808X2 = abstractC1808X.m7892S0() ? abstractC1808X : null;
                if (abstractC1808X2 == null) {
                    abstractC1808XM7837a = C1788I0.f6416a.m7837a();
                } else {
                    abstractC1808XM7837a = abstractC1808X2;
                }
            }
            coroutineContext4M7814d = CoroutineContext.m7814d(CoroutineScope3.f6456e, coroutineContext4);
        }
        Builders builders = new Builders(coroutineContext4M7814d, threadCurrentThread, abstractC1808XM7837a);
        builders.m7916I0(CoroutineStart.DEFAULT, builders, function2);
        return (T) builders.m7935J0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m7946b(CoroutineContext4 coroutineContext4, Function2 function2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f20125e;
        }
        return C1823g.m7942c(coroutineContext4, function2);
    }
}
