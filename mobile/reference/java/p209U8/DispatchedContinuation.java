package p209U8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p159P8.AbstractC1733X;
import p159P8.C1713I0;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuationImpl5;
import p159P8.CompletedWithCancellation;
import p159P8.CompletionState;
import p159P8.CoroutineDispatcher;
import p159P8.DebugStrings;
import p159P8.DispatchedTask;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p400l7.CoroutineStackFrame;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.j, reason: use source file name */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u0016H\u0010¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00028\u0000H\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u001e\u00102\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0013\u00100\u0012\u0004\b1\u0010\u0010R\u0014\u00103\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u00100R\u0014\u0010'\u001a\u00020&8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u001c\u00108\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0014R\u0013\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0>8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"}, m34209d2 = {"LU8/j;", "T", "LP8/P;", "Ll7/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lj7/d;", "LP8/D;", "dispatcher", "continuation", "<init>", "(LP8/D;Lj7/d;)V", "", "q", "()Z", "Le7/E;", "l", "()V", "s", "LP8/m;", "m", "()LP8/m;", "LP8/l;", "", "t", "(LP8/l;)Ljava/lang/Throwable;", "cause", "r", "(Ljava/lang/Throwable;)Z", "", "k", "()Ljava/lang/Object;", "Le7/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "value", "n", "(Lj7/g;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "LP8/D;", "Lj7/d;", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "countOrElement", "getContext", "()Lj7/g;", "getCallerFrame", "()Ll7/e;", "callerFrame", "c", "()Lj7/d;", "delegate", "p", "reusableCancellableContinuation", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T> {

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f10514o = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Continuation<T> continuation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public DispatchedContinuation(CoroutineDispatcher coroutineDispatcher, Continuation<? super T> continuation) {
        super(-1);
        this.dispatcher = coroutineDispatcher;
        this.continuation = continuation;
        this._state = DispatchedContinuation2.f10519a;
        this.countOrElement = ThreadContext.m11913b(getContext());
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo9875a(Object takenState, Throwable cause) {
        if (takenState instanceof CompletedWithCancellation) {
            ((CompletedWithCancellation) takenState).onCancellation.invoke(cause);
        }
    }

    @Override // p400l7.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.continuation;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p378j7.Continuation
    public CoroutineContext4 getContext() {
        return this.continuation.getContext();
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: k */
    public Object mo9880k() {
        Object obj = this._state;
        this._state = DispatchedContinuation2.f10519a;
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m11955l() {
        while (f10514o.get(this) == DispatchedContinuation2.f10520b) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final CancellableContinuationImpl5<T> m11956m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10514o;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f10514o.set(this, DispatchedContinuation2.f10520b);
                return null;
            }
            if (obj instanceof CancellableContinuationImpl5) {
                if (C3056a.m14866a(f10514o, this, obj, DispatchedContinuation2.f10520b)) {
                    return (CancellableContinuationImpl5) obj;
                }
            } else if (obj != DispatchedContinuation2.f10520b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11957n(CoroutineContext4 context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(context, this);
    }

    /* JADX INFO: renamed from: p */
    public final CancellableContinuationImpl5<?> m11958p() {
        Object obj = f10514o.get(this);
        if (obj instanceof CancellableContinuationImpl5) {
            return (CancellableContinuationImpl5) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m11959q() {
        return f10514o.get(this) != null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11960r(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10514o;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = DispatchedContinuation2.f10520b;
            if (Intrinsics3.m34262b(obj, symbol)) {
                if (C3056a.m14866a(f10514o, this, symbol, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C3056a.m14866a(f10514o, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // p378j7.Continuation
    public void resumeWith(Object result) {
        CoroutineContext4 context = this.continuation.getContext();
        Object objM9818d = CompletionState.m9818d(result, null, 1, null);
        if (this.dispatcher.isDispatchNeeded(context)) {
            this._state = objM9818d;
            this.resumeMode = 0;
            this.dispatcher.dispatch(context, this);
            return;
        }
        AbstractC1733X abstractC1733XM9849b = C1713I0.f8469a.m9849b();
        if (abstractC1733XM9849b.m9899T0()) {
            this._state = objM9818d;
            this.resumeMode = 0;
            abstractC1733XM9849b.m9896P0(this);
            return;
        }
        abstractC1733XM9849b.m9898R0(true);
        try {
            CoroutineContext4 context2 = getContext();
            Object objM11914c = ThreadContext.m11914c(context2, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                Unit unit = Unit.f31232a;
                ThreadContext.m11912a(context2, objM11914c);
                while (abstractC1733XM9849b.m9902W0()) {
                }
            } catch (Throwable th) {
                ThreadContext.m11912a(context2, objM11914c);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m9879i(th2, null);
            } finally {
                abstractC1733XM9849b.m9895N(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11961s() {
        m11955l();
        CancellableContinuationImpl5<?> cancellableContinuationImpl5M11958p = m11958p();
        if (cancellableContinuationImpl5M11958p != null) {
            cancellableContinuationImpl5M11958p.m9987r();
        }
    }

    /* JADX INFO: renamed from: t */
    public final Throwable m11962t(CancellableContinuation2<?> continuation) {
        Symbol symbol;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10514o;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            symbol = DispatchedContinuation2.f10520b;
            if (obj != symbol) {
                if (obj instanceof Throwable) {
                    if (C3056a.m14866a(f10514o, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C3056a.m14866a(f10514o, this, symbol, continuation));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + DebugStrings.m9854c(this.continuation) + ']';
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: c */
    public Continuation<T> mo9876c() {
        return this;
    }
}
