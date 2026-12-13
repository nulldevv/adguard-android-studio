package p215X7;

import ch.qos.logback.core.CoreConstants;
import p267c8.Scopes;
import p267c8.ThreadContext;
import p288d8.Cancellable2;
import p288d8.Undispatched;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p436s6.Intrinsics3;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.i */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aL\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aR\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m19802d2 = {"LX7/G;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "LX7/I;", "start", "Lkotlin/Function2;", "Lr6/d;", "Lm6/E;", "", "block", "LX7/n0;", "a", "(LX7/G;Lr6/g;LX7/I;Lkotlin/jvm/functions/Function2;)LX7/n0;", "T", "c", "(Lr6/g;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C1827i {
    /* JADX INFO: renamed from: a */
    public static final Job3 m7947a(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) throws Throwable {
        CoroutineContext4 coroutineContext4M7814d = CoroutineContext.m7814d(coroutineScope, coroutineContext4);
        AbstractCoroutine c1856w0 = coroutineStart.isLazy() ? new C1856w0(coroutineContext4M7814d, function2) : new C1778D0(coroutineContext4M7814d, true);
        c1856w0.m7916I0(coroutineStart, c1856w0, function2);
        return c1856w0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Job3 m7948b(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2 function2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f20125e;
        }
        if ((i9 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return C1823g.m7940a(coroutineScope, coroutineContext4, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m7949c(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        Object objM7861J0;
        CoroutineContext4 context = continuation.getContext();
        CoroutineContext4 coroutineContext4M7815e = CoroutineContext.m7815e(context, coroutineContext4);
        C1846r0.m8009f(coroutineContext4M7815e);
        if (coroutineContext4M7815e == context) {
            Scopes scopes = new Scopes(coroutineContext4M7815e, continuation);
            objM7861J0 = Undispatched.m14435c(scopes, scopes, function2);
        } else {
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.m19854a(coroutineContext4M7815e.get(companion), context.get(companion))) {
                CoroutineContext2 coroutineContext2 = new CoroutineContext2(coroutineContext4M7815e, continuation);
                CoroutineContext4 context2 = coroutineContext2.getContext();
                Object objM10336c = ThreadContext.m10336c(context2, null);
                try {
                    Object objM14435c = Undispatched.m14435c(coroutineContext2, coroutineContext2, function2);
                    ThreadContext.m10334a(context2, objM10336c);
                    objM7861J0 = objM14435c;
                } catch (Throwable th) {
                    ThreadContext.m10334a(context2, objM10336c);
                    throw th;
                }
            } else {
                C1799O c1799o = new C1799O(coroutineContext4M7815e, continuation);
                Cancellable2.m14432e(function2, c1799o, c1799o, null, 4, null);
                objM7861J0 = c1799o.m7861J0();
            }
        }
        if (objM7861J0 == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7861J0;
    }
}
