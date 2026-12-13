package p267c8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p215X7.AbstractC1808X;
import p215X7.C1788I0;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuationImpl5;
import p215X7.CompletedWithCancellation;
import p215X7.CompletionState;
import p215X7.CoroutineDispatcher;
import p215X7.DebugStrings;
import p215X7.DispatchedTask;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p446t6.CoroutineStackFrame;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c8.j, reason: use source file name */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u0016H\u0010¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00028\u0000H\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u001e\u00102\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0013\u00100\u0012\u0004\b1\u0010\u0010R\u0014\u00103\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u00100R\u0014\u0010'\u001a\u00020&8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u001c\u00108\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0014R\u0013\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0>8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"}, m19802d2 = {"Lc8/j;", "T", "LX7/P;", "Lt6/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lr6/d;", "LX7/D;", "dispatcher", "continuation", "<init>", "(LX7/D;Lr6/d;)V", "", "q", "()Z", "Lm6/E;", "l", "()V", "s", "LX7/m;", "m", "()LX7/m;", "LX7/l;", "", "t", "(LX7/l;)Ljava/lang/Throwable;", "cause", "r", "(Ljava/lang/Throwable;)Z", "", "k", "()Ljava/lang/Object;", "Lm6/o;", "result", "resumeWith", "(Ljava/lang/Object;)V", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "value", "n", "(Lr6/g;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "LX7/D;", "Lr6/d;", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "countOrElement", "getContext", "()Lr6/g;", "getCallerFrame", "()Lt6/e;", "callerFrame", "e", "()Lr6/d;", "delegate", "o", "reusableCancellableContinuation", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T> {

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f8591o = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation");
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
        this._state = DispatchedContinuation2.f8596a;
        this.countOrElement = ThreadContext.m10335b(getContext());
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo7864a(Object takenState, Throwable cause) {
        if (takenState instanceof CompletedWithCancellation) {
            ((CompletedWithCancellation) takenState).onCancellation.invoke(cause);
        }
    }

    @Override // p446t6.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.continuation;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p426r6.Continuation
    public CoroutineContext4 getContext() {
        return this.continuation.getContext();
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: k */
    public Object mo7869k() {
        Object obj = this._state;
        this._state = DispatchedContinuation2.f8596a;
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m10377l() {
        while (f8591o.get(this) == DispatchedContinuation2.f8597b) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final CancellableContinuationImpl5<T> m10378m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8591o;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f8591o.set(this, DispatchedContinuation2.f8597b);
                return null;
            }
            if (obj instanceof CancellableContinuationImpl5) {
                if (C2335a.m9216a(f8591o, this, obj, DispatchedContinuation2.f8597b)) {
                    return (CancellableContinuationImpl5) obj;
                }
            } else if (obj != DispatchedContinuation2.f8597b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m10379n(CoroutineContext4 context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(context, this);
    }

    /* JADX INFO: renamed from: o */
    public final CancellableContinuationImpl5<?> m10380o() {
        Object obj = f8591o.get(this);
        if (obj instanceof CancellableContinuationImpl5) {
            return (CancellableContinuationImpl5) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10381q() {
        return f8591o.get(this) != null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m10382r(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8591o;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = DispatchedContinuation2.f8597b;
            if (Intrinsics.m19854a(obj, symbol)) {
                if (C2335a.m9216a(f8591o, this, symbol, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C2335a.m9216a(f8591o, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // p426r6.Continuation
    public void resumeWith(Object result) {
        CoroutineContext4 context = this.continuation.getContext();
        Object objM7807d = CompletionState.m7807d(result, null, 1, null);
        if (this.dispatcher.isDispatchNeeded(context)) {
            this._state = objM7807d;
            this.resumeMode = 0;
            this.dispatcher.dispatch(context, this);
            return;
        }
        AbstractC1808X abstractC1808XM7838b = C1788I0.f6416a.m7838b();
        if (abstractC1808XM7838b.m7888O0()) {
            this._state = objM7807d;
            this.resumeMode = 0;
            abstractC1808XM7838b.m7884H0(this);
            return;
        }
        abstractC1808XM7838b.m7886M0(true);
        try {
            CoroutineContext4 context2 = getContext();
            Object objM10336c = ThreadContext.m10336c(context2, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                Unit unit = Unit.f18551a;
                ThreadContext.m10334a(context2, objM10336c);
                while (abstractC1808XM7838b.m7891R0()) {
                }
            } catch (Throwable th) {
                ThreadContext.m10334a(context2, objM10336c);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m7868i(th2, null);
            } finally {
                abstractC1808XM7838b.m7887N(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m10383s() {
        m10377l();
        CancellableContinuationImpl5<?> cancellableContinuationImpl5M10380o = m10380o();
        if (cancellableContinuationImpl5M10380o != null) {
            cancellableContinuationImpl5M10380o.m7976r();
        }
    }

    /* JADX INFO: renamed from: t */
    public final Throwable m10384t(CancellableContinuation2<?> continuation) {
        Symbol symbol;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8591o;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            symbol = DispatchedContinuation2.f8597b;
            if (obj != symbol) {
                if (obj instanceof Throwable) {
                    if (C2335a.m9216a(f8591o, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C2335a.m9216a(f8591o, this, symbol, continuation));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + DebugStrings.m7843c(this.continuation) + ']';
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: e */
    public Continuation<T> mo7865e() {
        return this;
    }
}
