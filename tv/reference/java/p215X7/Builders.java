package p215X7;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.locks.LockSupport;
import p376m6.Unit;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.e, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"LX7/e;", "T", "LX7/a;", "Lr6/g;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "LX7/X;", "eventLoop", "<init>", "(Lr6/g;Ljava/lang/Thread;LX7/X;)V", "", "state", "Lm6/E;", "v", "(Ljava/lang/Object;)V", "J0", "()Ljava/lang/Object;", "k", "Ljava/lang/Thread;", "l", "LX7/X;", "", "a0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Builders<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Thread blockedThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final AbstractC1808X eventLoop;

    public Builders(CoroutineContext4 coroutineContext4, Thread thread, AbstractC1808X abstractC1808X) {
        super(coroutineContext4, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC1808X;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J0 */
    public final T m7935J0() throws Throwable {
        Unit unit;
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        if (abstractTimeSourceM7932a != null) {
            abstractTimeSourceM7932a.m7924c();
        }
        try {
            AbstractC1808X abstractC1808X = this.eventLoop;
            if (abstractC1808X != null) {
                AbstractC1808X.m7882N0(abstractC1808X, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC1808X abstractC1808X2 = this.eventLoop;
                    long jMo7890Q0 = abstractC1808X2 != null ? abstractC1808X2.mo7890Q0() : LocationRequestCompat.PASSIVE_INTERVAL;
                    if (m8040Z()) {
                        AbstractC1808X abstractC1808X3 = this.eventLoop;
                        if (abstractC1808X3 != null) {
                            AbstractC1808X.m7881A0(abstractC1808X3, false, 1, null);
                        }
                        AbstractTimeSource abstractTimeSourceM7932a2 = AbstractTimeSource2.m7932a();
                        if (abstractTimeSourceM7932a2 != null) {
                            abstractTimeSourceM7932a2.m7928g();
                        }
                        T t9 = (T) C1854v0.m8089h(m8037R());
                        CompletionState3 completionState3 = t9 instanceof CompletionState3 ? (CompletionState3) t9 : null;
                        if (completionState3 == null) {
                            return t9;
                        }
                        throw completionState3.cause;
                    }
                    AbstractTimeSource abstractTimeSourceM7932a3 = AbstractTimeSource2.m7932a();
                    if (abstractTimeSourceM7932a3 != null) {
                        abstractTimeSourceM7932a3.m7923b(this, jMo7890Q0);
                        unit = Unit.f18551a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LockSupport.parkNanos(this, jMo7890Q0);
                    }
                } catch (Throwable th) {
                    AbstractC1808X abstractC1808X4 = this.eventLoop;
                    if (abstractC1808X4 != null) {
                        AbstractC1808X.m7881A0(abstractC1808X4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m8058w(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractTimeSource abstractTimeSourceM7932a4 = AbstractTimeSource2.m7932a();
            if (abstractTimeSourceM7932a4 != null) {
                abstractTimeSourceM7932a4.m7928g();
            }
            throw th2;
        }
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: a0 */
    public boolean mo7936a0() {
        return true;
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: v */
    public void mo7862v(Object state) {
        Unit unit;
        if (Intrinsics.m19854a(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        if (abstractTimeSourceM7932a != null) {
            abstractTimeSourceM7932a.m7927f(thread);
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit == null) {
            LockSupport.unpark(thread);
        }
    }
}
