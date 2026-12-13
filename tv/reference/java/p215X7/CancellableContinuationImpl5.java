package p215X7;

import androidx.concurrent.futures.C2335a;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p267c8.ConcurrentLinkedList;
import p267c8.DispatchedContinuation;
import p267c8.Symbol;
import p376m6.ExceptionsH;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.CoroutineStackFrame;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.m, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J)\u0010(\u001a\u00020'2\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160%j\u0002`&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,JK\u00101\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0002¢\u0006\u0004\b3\u00104J;\u00106\u001a\u0004\u0018\u0001052\b\u0010.\u001a\u0004\u0018\u00010\u001e2\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0016H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\rH\u0001¢\u0006\u0004\b>\u0010\u000fJ\u0011\u0010?\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00162\b\u0010A\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bD\u0010\u0013J\u0017\u0010E\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020'2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bG\u0010HJ)\u0010I\u001a\u00020\u00162\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00102\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bO\u0010@J\u000f\u0010P\u001a\u00020\u0016H\u0000¢\u0006\u0004\bP\u0010<J \u0010S\u001a\u00020\u00162\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0016ø\u0001\u0000¢\u0006\u0004\bS\u0010!J-\u0010U\u001a\u00020\u00162\u0006\u0010T\u001a\u00028\u00002\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0016¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010YJ)\u0010Z\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160%j\u0002`&H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\\\u0010<J9\u0010]\u001a\u0004\u0018\u00010\u001e2\u0006\u0010T\u001a\u00028\u00002\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u00162\u0006\u0010_\u001a\u00020\u001eH\u0016¢\u0006\u0004\b`\u0010!J\u001f\u0010a\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\ba\u0010bJ\u001b\u0010c\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020eH\u0014¢\u0006\u0004\bh\u0010gR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010p\u001a\u00020l8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010m\u001a\u0004\bn\u0010oR\u0016\u0010r\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u001dR\u0014\u0010t\u001a\u00020e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010gR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bu\u0010@R\u0014\u0010w\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u000fR\u001c\u0010z\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u000b\u0010|\u001a\u00020{8\u0002X\u0082\u0004R\u0013\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0}8\u0002X\u0082\u0004R\u0013\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0}8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0080\u0001"}, m19802d2 = {"LX7/m;", "T", "LX7/P;", "LX7/l;", "Lt6/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LX7/M0;", "Lr6/d;", "delegate", "", "resumeMode", "<init>", "(Lr6/d;I)V", "", "D", "()Z", "", "cause", "q", "(Ljava/lang/Throwable;)Z", "Lc8/C;", "segment", "Lm6/E;", "o", "(Lc8/C;Ljava/lang/Throwable;)V", "P", "N", "LX7/U;", "A", "()LX7/U;", "", "handler", "B", "(Ljava/lang/Object;)V", "state", "F", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "LX7/j;", "E", "(Lkotlin/jvm/functions/Function1;)LX7/j;", "mode", "t", "(I)V", "LX7/A0;", "proposedUpdate", "onCancellation", "idempotent", "M", "(LX7/A0;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;", "K", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)V", "Lc8/F;", "O", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lc8/F;", "", "l", "(Ljava/lang/Object;)Ljava/lang/Void;", "s", "()V", "z", "J", "k", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "j", "H", "(Ljava/lang/Throwable;)V", "m", "(LX7/j;Ljava/lang/Throwable;)V", "n", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;)V", "LX7/n0;", "parent", "u", "(LX7/n0;)Ljava/lang/Throwable;", "w", "I", "Lm6/o;", "result", "resumeWith", "value", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "index", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "b", "(Lkotlin/jvm/functions/Function1;)V", "r", "c", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "token", "p", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "G", "Lr6/d;", "e", "()Lr6/d;", "Lr6/g;", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "v", "parentHandle", "y", "stateDebugRepresentation", "x", "C", "isCompleted", "getCallerFrame", "()Lt6/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_parentHandle", "_state", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class CancellableContinuationImpl5<T> extends DispatchedTask<T> implements CancellableContinuation2<T>, CoroutineStackFrame, Waiter2 {

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f6462m = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl5.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: n */
    public static final AtomicReferenceFieldUpdater f6463n = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl5.class, Object.class, "_state");

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f6464o = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl5.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Continuation<T> delegate;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX WARN: Multi-variable type inference failed */
    public CancellableContinuationImpl5(Continuation<? super T> continuation, int i9) {
        super(i9);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex = 536870911;
        this._state = CancellableContinuationImpl2.f6449e;
    }

    /* JADX INFO: renamed from: D */
    private final boolean m7955D() {
        if (DispatchedTask2.m7872c(this.resumeMode)) {
            Continuation<T> continuation = this.delegate;
            Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((DispatchedContinuation) continuation).m10381q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m7956L(CancellableContinuationImpl5 cancellableContinuationImpl5, Object obj, int i9, Function1 function1, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        cancellableContinuationImpl5.m7966K(obj, i9, function1);
    }

    /* JADX INFO: renamed from: A */
    public final Job2 m7957A() {
        Job3 job3 = (Job3) getContext().get(Job3.INSTANCE);
        if (job3 == null) {
            return null;
        }
        Job2 job2M7994d = Job3.a.m7994d(job3, true, false, new C1843q(this), 2, null);
        C2335a.m9216a(f6464o, this, null, job2M7994d);
        return job2M7994d;
    }

    /* JADX INFO: renamed from: B */
    public final void m7958B(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof CancellableContinuationImpl2) {
                if (C2335a.m9216a(f6463n, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof CancellableContinuationImpl3) || (obj instanceof ConcurrentLinkedList)) {
                m7961F(handler, obj);
            } else {
                if (obj instanceof CompletionState3) {
                    CompletionState3 completionState3 = (CompletionState3) obj;
                    if (!completionState3.m8091b()) {
                        m7961F(handler, obj);
                    }
                    if (obj instanceof CompletionState2) {
                        if (!(obj instanceof CompletionState3)) {
                            completionState3 = null;
                        }
                        Throwable th = completionState3 != null ? completionState3.cause : null;
                        if (handler instanceof CancellableContinuationImpl3) {
                            m7972m((CancellableContinuationImpl3) handler, th);
                            return;
                        } else {
                            Intrinsics.m19857d(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m7974o((ConcurrentLinkedList) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        m7961F(handler, obj);
                    }
                    if (handler instanceof ConcurrentLinkedList) {
                        return;
                    }
                    Intrinsics.m19857d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    CancellableContinuationImpl3 cancellableContinuationImpl3 = (CancellableContinuationImpl3) handler;
                    if (completedContinuation.m8080c()) {
                        m7972m(cancellableContinuationImpl3, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (C2335a.m9216a(f6463n, this, obj, CompletedContinuation.m8078b(completedContinuation, null, cancellableContinuationImpl3, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof ConcurrentLinkedList) {
                        return;
                    }
                    Intrinsics.m19857d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (C2335a.m9216a(f6463n, this, obj, new CompletedContinuation(obj, (CancellableContinuationImpl3) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public boolean m7959C() {
        return !(m7982x() instanceof CancellableContinuationImpl);
    }

    /* JADX INFO: renamed from: E */
    public final CancellableContinuationImpl3 m7960E(Function1<? super Throwable, Unit> handler) {
        return handler instanceof CancellableContinuationImpl3 ? (CancellableContinuationImpl3) handler : new CancellableContinuationImpl4(handler);
    }

    /* JADX INFO: renamed from: F */
    public final void m7961F(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: renamed from: G */
    public String m7962G() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: H */
    public final void m7963H(Throwable cause) {
        if (m7975q(cause)) {
            return;
        }
        mo7953j(cause);
        m7977s();
    }

    /* JADX INFO: renamed from: I */
    public final void m7964I() {
        Throwable thM10384t;
        Continuation<T> continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thM10384t = dispatchedContinuation.m10384t(this)) == null) {
            return;
        }
        m7976r();
        mo7953j(thM10384t);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m7965J() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            m7976r();
            return false;
        }
        f6462m.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, CancellableContinuationImpl2.f6449e);
        return true;
    }

    /* JADX INFO: renamed from: K */
    public final void m7966K(Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                if (obj instanceof CompletionState2) {
                    CompletionState2 completionState2 = (CompletionState2) obj;
                    if (completionState2.m7999c()) {
                        if (onCancellation != null) {
                            m7973n(onCancellation, completionState2.cause);
                            return;
                        }
                        return;
                    }
                }
                m7971l(proposedUpdate);
                throw new ExceptionsH();
            }
        } while (!C2335a.m9216a(f6463n, this, obj, m7967M((CancellableContinuationImpl) obj, proposedUpdate, resumeMode, onCancellation, null)));
        m7977s();
        m7978t(resumeMode);
    }

    /* JADX INFO: renamed from: M */
    public final Object m7967M(CancellableContinuationImpl state, Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof CompletionState3) {
            return proposedUpdate;
        }
        if (!DispatchedTask2.m7871b(resumeMode) && idempotent == null) {
            return proposedUpdate;
        }
        if (onCancellation == null && !(state instanceof CancellableContinuationImpl3) && idempotent == null) {
            return proposedUpdate;
        }
        return new CompletedContinuation(proposedUpdate, state instanceof CancellableContinuationImpl3 ? (CancellableContinuationImpl3) state : null, onCancellation, idempotent, null, 16, null);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m7968N() {
        int i9;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6462m;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f6462m.compareAndSet(this, i9, BasicMeasure.EXACTLY + (536870911 & i9)));
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final Symbol m7969O(Object proposedUpdate, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                if ((obj instanceof CompletedContinuation) && idempotent != null && ((CompletedContinuation) obj).idempotentResume == idempotent) {
                    return CancellableContinuationImpl6.f6468a;
                }
                return null;
            }
        } while (!C2335a.m9216a(f6463n, this, obj, m7967M((CancellableContinuationImpl) obj, proposedUpdate, this.resumeMode, onCancellation, idempotent)));
        m7977s();
        return CancellableContinuationImpl6.f6468a;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m7970P() {
        int i9;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6462m;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f6462m.compareAndSet(this, i9, 536870912 + (536870911 & i9)));
        return true;
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo7864a(Object takenState, Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof CancellableContinuationImpl) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj instanceof CompletionState3) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (!(!completedContinuation.m8080c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (C2335a.m9216a(f6463n, this, obj, CompletedContinuation.m8078b(completedContinuation, null, null, null, null, cause, 15, null))) {
                    completedContinuation.m8081d(this, cause);
                    return;
                }
            } else if (C2335a.m9216a(f6463n, this, obj, new CompletedContinuation(obj, null, null, null, cause, 14, null))) {
                return;
            }
        }
    }

    @Override // p215X7.CancellableContinuation2
    /* JADX INFO: renamed from: b */
    public void mo7950b(Function1<? super Throwable, Unit> handler) {
        m7958B(m7960E(handler));
    }

    @Override // p215X7.CancellableContinuation2
    /* JADX INFO: renamed from: c */
    public Object mo7951c(T value, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
        return m7969O(value, idempotent, onCancellation);
    }

    @Override // p215X7.Waiter2
    /* JADX INFO: renamed from: d */
    public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
        int i9;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6462m;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            if ((i9 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, ((i9 >> 29) << 29) + index));
        m7958B(segment);
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: e */
    public final Continuation<T> mo7865e() {
        return this.delegate;
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: f */
    public Throwable mo7866f(Object state) {
        Throwable thMo7866f = super.mo7866f(state);
        if (thMo7866f != null) {
            return thMo7866f;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: g */
    public <T> T mo7867g(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // p446t6.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p426r6.Continuation
    public CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p215X7.CancellableContinuation2
    /* JADX INFO: renamed from: h */
    public void mo7952h(T value, Function1<? super Throwable, Unit> onCancellation) {
        m7966K(value, this.resumeMode, onCancellation);
    }

    @Override // p215X7.CancellableContinuation2
    /* JADX INFO: renamed from: j */
    public boolean mo7953j(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6463n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                return false;
            }
        } while (!C2335a.m9216a(f6463n, this, obj, new CompletionState2(this, cause, (obj instanceof CancellableContinuationImpl3) || (obj instanceof ConcurrentLinkedList))));
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) obj;
        if (cancellableContinuationImpl instanceof CancellableContinuationImpl3) {
            m7972m((CancellableContinuationImpl3) obj, cause);
        } else if (cancellableContinuationImpl instanceof ConcurrentLinkedList) {
            m7974o((ConcurrentLinkedList) obj, cause);
        }
        m7977s();
        m7978t(this.resumeMode);
        return true;
    }

    @Override // p215X7.DispatchedTask
    /* JADX INFO: renamed from: k */
    public Object mo7869k() {
        return m7982x();
    }

    /* JADX INFO: renamed from: l */
    public final Void m7971l(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    /* JADX INFO: renamed from: m */
    public final void m7972m(CancellableContinuationImpl3 handler, Throwable cause) {
        try {
            handler.mo7878c(cause);
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m7826a(getContext(), new C1861z("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7973n(Function1<? super Throwable, Unit> onCancellation, Throwable cause) {
        try {
            onCancellation.invoke(cause);
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m7826a(getContext(), new C1861z("Exception in resume onCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7974o(ConcurrentLinkedList<?> segment, Throwable cause) {
        int i9 = f6462m.get(this) & 536870911;
        if (i9 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            segment.mo8636o(i9, cause, getContext());
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m7826a(getContext(), new C1861z("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    @Override // p215X7.CancellableContinuation2
    /* JADX INFO: renamed from: p */
    public void mo7954p(Object token) {
        m7978t(this.resumeMode);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m7975q(Throwable cause) {
        if (!m7955D()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((DispatchedContinuation) continuation).m10382r(cause);
    }

    /* JADX INFO: renamed from: r */
    public final void m7976r() {
        Job2 job2M7980v = m7980v();
        if (job2M7980v == null) {
            return;
        }
        job2M7980v.dispose();
        f6464o.set(this, Job7.f6506e);
    }

    @Override // p426r6.Continuation
    public void resumeWith(Object result) {
        m7956L(this, CompletionState.m7805b(result, this), this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m7977s() {
        if (m7955D()) {
            return;
        }
        m7976r();
    }

    /* JADX INFO: renamed from: t */
    public final void m7978t(int mode) {
        if (m7968N()) {
            return;
        }
        DispatchedTask2.m7870a(this, mode);
    }

    public String toString() {
        return m7962G() + CoreConstants.LEFT_PARENTHESIS_CHAR + DebugStrings.m7843c(this.delegate) + "){" + m7983y() + "}@" + DebugStrings.m7842b(this);
    }

    /* JADX INFO: renamed from: u */
    public Throwable m7979u(Job3 parent) {
        return parent.mo7985B();
    }

    /* JADX INFO: renamed from: v */
    public final Job2 m7980v() {
        return (Job2) f6464o.get(this);
    }

    /* JADX INFO: renamed from: w */
    public final Object m7981w() {
        Job3 job3;
        boolean zM7955D = m7955D();
        if (m7970P()) {
            if (m7980v() == null) {
                m7957A();
            }
            if (zM7955D) {
                m7964I();
            }
            return Intrinsics3.m23916d();
        }
        if (zM7955D) {
            m7964I();
        }
        Object objM7982x = m7982x();
        if (objM7982x instanceof CompletionState3) {
            throw ((CompletionState3) objM7982x).cause;
        }
        if (!DispatchedTask2.m7871b(this.resumeMode) || (job3 = (Job3) getContext().get(Job3.INSTANCE)) == null || job3.mo7918f()) {
            return mo7867g(objM7982x);
        }
        CancellationException cancellationExceptionMo7985B = job3.mo7985B();
        mo7864a(objM7982x, cancellationExceptionMo7985B);
        throw cancellationExceptionMo7985B;
    }

    /* JADX INFO: renamed from: x */
    public final Object m7982x() {
        return f6463n.get(this);
    }

    /* JADX INFO: renamed from: y */
    public final String m7983y() {
        Object objM7982x = m7982x();
        if (objM7982x instanceof CancellableContinuationImpl) {
            return "Active";
        }
        return objM7982x instanceof CompletionState2 ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: z */
    public void m7984z() {
        Job2 job2M7957A = m7957A();
        if (job2M7957A != null && m7959C()) {
            job2M7957A.dispose();
            f6464o.set(this, Job7.f6506e);
        }
    }
}
