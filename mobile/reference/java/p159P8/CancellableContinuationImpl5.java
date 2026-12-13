package p159P8;

import androidx.concurrent.futures.C3056a;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p209U8.ConcurrentLinkedList;
import p209U8.DispatchedContinuation;
import p209U8.Symbol;
import p323e7.ExceptionsH;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.CoroutineStackFrame;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.m, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J)\u0010(\u001a\u00020'2\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160%j\u0002`&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,JK\u00101\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0002¢\u0006\u0004\b3\u00104J;\u00106\u001a\u0004\u0018\u0001052\b\u0010.\u001a\u0004\u0018\u00010\u001e2\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0016H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\rH\u0001¢\u0006\u0004\b>\u0010\u000fJ\u0011\u0010?\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00162\b\u0010A\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bD\u0010\u0013J\u0017\u0010E\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020'2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bG\u0010HJ)\u0010I\u001a\u00020\u00162\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00102\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bO\u0010@J\u000f\u0010P\u001a\u00020\u0016H\u0000¢\u0006\u0004\bP\u0010<J \u0010S\u001a\u00020\u00162\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0016ø\u0001\u0000¢\u0006\u0004\bS\u0010!J-\u0010U\u001a\u00020\u00162\u0006\u0010T\u001a\u00028\u00002\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0016¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010YJ)\u0010Z\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160%j\u0002`&H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\\\u0010<J9\u0010]\u001a\u0004\u0018\u00010\u001e2\u0006\u0010T\u001a\u00028\u00002\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u00162\u0006\u0010_\u001a\u00020\u001eH\u0016¢\u0006\u0004\b`\u0010!J\u001f\u0010a\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\ba\u0010bJ\u001b\u0010c\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020eH\u0014¢\u0006\u0004\bh\u0010gR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010p\u001a\u00020l8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010m\u001a\u0004\bn\u0010oR\u0016\u0010r\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u001dR\u0014\u0010t\u001a\u00020e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010gR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bu\u0010@R\u0014\u0010w\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u000fR\u001c\u0010z\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u000b\u0010|\u001a\u00020{8\u0002X\u0082\u0004R\u0013\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0}8\u0002X\u0082\u0004R\u0013\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0}8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0080\u0001"}, m34209d2 = {"LP8/m;", "T", "LP8/P;", "LP8/l;", "Ll7/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "LP8/M0;", "Lj7/d;", "delegate", "", "resumeMode", "<init>", "(Lj7/d;I)V", "", "D", "()Z", "", "cause", "q", "(Ljava/lang/Throwable;)Z", "LU8/C;", "segment", "Le7/E;", "p", "(LU8/C;Ljava/lang/Throwable;)V", "P", "N", "LP8/U;", "A", "()LP8/U;", "", "handler", "B", "(Ljava/lang/Object;)V", "state", "F", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "LP8/j;", "E", "(Lkotlin/jvm/functions/Function1;)LP8/j;", "mode", "t", "(I)V", "LP8/A0;", "proposedUpdate", "onCancellation", "idempotent", "M", "(LP8/A0;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;", "K", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)V", "LU8/F;", "O", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LU8/F;", "", "l", "(Ljava/lang/Object;)Ljava/lang/Void;", "s", "()V", "z", "J", "k", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "j", "H", "(Ljava/lang/Throwable;)V", "m", "(LP8/j;Ljava/lang/Throwable;)V", "n", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;)V", "LP8/n0;", "parent", "u", "(LP8/n0;)Ljava/lang/Throwable;", "w", "I", "Le7/o;", "result", "resumeWith", "value", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "index", "b", "(LU8/C;I)V", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "r", "e", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "token", "o", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "G", "Lj7/d;", "c", "()Lj7/d;", "Lj7/g;", "Lj7/g;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "v", "parentHandle", "y", "stateDebugRepresentation", "x", "C", "isCompleted", "getCallerFrame", "()Ll7/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_parentHandle", "_state", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class CancellableContinuationImpl5<T> extends DispatchedTask<T> implements CancellableContinuation2<T>, CoroutineStackFrame, Waiter2 {

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f8515m = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl5.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: n */
    public static final AtomicReferenceFieldUpdater f8516n = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl5.class, Object.class, "_state");

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f8517o = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl5.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Continuation<T> delegate;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX WARN: Multi-variable type inference failed */
    public CancellableContinuationImpl5(Continuation<? super T> continuation, int i10) {
        super(i10);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex = 536870911;
        this._state = CancellableContinuationImpl2.f8502e;
    }

    /* JADX INFO: renamed from: D */
    private final boolean m9966D() {
        if (DispatchedTask2.m9883c(this.resumeMode)) {
            Continuation<T> continuation = this.delegate;
            Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((DispatchedContinuation) continuation).m11959q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m9967L(CancellableContinuationImpl5 cancellableContinuationImpl5, Object obj, int i10, Function1 function1, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        cancellableContinuationImpl5.m9977K(obj, i10, function1);
    }

    /* JADX INFO: renamed from: A */
    public final Job2 m9968A() {
        Job3 job3 = (Job3) getContext().get(Job3.INSTANCE);
        if (job3 == null) {
            return null;
        }
        Job2 job2M10005d = Job3.a.m10005d(job3, true, false, new C1768q(this), 2, null);
        C3056a.m14866a(f8517o, this, null, job2M10005d);
        return job2M10005d;
    }

    /* JADX INFO: renamed from: B */
    public final void m9969B(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof CancellableContinuationImpl2) {
                if (C3056a.m14866a(f8516n, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof CancellableContinuationImpl3) || (obj instanceof ConcurrentLinkedList)) {
                m9972F(handler, obj);
            } else {
                if (obj instanceof CompletionState3) {
                    CompletionState3 completionState3 = (CompletionState3) obj;
                    if (!completionState3.m10102b()) {
                        m9972F(handler, obj);
                    }
                    if (obj instanceof CompletionState2) {
                        if (!(obj instanceof CompletionState3)) {
                            completionState3 = null;
                        }
                        Throwable th = completionState3 != null ? completionState3.cause : null;
                        if (handler instanceof CancellableContinuationImpl3) {
                            m9983m((CancellableContinuationImpl3) handler, th);
                            return;
                        } else {
                            Intrinsics3.m34265e(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m9985p((ConcurrentLinkedList) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        m9972F(handler, obj);
                    }
                    if (handler instanceof ConcurrentLinkedList) {
                        return;
                    }
                    Intrinsics3.m34265e(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    CancellableContinuationImpl3 cancellableContinuationImpl3 = (CancellableContinuationImpl3) handler;
                    if (completedContinuation.m10091c()) {
                        m9983m(cancellableContinuationImpl3, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (C3056a.m14866a(f8516n, this, obj, CompletedContinuation.m10089b(completedContinuation, null, cancellableContinuationImpl3, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof ConcurrentLinkedList) {
                        return;
                    }
                    Intrinsics3.m34265e(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (C3056a.m14866a(f8516n, this, obj, new CompletedContinuation(obj, (CancellableContinuationImpl3) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public boolean m9970C() {
        return !(m9993x() instanceof CancellableContinuationImpl);
    }

    /* JADX INFO: renamed from: E */
    public final CancellableContinuationImpl3 m9971E(Function1<? super Throwable, Unit> handler) {
        return handler instanceof CancellableContinuationImpl3 ? (CancellableContinuationImpl3) handler : new CancellableContinuationImpl4(handler);
    }

    /* JADX INFO: renamed from: F */
    public final void m9972F(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: renamed from: G */
    public String m9973G() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: H */
    public final void m9974H(Throwable cause) {
        if (m9986q(cause)) {
            return;
        }
        mo9964j(cause);
        m9988s();
    }

    /* JADX INFO: renamed from: I */
    public final void m9975I() {
        Throwable thM11962t;
        Continuation<T> continuation = this.delegate;
        DispatchedContinuation dispatchedContinuation = continuation instanceof DispatchedContinuation ? (DispatchedContinuation) continuation : null;
        if (dispatchedContinuation == null || (thM11962t = dispatchedContinuation.m11962t(this)) == null) {
            return;
        }
        m9987r();
        mo9964j(thM11962t);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m9976J() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            m9987r();
            return false;
        }
        f8515m.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, CancellableContinuationImpl2.f8502e);
        return true;
    }

    /* JADX INFO: renamed from: K */
    public final void m9977K(Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                if (obj instanceof CompletionState2) {
                    CompletionState2 completionState2 = (CompletionState2) obj;
                    if (completionState2.m10010c()) {
                        if (onCancellation != null) {
                            m9984n(onCancellation, completionState2.cause);
                            return;
                        }
                        return;
                    }
                }
                m9982l(proposedUpdate);
                throw new ExceptionsH();
            }
        } while (!C3056a.m14866a(f8516n, this, obj, m9978M((CancellableContinuationImpl) obj, proposedUpdate, resumeMode, onCancellation, null)));
        m9988s();
        m9989t(resumeMode);
    }

    /* JADX INFO: renamed from: M */
    public final Object m9978M(CancellableContinuationImpl state, Object proposedUpdate, int resumeMode, Function1<? super Throwable, Unit> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof CompletionState3) {
            return proposedUpdate;
        }
        if (!DispatchedTask2.m9882b(resumeMode) && idempotent == null) {
            return proposedUpdate;
        }
        if (onCancellation == null && !(state instanceof CancellableContinuationImpl3) && idempotent == null) {
            return proposedUpdate;
        }
        return new CompletedContinuation(proposedUpdate, state instanceof CancellableContinuationImpl3 ? (CancellableContinuationImpl3) state : null, onCancellation, idempotent, null, 16, null);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m9979N() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8515m;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f8515m.compareAndSet(this, i10, BasicMeasure.EXACTLY + (536870911 & i10)));
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final Symbol m9980O(Object proposedUpdate, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                if ((obj instanceof CompletedContinuation) && idempotent != null && ((CompletedContinuation) obj).idempotentResume == idempotent) {
                    return CancellableContinuationImpl6.f8521a;
                }
                return null;
            }
        } while (!C3056a.m14866a(f8516n, this, obj, m9978M((CancellableContinuationImpl) obj, proposedUpdate, this.resumeMode, onCancellation, idempotent)));
        m9988s();
        return CancellableContinuationImpl6.f8521a;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m9981P() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8515m;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f8515m.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo9875a(Object takenState, Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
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
                if (!(!completedContinuation.m10091c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (C3056a.m14866a(f8516n, this, obj, CompletedContinuation.m10089b(completedContinuation, null, null, null, null, cause, 15, null))) {
                    completedContinuation.m10092d(this, cause);
                    return;
                }
            } else if (C3056a.m14866a(f8516n, this, obj, new CompletedContinuation(obj, null, null, null, cause, 14, null))) {
                return;
            }
        }
    }

    @Override // p159P8.Waiter2
    /* JADX INFO: renamed from: b */
    public void mo9869b(ConcurrentLinkedList<?> segment, int index) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8515m;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + index));
        m9969B(segment);
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: c */
    public final Continuation<T> mo9876c() {
        return this.delegate;
    }

    @Override // p159P8.CancellableContinuation2
    /* JADX INFO: renamed from: d */
    public void mo9961d(Function1<? super Throwable, Unit> handler) {
        m9969B(m9971E(handler));
    }

    @Override // p159P8.CancellableContinuation2
    /* JADX INFO: renamed from: e */
    public Object mo9962e(T value, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
        return m9980O(value, idempotent, onCancellation);
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: f */
    public Throwable mo9877f(Object state) {
        Throwable thMo9877f = super.mo9877f(state);
        if (thMo9877f != null) {
            return thMo9877f;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: g */
    public <T> T mo9878g(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // p400l7.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // p378j7.Continuation
    public CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p159P8.CancellableContinuation2
    /* JADX INFO: renamed from: h */
    public void mo9963h(T value, Function1<? super Throwable, Unit> onCancellation) {
        m9977K(value, this.resumeMode, onCancellation);
    }

    @Override // p159P8.CancellableContinuation2
    /* JADX INFO: renamed from: j */
    public boolean mo9964j(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8516n;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof CancellableContinuationImpl)) {
                return false;
            }
        } while (!C3056a.m14866a(f8516n, this, obj, new CompletionState2(this, cause, (obj instanceof CancellableContinuationImpl3) || (obj instanceof ConcurrentLinkedList))));
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) obj;
        if (cancellableContinuationImpl instanceof CancellableContinuationImpl3) {
            m9983m((CancellableContinuationImpl3) obj, cause);
        } else if (cancellableContinuationImpl instanceof ConcurrentLinkedList) {
            m9985p((ConcurrentLinkedList) obj, cause);
        }
        m9988s();
        m9989t(this.resumeMode);
        return true;
    }

    @Override // p159P8.DispatchedTask
    /* JADX INFO: renamed from: k */
    public Object mo9880k() {
        return m9993x();
    }

    /* JADX INFO: renamed from: l */
    public final Void m9982l(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    /* JADX INFO: renamed from: m */
    public final void m9983m(CancellableContinuationImpl3 handler, Throwable cause) {
        try {
            handler.mo9889d(cause);
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m9837a(getContext(), new C1786z("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9984n(Function1<? super Throwable, Unit> onCancellation, Throwable cause) {
        try {
            onCancellation.invoke(cause);
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m9837a(getContext(), new C1786z("Exception in resume onCancellation handler for " + this, th));
        }
    }

    @Override // p159P8.CancellableContinuation2
    /* JADX INFO: renamed from: o */
    public void mo9965o(Object token) {
        m9989t(this.resumeMode);
    }

    /* JADX INFO: renamed from: p */
    public final void m9985p(ConcurrentLinkedList<?> segment, Throwable cause) {
        int i10 = f8515m.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            segment.mo10523o(i10, cause, getContext());
        } catch (Throwable th) {
            CoroutineExceptionHandler2.m9837a(getContext(), new C1786z("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m9986q(Throwable cause) {
        if (!m9966D()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics3.m34265e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((DispatchedContinuation) continuation).m11960r(cause);
    }

    /* JADX INFO: renamed from: r */
    public final void m9987r() {
        Job2 job2M9991v = m9991v();
        if (job2M9991v == null) {
            return;
        }
        job2M9991v.dispose();
        f8517o.set(this, Job7.f8559e);
    }

    @Override // p378j7.Continuation
    public void resumeWith(Object result) {
        m9967L(this, CompletionState.m9816b(result, this), this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m9988s() {
        if (m9966D()) {
            return;
        }
        m9987r();
    }

    /* JADX INFO: renamed from: t */
    public final void m9989t(int mode) {
        if (m9979N()) {
            return;
        }
        DispatchedTask2.m9881a(this, mode);
    }

    public String toString() {
        return m9973G() + CoreConstants.LEFT_PARENTHESIS_CHAR + DebugStrings.m9854c(this.delegate) + "){" + m9994y() + "}@" + DebugStrings.m9853b(this);
    }

    /* JADX INFO: renamed from: u */
    public Throwable m9990u(Job3 parent) {
        return parent.mo9996D();
    }

    /* JADX INFO: renamed from: v */
    public final Job2 m9991v() {
        return (Job2) f8517o.get(this);
    }

    /* JADX INFO: renamed from: w */
    public final Object m9992w() {
        Job3 job3;
        boolean zM9966D = m9966D();
        if (m9981P()) {
            if (m9991v() == null) {
                m9968A();
            }
            if (zM9966D) {
                m9975I();
            }
            return Intrinsics2.m33856d();
        }
        if (zM9966D) {
            m9975I();
        }
        Object objM9993x = m9993x();
        if (objM9993x instanceof CompletionState3) {
            throw ((CompletionState3) objM9993x).cause;
        }
        if (!DispatchedTask2.m9882b(this.resumeMode) || (job3 = (Job3) getContext().get(Job3.INSTANCE)) == null || job3.mo9929f()) {
            return mo9878g(objM9993x);
        }
        CancellationException cancellationExceptionMo9996D = job3.mo9996D();
        mo9875a(objM9993x, cancellationExceptionMo9996D);
        throw cancellationExceptionMo9996D;
    }

    /* JADX INFO: renamed from: x */
    public final Object m9993x() {
        return f8516n.get(this);
    }

    /* JADX INFO: renamed from: y */
    public final String m9994y() {
        Object objM9993x = m9993x();
        if (objM9993x instanceof CancellableContinuationImpl) {
            return "Active";
        }
        return objM9993x instanceof CompletionState2 ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: z */
    public void m9995z() {
        Job2 job2M9968A = m9968A();
        if (job2M9968A != null && m9970C()) {
            job2M9968A.dispose();
            f8517o.set(this, Job7.f8559e);
        }
    }
}
