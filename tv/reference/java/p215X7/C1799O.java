package p215X7;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p267c8.DispatchedContinuation2;
import p267c8.Scopes;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.O */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014R\u000b\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¨\u0006\u0017"}, m19802d2 = {"LX7/O;", "T", "Lc8/B;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lr6/d;", "uCont", "<init>", "(Lr6/g;Lr6/d;)V", "", "L0", "()Z", "K0", "", "state", "Lm6/E;", "v", "(Ljava/lang/Object;)V", "F0", "J0", "()Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicInt;", "_decision", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1799O<T> extends Scopes<T> {

    /* JADX INFO: renamed from: l */
    public static final AtomicIntegerFieldUpdater f6427l = AtomicIntegerFieldUpdater.newUpdater(C1799O.class, "_decision");
    private volatile int _decision;

    public C1799O(CoroutineContext4 coroutineContext4, Continuation<? super T> continuation) {
        super(coroutineContext4, continuation);
    }

    /* JADX INFO: renamed from: K0 */
    private final boolean m7859K0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6427l;
        do {
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 != 0) {
                if (i9 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f6427l.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: L0 */
    private final boolean m7860L0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6427l;
        do {
            int i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 != 0) {
                if (i9 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f6427l.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p267c8.Scopes, p215X7.AbstractCoroutine
    /* JADX INFO: renamed from: F0 */
    public void mo7844F0(Object state) {
        if (m7859K0()) {
            return;
        }
        DispatchedContinuation2.m10387c(IntrinsicsJvm.m23915c(this.uCont), CompletionState.m7804a(state, this.uCont), null, 2, null);
    }

    /* JADX INFO: renamed from: J0 */
    public final Object m7861J0() {
        if (m7860L0()) {
            return Intrinsics3.m23916d();
        }
        Object objM8089h = C1854v0.m8089h(m8037R());
        if (objM8089h instanceof CompletionState3) {
            throw ((CompletionState3) objM8089h).cause;
        }
        return objM8089h;
    }

    @Override // p267c8.Scopes, p215X7.C1852u0
    /* JADX INFO: renamed from: v */
    public void mo7862v(Object state) {
        mo7844F0(state);
    }
}
