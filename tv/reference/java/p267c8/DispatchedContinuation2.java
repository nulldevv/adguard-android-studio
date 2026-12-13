package p267c8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import p215X7.AbstractC1808X;
import p215X7.C1788I0;
import p215X7.CompletionState;
import p215X7.CoroutineContext;
import p215X7.CoroutineContext2;
import p215X7.Job3;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: c8.k, reason: use source file name */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m19802d2 = {"T", "Lr6/d;", "Lm6/o;", "result", "Lkotlin/Function1;", "", "Lm6/E;", "onCancellation", "b", "(Lr6/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lc8/j;", "", DateTokenConverter.CONVERTER_KEY, "(Lc8/j;)Z", "Lc8/F;", "a", "Lc8/F;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class DispatchedContinuation2 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f8596a = new Symbol("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final Symbol f8597b = new Symbol("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final <T> void m10386b(Continuation<? super T> continuation, Object obj, Function1<? super Throwable, Unit> function1) {
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Object objM7806c = CompletionState.m7806c(obj, function1);
        if (dispatchedContinuation.dispatcher.isDispatchNeeded(dispatchedContinuation.getContext())) {
            dispatchedContinuation._state = objM7806c;
            dispatchedContinuation.resumeMode = 1;
            dispatchedContinuation.dispatcher.dispatch(dispatchedContinuation.getContext(), dispatchedContinuation);
            return;
        }
        AbstractC1808X abstractC1808XM7838b = C1788I0.f6416a.m7838b();
        if (abstractC1808XM7838b.m7888O0()) {
            dispatchedContinuation._state = objM7806c;
            dispatchedContinuation.resumeMode = 1;
            abstractC1808XM7838b.m7884H0(dispatchedContinuation);
            return;
        }
        abstractC1808XM7838b.m7886M0(true);
        try {
            Job3 job3 = (Job3) dispatchedContinuation.getContext().get(Job3.INSTANCE);
            if (job3 == null || job3.mo7918f()) {
                Continuation<T> continuation2 = dispatchedContinuation.continuation;
                Object obj2 = dispatchedContinuation.countOrElement;
                CoroutineContext4 context = continuation2.getContext();
                Object objM10336c = ThreadContext.m10336c(context, obj2);
                CoroutineContext2<?> coroutineContext2M7817g = objM10336c != ThreadContext.f8565a ? CoroutineContext.m7817g(continuation2, context, objM10336c) : null;
                try {
                    dispatchedContinuation.continuation.resumeWith(obj);
                    Unit unit = Unit.f18551a;
                    if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                        ThreadContext.m10334a(context, objM10336c);
                    }
                } catch (Throwable th) {
                    if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                        ThreadContext.m10334a(context, objM10336c);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionMo7985B = job3.mo7985B();
                dispatchedContinuation.mo7864a(objM7806c, cancellationExceptionMo7985B);
                Result2.Companion companion = Result2.INSTANCE;
                dispatchedContinuation.resumeWith(Result2.m21612a(Result3.m21616a(cancellationExceptionMo7985B)));
            }
            while (abstractC1808XM7838b.m7891R0()) {
            }
        } catch (Throwable th2) {
            try {
                dispatchedContinuation.m7868i(th2, null);
            } finally {
                abstractC1808XM7838b.m7887N(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m10387c(Continuation continuation, Object obj, Function1 function1, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            function1 = null;
        }
        m10386b(continuation, obj, function1);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m10388d(DispatchedContinuation<? super Unit> dispatchedContinuation) {
        Unit unit = Unit.f18551a;
        AbstractC1808X abstractC1808XM7838b = C1788I0.f6416a.m7838b();
        if (abstractC1808XM7838b.m7889P0()) {
            return false;
        }
        if (abstractC1808XM7838b.m7888O0()) {
            dispatchedContinuation._state = unit;
            dispatchedContinuation.resumeMode = 1;
            abstractC1808XM7838b.m7884H0(dispatchedContinuation);
            return true;
        }
        abstractC1808XM7838b.m7886M0(true);
        try {
            dispatchedContinuation.run();
            do {
            } while (abstractC1808XM7838b.m7891R0());
        } catch (Throwable th) {
            try {
                dispatchedContinuation.m7868i(th, null);
            } finally {
                abstractC1808XM7838b.m7887N(true);
            }
        }
        return false;
    }
}
