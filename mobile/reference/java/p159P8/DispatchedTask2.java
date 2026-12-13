package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p209U8.DispatchedContinuation;
import p209U8.ThreadContext;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.Q, reason: use source file name */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m34209d2 = {"T", "LP8/P;", "", "mode", "Le7/E;", "a", "(LP8/P;I)V", "Lj7/d;", "delegate", "", "undispatched", DateTokenConverter.CONVERTER_KEY, "(LP8/P;Lj7/d;Z)V", "e", "(LP8/P;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class DispatchedTask2 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m9881a(DispatchedTask<? super T> dispatchedTask, int i10) {
        Continuation<? super T> continuationMo9876c = dispatchedTask.mo9876c();
        boolean z9 = i10 == 4;
        if (z9 || !(continuationMo9876c instanceof DispatchedContinuation) || m9882b(i10) != m9882b(dispatchedTask.resumeMode)) {
            m9884d(dispatchedTask, continuationMo9876c, z9);
            return;
        }
        CoroutineDispatcher coroutineDispatcher = ((DispatchedContinuation) continuationMo9876c).dispatcher;
        CoroutineContext4 context = continuationMo9876c.getContext();
        if (coroutineDispatcher.isDispatchNeeded(context)) {
            coroutineDispatcher.dispatch(context, dispatchedTask);
        } else {
            m9885e(dispatchedTask);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m9882b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9883c(int i10) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> void m9884d(DispatchedTask<? super T> dispatchedTask, Continuation<? super T> continuation, boolean z9) {
        Object objMo9878g;
        Object objMo9880k = dispatchedTask.mo9880k();
        Throwable thMo9877f = dispatchedTask.mo9877f(objMo9880k);
        if (thMo9877f != null) {
            Result2.Companion companion = Result2.INSTANCE;
            objMo9878g = Result3.m27672a(thMo9877f);
        } else {
            Result2.Companion companion2 = Result2.INSTANCE;
            objMo9878g = dispatchedTask.mo9878g(objMo9880k);
        }
        Object objM27668a = Result2.m27668a(objMo9878g);
        if (!z9) {
            continuation.resumeWith(objM27668a);
            return;
        }
        Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation<T> continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        CoroutineContext4 context = continuation2.getContext();
        Object objM11914c = ThreadContext.m11914c(context, obj);
        CoroutineContext2<?> coroutineContext2M9828g = objM11914c != ThreadContext.f10488a ? CoroutineContext.m9828g(continuation2, context, objM11914c) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(objM27668a);
            Unit unit = Unit.f31232a;
        } finally {
            if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                ThreadContext.m11912a(context, objM11914c);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9885e(DispatchedTask<?> dispatchedTask) {
        AbstractC1733X abstractC1733XM9849b = C1713I0.f8469a.m9849b();
        if (abstractC1733XM9849b.m9899T0()) {
            abstractC1733XM9849b.m9896P0(dispatchedTask);
            return;
        }
        abstractC1733XM9849b.m9898R0(true);
        try {
            m9884d(dispatchedTask, dispatchedTask.mo9876c(), true);
            do {
            } while (abstractC1733XM9849b.m9902W0());
        } catch (Throwable th) {
            try {
                dispatchedTask.m9879i(th, null);
            } finally {
                abstractC1733XM9849b.m9895N(true);
            }
        }
    }
}
