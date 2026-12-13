package p215X7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.DispatchedContinuation;
import p267c8.ThreadContext;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.Q, reason: use source file name */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m19802d2 = {"T", "LX7/P;", "", "mode", "Lm6/E;", "a", "(LX7/P;I)V", "Lr6/d;", "delegate", "", "undispatched", DateTokenConverter.CONVERTER_KEY, "(LX7/P;Lr6/d;Z)V", "e", "(LX7/P;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class DispatchedTask2 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m7870a(DispatchedTask<? super T> dispatchedTask, int i9) {
        Continuation<? super T> continuationMo7865e = dispatchedTask.mo7865e();
        boolean z9 = i9 == 4;
        if (z9 || !(continuationMo7865e instanceof DispatchedContinuation) || m7871b(i9) != m7871b(dispatchedTask.resumeMode)) {
            m7873d(dispatchedTask, continuationMo7865e, z9);
            return;
        }
        CoroutineDispatcher coroutineDispatcher = ((DispatchedContinuation) continuationMo7865e).dispatcher;
        CoroutineContext4 context = continuationMo7865e.getContext();
        if (coroutineDispatcher.isDispatchNeeded(context)) {
            coroutineDispatcher.dispatch(context, dispatchedTask);
        } else {
            m7874e(dispatchedTask);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7871b(int i9) {
        return i9 == 1 || i9 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7872c(int i9) {
        return i9 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> void m7873d(DispatchedTask<? super T> dispatchedTask, Continuation<? super T> continuation, boolean z9) {
        Object objMo7867g;
        Object objMo7869k = dispatchedTask.mo7869k();
        Throwable thMo7866f = dispatchedTask.mo7866f(objMo7869k);
        if (thMo7866f != null) {
            Result2.Companion companion = Result2.INSTANCE;
            objMo7867g = Result3.m21616a(thMo7866f);
        } else {
            Result2.Companion companion2 = Result2.INSTANCE;
            objMo7867g = dispatchedTask.mo7867g(objMo7869k);
        }
        Object objM21612a = Result2.m21612a(objMo7867g);
        if (!z9) {
            continuation.resumeWith(objM21612a);
            return;
        }
        Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation<T> continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        CoroutineContext4 context = continuation2.getContext();
        Object objM10336c = ThreadContext.m10336c(context, obj);
        CoroutineContext2<?> coroutineContext2M7817g = objM10336c != ThreadContext.f8565a ? CoroutineContext.m7817g(continuation2, context, objM10336c) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(objM21612a);
            Unit unit = Unit.f18551a;
        } finally {
            if (coroutineContext2M7817g == null || coroutineContext2M7817g.m7845J0()) {
                ThreadContext.m10334a(context, objM10336c);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7874e(DispatchedTask<?> dispatchedTask) {
        AbstractC1808X abstractC1808XM7838b = C1788I0.f6416a.m7838b();
        if (abstractC1808XM7838b.m7888O0()) {
            abstractC1808XM7838b.m7884H0(dispatchedTask);
            return;
        }
        abstractC1808XM7838b.m7886M0(true);
        try {
            m7873d(dispatchedTask, dispatchedTask.mo7865e(), true);
            do {
            } while (abstractC1808XM7838b.m7891R0());
        } catch (Throwable th) {
            try {
                dispatchedTask.m7868i(th, null);
            } finally {
                abstractC1808XM7838b.m7887N(true);
            }
        }
    }
}
