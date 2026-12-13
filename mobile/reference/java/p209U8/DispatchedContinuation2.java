package p209U8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import p159P8.AbstractC1733X;
import p159P8.C1713I0;
import p159P8.CompletionState;
import p159P8.CoroutineContext;
import p159P8.CoroutineContext2;
import p159P8.Job3;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U8.k, reason: use source file name */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m34209d2 = {"T", "Lj7/d;", "Le7/o;", "result", "Lkotlin/Function1;", "", "Le7/E;", "onCancellation", "b", "(Lj7/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "LU8/j;", "", DateTokenConverter.CONVERTER_KEY, "(LU8/j;)Z", "LU8/F;", "a", "LU8/F;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class DispatchedContinuation2 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f10519a = new Symbol("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final Symbol f10520b = new Symbol("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final <T> void m11964b(Continuation<? super T> continuation, Object obj, Function1<? super Throwable, Unit> function1) {
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Object objM9817c = CompletionState.m9817c(obj, function1);
        if (dispatchedContinuation.dispatcher.isDispatchNeeded(dispatchedContinuation.getContext())) {
            dispatchedContinuation._state = objM9817c;
            dispatchedContinuation.resumeMode = 1;
            dispatchedContinuation.dispatcher.dispatch(dispatchedContinuation.getContext(), dispatchedContinuation);
            return;
        }
        AbstractC1733X abstractC1733XM9849b = C1713I0.f8469a.m9849b();
        if (abstractC1733XM9849b.m9899T0()) {
            dispatchedContinuation._state = objM9817c;
            dispatchedContinuation.resumeMode = 1;
            abstractC1733XM9849b.m9896P0(dispatchedContinuation);
            return;
        }
        abstractC1733XM9849b.m9898R0(true);
        try {
            Job3 job3 = (Job3) dispatchedContinuation.getContext().get(Job3.INSTANCE);
            if (job3 == null || job3.mo9929f()) {
                Continuation<T> continuation2 = dispatchedContinuation.continuation;
                Object obj2 = dispatchedContinuation.countOrElement;
                CoroutineContext4 context = continuation2.getContext();
                Object objM11914c = ThreadContext.m11914c(context, obj2);
                CoroutineContext2<?> coroutineContext2M9828g = objM11914c != ThreadContext.f10488a ? CoroutineContext.m9828g(continuation2, context, objM11914c) : null;
                try {
                    dispatchedContinuation.continuation.resumeWith(obj);
                    Unit unit = Unit.f31232a;
                    if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                        ThreadContext.m11912a(context, objM11914c);
                    }
                } catch (Throwable th) {
                    if (coroutineContext2M9828g == null || coroutineContext2M9828g.m9856J0()) {
                        ThreadContext.m11912a(context, objM11914c);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionMo9996D = job3.mo9996D();
                dispatchedContinuation.mo9875a(objM9817c, cancellationExceptionMo9996D);
                Result2.Companion companion = Result2.INSTANCE;
                dispatchedContinuation.resumeWith(Result2.m27668a(Result3.m27672a(cancellationExceptionMo9996D)));
            }
            while (abstractC1733XM9849b.m9902W0()) {
            }
        } catch (Throwable th2) {
            try {
                dispatchedContinuation.m9879i(th2, null);
            } finally {
                abstractC1733XM9849b.m9895N(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m11965c(Continuation continuation, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        m11964b(continuation, obj, function1);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m11966d(DispatchedContinuation<? super Unit> dispatchedContinuation) {
        Unit unit = Unit.f31232a;
        AbstractC1733X abstractC1733XM9849b = C1713I0.f8469a.m9849b();
        if (abstractC1733XM9849b.m9900U0()) {
            return false;
        }
        if (abstractC1733XM9849b.m9899T0()) {
            dispatchedContinuation._state = unit;
            dispatchedContinuation.resumeMode = 1;
            abstractC1733XM9849b.m9896P0(dispatchedContinuation);
            return true;
        }
        abstractC1733XM9849b.m9898R0(true);
        try {
            dispatchedContinuation.run();
            do {
            } while (abstractC1733XM9849b.m9902W0());
        } catch (Throwable th) {
            try {
                dispatchedContinuation.m9879i(th, null);
            } finally {
                abstractC1733XM9849b.m9895N(true);
            }
        }
        return false;
    }
}
