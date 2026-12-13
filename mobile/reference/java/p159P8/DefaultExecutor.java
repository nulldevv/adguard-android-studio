package p159P8;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p323e7.Unit;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.L, reason: use source file name */
/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010\u0005R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0014\u0010&\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0018R\u0014\u0010(\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0018¨\u0006)"}, m34209d2 = {"LP8/L;", "LP8/Y;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "task", "Le7/E;", "e1", "(Ljava/lang/Runnable;)V", "", "now", "LP8/Y$a;", "delayedTask", "Z0", "(JLP8/Y$a;)V", "shutdown", "run", "t1", "Ljava/lang/Thread;", "p1", "()Ljava/lang/Thread;", "", "s1", "()Z", "o1", "o", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "Y0", "thread", "q1", "isShutDown", "r1", "isShutdownRequested", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class DefaultExecutor extends AbstractC1734Y implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: n */
    public static final DefaultExecutor f8473n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final long KEEP_ALIVE_NANOS;

    static {
        Long l10;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        f8473n = defaultExecutor;
        AbstractC1733X.m9893S0(defaultExecutor, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l10.longValue());
    }

    @Override // p159P8.EventLoop
    /* JADX INFO: renamed from: Y0 */
    public Thread getThread() {
        Thread thread = _thread;
        return thread == null ? m9862p1() : thread;
    }

    @Override // p159P8.EventLoop
    /* JADX INFO: renamed from: Z0 */
    public void mo9859Z0(long now, AbstractC1734Y.a delayedTask) {
        m9866t1();
    }

    @Override // p159P8.AbstractC1734Y
    /* JADX INFO: renamed from: e1 */
    public void mo9860e1(Runnable task) {
        if (m9863q1()) {
            m9866t1();
        }
        super.mo9860e1(task);
    }

    /* JADX INFO: renamed from: o1 */
    public final synchronized void m9861o1() {
        if (m9864r1()) {
            debugStatus = 3;
            m9911j1();
            Intrinsics3.m34265e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final synchronized Thread m9862p1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: q1 */
    public final boolean m9863q1() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m9864r1() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM9909h1;
        Unit unit;
        C1713I0.f8469a.m9851d(this);
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        if (abstractTimeSourceM9943a != null) {
            abstractTimeSourceM9943a.m9935c();
        }
        try {
            if (!m9865s1()) {
                if (zM9909h1) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo9901V0 = mo9901V0();
                if (jMo9901V0 == LocationRequestCompat.PASSIVE_INTERVAL) {
                    AbstractTimeSource abstractTimeSourceM9943a2 = AbstractTimeSource2.m9943a();
                    long jM9933a = abstractTimeSourceM9943a2 != null ? abstractTimeSourceM9943a2.m9933a() : System.nanoTime();
                    if (j10 == LocationRequestCompat.PASSIVE_INTERVAL) {
                        j10 = KEEP_ALIVE_NANOS + jM9933a;
                    }
                    long j11 = j10 - jM9933a;
                    if (j11 <= 0) {
                        if (zM9909h1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo9901V0 = _Ranges.m40823g(jMo9901V0, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jMo9901V0 > 0) {
                    if (m9864r1()) {
                        if (zM9909h1) {
                            return;
                        } else {
                            return;
                        }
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
                }
            }
        } finally {
            _thread = null;
            m9861o1();
            AbstractTimeSource abstractTimeSourceM9943a4 = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a4 != null) {
                abstractTimeSourceM9943a4.m9939g();
            }
            if (!m9909h1()) {
                getThread();
            }
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final synchronized boolean m9865s1() {
        if (m9864r1()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    @Override // p159P8.AbstractC1734Y, p159P8.AbstractC1733X
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    /* JADX INFO: renamed from: t1 */
    public final void m9866t1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
