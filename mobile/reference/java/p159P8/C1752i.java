package p159P8;

import ch.qos.logback.core.CoreConstants;
import p209U8.Scopes;
import p209U8.ThreadContext;
import p219V8.Cancellable2;
import p219V8.Undispatched;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p389k7.Intrinsics2;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.i */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aL\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aR\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@ø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m34209d2 = {"LP8/G;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "LP8/I;", "start", "Lkotlin/Function2;", "Lj7/d;", "Le7/E;", "", "block", "LP8/n0;", "a", "(LP8/G;Lj7/g;LP8/I;Lkotlin/jvm/functions/Function2;)LP8/n0;", "T", "c", "(Lj7/g;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C1752i {
    /* JADX INFO: renamed from: a */
    public static final Job3 m9958a(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) throws Throwable {
        CoroutineContext4 coroutineContext4M9825d = CoroutineContext.m9825d(coroutineScope, coroutineContext4);
        AbstractCoroutine c1781w0 = coroutineStart.isLazy() ? new C1781w0(coroutineContext4M9825d, function2) : new C1703D0(coroutineContext4M9825d, true);
        c1781w0.m9927I0(coroutineStart, c1781w0, function2);
        return c1781w0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Job3 m9959b(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4, CoroutineStart coroutineStart, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext4 = CoroutineContextImpl4.f36107e;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return C1748g.m9951a(coroutineScope, coroutineContext4, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m9960c(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        Object objM9872J0;
        CoroutineContext4 context = continuation.getContext();
        CoroutineContext4 coroutineContext4M9826e = CoroutineContext.m9826e(context, coroutineContext4);
        C1771r0.m10020f(coroutineContext4M9826e);
        if (coroutineContext4M9826e == context) {
            Scopes scopes = new Scopes(coroutineContext4M9826e, continuation);
            objM9872J0 = Undispatched.m12775c(scopes, scopes, function2);
        } else {
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics3.m34262b(coroutineContext4M9826e.get(companion), context.get(companion))) {
                CoroutineContext2 coroutineContext2 = new CoroutineContext2(coroutineContext4M9826e, continuation);
                CoroutineContext4 context2 = coroutineContext2.getContext();
                Object objM11914c = ThreadContext.m11914c(context2, null);
                try {
                    Object objM12775c = Undispatched.m12775c(coroutineContext2, coroutineContext2, function2);
                    ThreadContext.m11912a(context2, objM11914c);
                    objM9872J0 = objM12775c;
                } catch (Throwable th) {
                    ThreadContext.m11912a(context2, objM11914c);
                    throw th;
                }
            } else {
                C1724O c1724o = new C1724O(coroutineContext4M9826e, continuation);
                Cancellable2.m12772e(function2, c1724o, c1724o, null, 4, null);
                objM9872J0 = c1724o.m9872J0();
            }
        }
        if (objM9872J0 == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9872J0;
    }
}
