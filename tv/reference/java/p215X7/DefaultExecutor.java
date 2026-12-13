package p215X7;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p070H6._Ranges;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.L, reason: use source file name */
/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010\u0005R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0014\u0010&\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0018R\u0014\u0010(\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0018¨\u0006)"}, m19802d2 = {"LX7/L;", "LX7/Y;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "task", "Lm6/E;", "Z0", "(Ljava/lang/Runnable;)V", "", "now", "LX7/Y$a;", "delayedTask", "U0", "(JLX7/Y$a;)V", "shutdown", "run", "o1", "Ljava/lang/Thread;", "k1", "()Ljava/lang/Thread;", "", "n1", "()Z", "j1", "o", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "T0", "thread", "l1", "isShutDown", "m1", "isShutdownRequested", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class DefaultExecutor extends AbstractC1809Y implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: n */
    public static final DefaultExecutor f6420n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final long KEEP_ALIVE_NANOS;

    static {
        Long l9;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        f6420n = defaultExecutor;
        AbstractC1808X.m7882N0(defaultExecutor, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l9 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l9 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l9.longValue());
    }

    @Override // p215X7.EventLoop
    /* JADX INFO: renamed from: T0 */
    public Thread getThread() {
        Thread thread = _thread;
        return thread == null ? m7851k1() : thread;
    }

    @Override // p215X7.EventLoop
    /* JADX INFO: renamed from: U0 */
    public void mo7848U0(long now, AbstractC1809Y.a delayedTask) {
        m7855o1();
    }

    @Override // p215X7.AbstractC1809Y
    /* JADX INFO: renamed from: Z0 */
    public void mo7849Z0(Runnable task) {
        if (m7852l1()) {
            m7855o1();
        }
        super.mo7849Z0(task);
    }

    /* JADX INFO: renamed from: j1 */
    public final synchronized void m7850j1() {
        if (m7853m1()) {
            debugStatus = 3;
            m7900e1();
            Intrinsics.m19857d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final synchronized Thread m7851k1() {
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

    /* JADX INFO: renamed from: l1 */
    public final boolean m7852l1() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m7853m1() {
        int i9 = debugStatus;
        return i9 == 2 || i9 == 3;
    }

    /* JADX INFO: renamed from: n1 */
    public final synchronized boolean m7854n1() {
        if (m7853m1()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m7855o1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM7898c1;
        Unit unit;
        C1788I0.f6416a.m7840d(this);
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        if (abstractTimeSourceM7932a != null) {
            abstractTimeSourceM7932a.m7924c();
        }
        try {
            if (!m7854n1()) {
                if (zM7898c1) {
                    return;
                } else {
                    return;
                }
            }
            long j9 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo7890Q0 = mo7890Q0();
                if (jMo7890Q0 == LocationRequestCompat.PASSIVE_INTERVAL) {
                    AbstractTimeSource abstractTimeSourceM7932a2 = AbstractTimeSource2.m7932a();
                    long jM7922a = abstractTimeSourceM7932a2 != null ? abstractTimeSourceM7932a2.m7922a() : System.nanoTime();
                    if (j9 == LocationRequestCompat.PASSIVE_INTERVAL) {
                        j9 = KEEP_ALIVE_NANOS + jM7922a;
                    }
                    long j10 = j9 - jM7922a;
                    if (j10 <= 0) {
                        if (zM7898c1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo7890Q0 = _Ranges.m2282f(jMo7890Q0, j10);
                } else {
                    j9 = Long.MAX_VALUE;
                }
                if (jMo7890Q0 > 0) {
                    if (m7853m1()) {
                        if (zM7898c1) {
                            return;
                        } else {
                            return;
                        }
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
                }
            }
        } finally {
            _thread = null;
            m7850j1();
            AbstractTimeSource abstractTimeSourceM7932a4 = AbstractTimeSource2.m7932a();
            if (abstractTimeSourceM7932a4 != null) {
                abstractTimeSourceM7932a4.m7928g();
            }
            if (!m7898c1()) {
                getThread();
            }
        }
    }

    @Override // p215X7.AbstractC1809Y, p215X7.AbstractC1808X
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
