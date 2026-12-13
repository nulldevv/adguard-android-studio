package p159P8;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p209U8.DispatchedContinuation2;
import p209U8.Scopes;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.O */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014R\u000b\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¨\u0006\u0017"}, m34209d2 = {"LP8/O;", "T", "LU8/B;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lj7/d;", "uCont", "<init>", "(Lj7/g;Lj7/d;)V", "", "L0", "()Z", "K0", "", "state", "Le7/E;", "u", "(Ljava/lang/Object;)V", "F0", "J0", "()Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicInt;", "_decision", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1724O<T> extends Scopes<T> {

    /* JADX INFO: renamed from: l */
    public static final AtomicIntegerFieldUpdater f8480l = AtomicIntegerFieldUpdater.newUpdater(C1724O.class, "_decision");
    private volatile int _decision;

    public C1724O(CoroutineContext4 coroutineContext4, Continuation<? super T> continuation) {
        super(coroutineContext4, continuation);
    }

    /* JADX INFO: renamed from: K0 */
    private final boolean m9870K0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8480l;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f8480l.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: L0 */
    private final boolean m9871L0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f8480l;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f8480l.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p209U8.Scopes, p159P8.AbstractCoroutine
    /* JADX INFO: renamed from: F0 */
    public void mo9855F0(Object state) {
        if (m9870K0()) {
            return;
        }
        DispatchedContinuation2.m11965c(IntrinsicsJvm.m33855c(this.uCont), CompletionState.m9815a(state, this.uCont), null, 2, null);
    }

    /* JADX INFO: renamed from: J0 */
    public final Object m9872J0() {
        if (m9871L0()) {
            return Intrinsics2.m33856d();
        }
        Object objM10100h = C1779v0.m10100h(m10048S());
        if (objM10100h instanceof CompletionState3) {
            throw ((CompletionState3) objM10100h).cause;
        }
        return objM10100h;
    }

    @Override // p209U8.Scopes, p159P8.C1777u0
    /* JADX INFO: renamed from: u */
    public void mo9873u(Object state) {
        mo9855F0(state);
    }
}
