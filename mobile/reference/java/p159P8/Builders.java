package p159P8;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.locks.LockSupport;
import p323e7.Unit;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.e, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LP8/e;", "T", "LP8/a;", "Lj7/g;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "LP8/X;", "eventLoop", "<init>", "(Lj7/g;Ljava/lang/Thread;LP8/X;)V", "", "state", "Le7/E;", "u", "(Ljava/lang/Object;)V", "J0", "()Ljava/lang/Object;", "k", "Ljava/lang/Thread;", "l", "LP8/X;", "", "Z", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Builders<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Thread blockedThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final AbstractC1733X eventLoop;

    public Builders(CoroutineContext4 coroutineContext4, Thread thread, AbstractC1733X abstractC1733X) {
        super(coroutineContext4, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC1733X;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J0 */
    public final T m9946J0() throws Throwable {
        Unit unit;
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        if (abstractTimeSourceM9943a != null) {
            abstractTimeSourceM9943a.m9935c();
        }
        try {
            AbstractC1733X abstractC1733X = this.eventLoop;
            if (abstractC1733X != null) {
                AbstractC1733X.m9893S0(abstractC1733X, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC1733X abstractC1733X2 = this.eventLoop;
                    long jMo9901V0 = abstractC1733X2 != null ? abstractC1733X2.mo9901V0() : LocationRequestCompat.PASSIVE_INTERVAL;
                    if (m10051Y()) {
                        AbstractC1733X abstractC1733X3 = this.eventLoop;
                        if (abstractC1733X3 != null) {
                            AbstractC1733X.m9892E0(abstractC1733X3, false, 1, null);
                        }
                        AbstractTimeSource abstractTimeSourceM9943a2 = AbstractTimeSource2.m9943a();
                        if (abstractTimeSourceM9943a2 != null) {
                            abstractTimeSourceM9943a2.m9939g();
                        }
                        T t10 = (T) C1779v0.m10100h(m10048S());
                        CompletionState3 completionState3 = t10 instanceof CompletionState3 ? (CompletionState3) t10 : null;
                        if (completionState3 == null) {
                            return t10;
                        }
                        throw completionState3.cause;
                    }
                    AbstractTimeSource abstractTimeSourceM9943a3 = AbstractTimeSource2.m9943a();
                    if (abstractTimeSourceM9943a3 != null) {
                        abstractTimeSourceM9943a3.m9934b(this, jMo9901V0);
                        unit = Unit.f31232a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        LockSupport.parkNanos(this, jMo9901V0);
                    }
                } catch (Throwable th) {
                    AbstractC1733X abstractC1733X4 = this.eventLoop;
                    if (abstractC1733X4 != null) {
                        AbstractC1733X.m9892E0(abstractC1733X4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m10070w(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractTimeSource abstractTimeSourceM9943a4 = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a4 != null) {
                abstractTimeSourceM9943a4.m9939g();
            }
            throw th2;
        }
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: Z */
    public boolean mo9947Z() {
        return true;
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: u */
    public void mo9873u(Object state) {
        Unit unit;
        if (Intrinsics3.m34262b(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        if (abstractTimeSourceM9943a != null) {
            abstractTimeSourceM9943a.m9938f(thread);
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            LockSupport.unpark(thread);
        }
    }
}
