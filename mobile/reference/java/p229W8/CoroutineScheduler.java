package p229W8;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p159P8.AbstractTimeSource;
import p159P8.AbstractTimeSource2;
import p159P8.DebugStrings;
import p209U8.ResizableAtomicArray;
import p209U8.Symbol;
import p323e7.Unit;
import p532x7.Random3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: W8.a, reason: use source file name */
/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0003YZ[B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010\u0013J)\u0010)\u001a\u00020\u00192\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u00020\u00192\n\u0010/\u001a\u00060-j\u0002`.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J-\u0010:\u001a\u00020\u00192\n\u00107\u001a\u00060-j\u0002`.2\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010#\u001a\u00020\u000e¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\f2\n\u00107\u001a\u00060-j\u0002`.2\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0019¢\u0006\u0004\b>\u00103J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020I8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010KR\u001e\u0010Q\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000O8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010PR\u0011\u0010R\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bR\u0010 R\u000b\u0010T\u001a\u00020S8\u0002X\u0082\u0004R\u000b\u0010V\u001a\u00020U8\u0002X\u0082\u0004R\u000b\u0010W\u001a\u00020U8\u0002X\u0082\u0004¨\u0006\\"}, m34209d2 = {"LW8/a;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "LW8/h;", "task", "", IntegerTokenConverter.CONVERTER_KEY, "(LW8/h;)Z", "LW8/a$c;", "R", "()LW8/a$c;", "worker", "N", "(LW8/a$c;)I", "stateSnapshot", "skipUnpark", "Le7/E;", "s0", "(JZ)V", "state", "I0", "(J)Z", "Q0", "()Z", "n", "()I", "tailDispatch", "E0", "(LW8/a$c;LW8/h;Z)LW8/h;", "v", "oldIndex", "newIndex", "f0", "(LW8/a$c;II)V", "X", "(LW8/a$c;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "command", "execute", "(Ljava/lang/Runnable;)V", "close", "()V", "timeout", "p0", "(J)V", "block", "LW8/i;", "taskContext", "D", "(Ljava/lang/Runnable;LW8/i;Z)V", "p", "(Ljava/lang/Runnable;LW8/i;)LW8/h;", "x0", "toString", "()Ljava/lang/String;", "l0", "(LW8/h;)V", "e", "I", "j", "J", "k", "Ljava/lang/String;", "LW8/d;", "l", "LW8/d;", "globalCpuQueue", "m", "globalBlockingQueue", "LU8/A;", "LU8/A;", "workers", "isTerminated", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "Lkotlinx/atomicfu/AtomicLong;", "controlState", "parkedWorkersStack", "o", "a", "c", DateTokenConverter.CONVERTER_KEY, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: p */
    public static final AtomicLongFieldUpdater f11974p = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: q */
    public static final AtomicLongFieldUpdater f11975q = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* JADX INFO: renamed from: r */
    public static final AtomicIntegerFieldUpdater f11976r = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* JADX INFO: renamed from: s */
    public static final Symbol f11977s = new Symbol("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int corePoolSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int maxPoolSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final long idleWorkerKeepAliveNs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String schedulerName;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Tasks globalCpuQueue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Tasks globalBlockingQueue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final ResizableAtomicArray<c> workers;
    private volatile long parkedWorkersStack;

    /* JADX INFO: renamed from: W8.a$b */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11985a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f11985a = iArr;
        }
    }

    /* JADX INFO: renamed from: W8.a$d */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LW8/a$d;", "", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public CoroutineScheduler(int i10, int i11, long j10, String str) {
        this.corePoolSize = i10;
        this.maxPoolSize = i11;
        this.idleWorkerKeepAliveNs = j10;
        this.schedulerName = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.globalCpuQueue = new Tasks();
        this.globalBlockingQueue = new Tasks();
        this.workers = new ResizableAtomicArray<>((i10 + 1) * 2);
        this.controlState = ((long) i10) << 42;
        this._isTerminated = 0;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m13321K(CoroutineScheduler coroutineScheduler, Runnable runnable, Tasks5 tasks5, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            tasks5 = Tasks8.f12014g;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        coroutineScheduler.m13324D(runnable, tasks5, z9);
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ boolean m13322P0(CoroutineScheduler coroutineScheduler, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f11975q.get(coroutineScheduler);
        }
        return coroutineScheduler.m13326I0(j10);
    }

    /* JADX INFO: renamed from: D */
    public final void m13324D(Runnable block, Tasks5 taskContext, boolean tailDispatch) {
        AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
        if (abstractTimeSourceM9943a != null) {
            abstractTimeSourceM9943a.m9936d();
        }
        Tasks4 tasks4M13335p = m13335p(block, taskContext);
        boolean z9 = false;
        boolean z10 = tasks4M13335p.taskContext.getTaskMode() == 1;
        long jAddAndGet = z10 ? f11975q.addAndGet(this, 2097152L) : 0L;
        c cVarM13338v = m13338v();
        Tasks4 tasks4M13325E0 = m13325E0(cVarM13338v, tasks4M13335p, tailDispatch);
        if (tasks4M13325E0 != null && !m13332i(tasks4M13325E0)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        if (tailDispatch && cVarM13338v != null) {
            z9 = true;
        }
        if (z10) {
            m13337s0(jAddAndGet, z9);
        } else {
            if (z9) {
                return;
            }
            m13339x0();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final Tasks4 m13325E0(c cVar, Tasks4 tasks4, boolean z9) {
        if (cVar == null || cVar.state == d.TERMINATED) {
            return tasks4;
        }
        if (tasks4.taskContext.getTaskMode() == 0 && cVar.state == d.BLOCKING) {
            return tasks4;
        }
        cVar.mayHaveLocalTasks = true;
        return cVar.localQueue.m13368a(tasks4, z9);
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m13326I0(long state) {
        if (_Ranges.m40819c(((int) (2097151 & state)) - ((int) ((state & 4398044413952L) >> 21)), 0) < this.corePoolSize) {
            int iM13334n = m13334n();
            if (iM13334n == 1 && this.corePoolSize > 1) {
                m13334n();
            }
            if (iM13334n > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public final int m13327N(c worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f11977s) {
            if (nextParkedWorker == null) {
                return 0;
            }
            c cVar = (c) nextParkedWorker;
            int indexInArray = cVar.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = cVar.getNextParkedWorker();
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m13328Q0() {
        c cVarM13329R;
        do {
            cVarM13329R = m13329R();
            if (cVarM13329R == null) {
                return false;
            }
        } while (!c.m13341j().compareAndSet(cVarM13329R, -1, 0));
        LockSupport.unpark(cVarM13329R);
        return true;
    }

    /* JADX INFO: renamed from: R */
    public final c m13329R() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11974p;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVarM11886b = this.workers.m11886b((int) (2097151 & j10));
            if (cVarM11886b == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iM13327N = m13327N(cVarM11886b);
            if (iM13327N >= 0 && f11974p.compareAndSet(this, j10, ((long) iM13327N) | j11)) {
                cVarM11886b.m13357r(f11977s);
                return cVarM11886b;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final boolean m13330X(c worker) {
        long j10;
        int indexInArray;
        if (worker.getNextParkedWorker() != f11977s) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11974p;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            indexInArray = worker.getIndexInArray();
            worker.m13357r(this.workers.m11886b((int) (2097151 & j10)));
        } while (!f11974p.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) indexInArray)));
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m13336p0(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        m13321K(this, command, null, false, 6, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13331f0(c worker, int oldIndex, int newIndex) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11974p;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM13327N = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iM13327N == oldIndex) {
                iM13327N = newIndex == 0 ? m13327N(worker) : newIndex;
            }
            if (iM13327N >= 0 && f11974p.compareAndSet(this, j10, j11 | ((long) iM13327N))) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13332i(Tasks4 task) {
        return task.taskContext.getTaskMode() == 1 ? this.globalBlockingQueue.m11992a(task) : this.globalCpuQueue.m11992a(task);
    }

    public final boolean isTerminated() {
        return f11976r.get(this) != 0;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m13333l0(Tasks4 task) {
        AbstractTimeSource abstractTimeSourceM9943a;
        try {
            task.run();
            abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
                if (abstractTimeSourceM9943a == null) {
                    return;
                }
            } catch (Throwable th2) {
                AbstractTimeSource abstractTimeSourceM9943a2 = AbstractTimeSource2.m9943a();
                if (abstractTimeSourceM9943a2 != null) {
                    abstractTimeSourceM9943a2.m9937e();
                }
                throw th2;
            }
        }
        abstractTimeSourceM9943a.m9937e();
    }

    /* JADX INFO: renamed from: n */
    public final int m13334n() {
        synchronized (this.workers) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f11975q;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int iM40819c = _Ranges.m40819c(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iM40819c >= this.corePoolSize) {
                    return 0;
                }
                if (i10 >= this.maxPoolSize) {
                    return 0;
                }
                int i11 = ((int) (f11975q.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.workers.m11886b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                c cVar = new c(this, i11);
                this.workers.m11887c(i11, cVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i12 = iM40819c + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final Tasks4 m13335p(Runnable block, Tasks5 taskContext) {
        long jMo13363a = Tasks8.f12013f.mo13363a();
        if (!(block instanceof Tasks4)) {
            return new Tasks7(block, jMo13363a, taskContext);
        }
        Tasks4 tasks4 = (Tasks4) block;
        tasks4.submissionTime = jMo13363a;
        tasks4.taskContext = taskContext;
        return tasks4;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX INFO: renamed from: p0 */
    public final void m13336p0(long timeout) throws InterruptedException {
        int i10;
        Tasks4 tasks4M11995d;
        if (f11976r.compareAndSet(this, 0, 1)) {
            c cVarM13338v = m13338v();
            synchronized (this.workers) {
                i10 = (int) (f11975q.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    c cVarM11886b = this.workers.m11886b(i11);
                    Intrinsics3.m34264d(cVarM11886b);
                    c cVar = cVarM11886b;
                    if (cVar != cVarM13338v) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(timeout);
                        }
                        cVar.localQueue.m13373f(this.globalBlockingQueue);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.globalBlockingQueue.m11993b();
            this.globalCpuQueue.m11993b();
            while (true) {
                if (cVarM13338v == null) {
                    tasks4M11995d = this.globalCpuQueue.m11995d();
                    if (tasks4M11995d == null && (tasks4M11995d = this.globalBlockingQueue.m11995d()) == null) {
                        break;
                    }
                } else {
                    tasks4M11995d = cVarM13338v.m13347g(true);
                    if (tasks4M11995d == null) {
                        tasks4M11995d = this.globalCpuQueue.m11995d();
                        if (tasks4M11995d == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m13333l0(tasks4M11995d);
            }
            if (cVarM13338v != null) {
                cVarM13338v.m13360u(d.TERMINATED);
            }
            f11974p.set(this, 0L);
            f11975q.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m13337s0(long stateSnapshot, boolean skipUnpark) {
        if (skipUnpark || m13328Q0() || m13326I0(stateSnapshot)) {
            return;
        }
        m13328Q0();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM11885a = this.workers.m11885a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iM11885a; i15++) {
            c cVarM11886b = this.workers.m11886b(i15);
            if (cVarM11886b != null) {
                int iM13372e = cVarM11886b.localQueue.m13372e();
                int i16 = b.f11985a[cVarM11886b.state.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM13372e);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM13372e);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iM13372e > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM13372e);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i16 == 5) {
                    i14++;
                }
            }
        }
        long j10 = f11975q.get(this);
        return this.schedulerName + '@' + DebugStrings.m9853b(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.m11994c() + ", global blocking queue size = " + this.globalBlockingQueue.m11994c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: v */
    public final c m13338v() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics3.m34262b(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m13339x0() {
        if (m13328Q0() || m13322P0(this, 0L, 1, null)) {
            return;
        }
        m13328Q0();
    }

    /* JADX INFO: renamed from: W8.a$c */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010\u001cJ\u001d\u0010#\u001a\u0004\u0018\u00010\u000f2\n\u0010\"\u001a\u00060\u0004j\u0002`!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\fJ\u0015\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u001fR*\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0015R\u0014\u00106\u001a\u0002048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010?R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\b8\u0010D\"\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010?R\u0016\u0010H\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00100R\u0016\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010IR\b\u0010K\u001a\u00020J8\u0006¨\u0006L"}, m34209d2 = {"LW8/a$c;", "Ljava/lang/Thread;", "<init>", "(LW8/a;)V", "", "index", "(LW8/a;I)V", "", "s", "()Z", "Le7/E;", "p", "()V", "t", "l", "LW8/h;", "task", DateTokenConverter.CONVERTER_KEY, "(LW8/h;)V", "taskMode", "c", "(I)V", "b", "n", "w", "mode", "k", "f", "()LW8/h;", "scanLocalQueue", "e", "(Z)LW8/h;", "o", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "v", "(I)LW8/h;", "LW8/a$d;", "newState", "u", "(LW8/a$d;)Z", "run", "upperBound", "m", "(I)I", "mayHaveLocalTasks", "g", "indexInArray", "I", "h", "()I", "q", "LW8/n;", "LW8/n;", "localQueue", "Lkotlin/jvm/internal/G;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/internal/G;", "stolenTask", "j", "LW8/a$d;", "state", "", "J", "terminationDeadline", "", "nextParkedWorker", "Ljava/lang/Object;", "()Ljava/lang/Object;", "r", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "Z", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public final class c extends Thread {

        /* JADX INFO: renamed from: p */
        public static final AtomicIntegerFieldUpdater f11986p = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final WorkQueue localQueue;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Ref4<Tasks4> stolenTask;
        private volatile int indexInArray;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public d state;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public long terminationDeadline;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public long minDelayUntilStealableTaskNs;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public int rngState;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public boolean mayHaveLocalTasks;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        public c() {
            setDaemon(true);
            this.localQueue = new WorkQueue();
            this.stolenTask = new Ref4<>();
            this.state = d.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f11977s;
            this.rngState = Random3.INSTANCE.mo39997c();
        }

        /* JADX INFO: renamed from: j */
        public static final AtomicIntegerFieldUpdater m13341j() {
            return f11986p;
        }

        /* JADX INFO: renamed from: b */
        public final void m13342b(int taskMode) {
            if (taskMode == 0) {
                return;
            }
            CoroutineScheduler.f11975q.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.state != d.TERMINATED) {
                this.state = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m13343c(int taskMode) {
            if (taskMode != 0 && m13360u(d.BLOCKING)) {
                CoroutineScheduler.this.m13339x0();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13344d(Tasks4 task) {
            int taskMode = task.taskContext.getTaskMode();
            m13350k(taskMode);
            m13343c(taskMode);
            CoroutineScheduler.this.m13333l0(task);
            m13342b(taskMode);
        }

        /* JADX INFO: renamed from: e */
        public final Tasks4 m13345e(boolean scanLocalQueue) {
            Tasks4 tasks4M13354o;
            Tasks4 tasks4M13354o2;
            if (scanLocalQueue) {
                boolean z9 = m13352m(CoroutineScheduler.this.corePoolSize * 2) == 0;
                if (z9 && (tasks4M13354o2 = m13354o()) != null) {
                    return tasks4M13354o2;
                }
                Tasks4 tasks4M13374g = this.localQueue.m13374g();
                if (tasks4M13374g != null) {
                    return tasks4M13374g;
                }
                if (!z9 && (tasks4M13354o = m13354o()) != null) {
                    return tasks4M13354o;
                }
            } else {
                Tasks4 tasks4M13354o3 = m13354o();
                if (tasks4M13354o3 != null) {
                    return tasks4M13354o3;
                }
            }
            return m13361v(3);
        }

        /* JADX INFO: renamed from: f */
        public final Tasks4 m13346f() {
            Tasks4 tasks4M13375h = this.localQueue.m13375h();
            if (tasks4M13375h != null) {
                return tasks4M13375h;
            }
            Tasks4 tasks4M11995d = CoroutineScheduler.this.globalBlockingQueue.m11995d();
            return tasks4M11995d == null ? m13361v(1) : tasks4M11995d;
        }

        /* JADX INFO: renamed from: g */
        public final Tasks4 m13347g(boolean mayHaveLocalTasks) {
            return m13358s() ? m13345e(mayHaveLocalTasks) : m13346f();
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: k */
        public final void m13350k(int mode) {
            this.terminationDeadline = 0L;
            if (this.state == d.PARKING) {
                this.state = d.BLOCKING;
            }
        }

        /* JADX INFO: renamed from: l */
        public final boolean m13351l() {
            return this.nextParkedWorker != CoroutineScheduler.f11977s;
        }

        /* JADX INFO: renamed from: m */
        public final int m13352m(int upperBound) {
            int i10 = this.rngState;
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >> 17);
            int i13 = i12 ^ (i12 << 5);
            this.rngState = i13;
            int i14 = upperBound - 1;
            return (i14 & upperBound) == 0 ? i13 & i14 : (i13 & Integer.MAX_VALUE) % upperBound;
        }

        /* JADX INFO: renamed from: n */
        public final void m13353n() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                m13362w();
            }
        }

        /* JADX INFO: renamed from: o */
        public final Tasks4 m13354o() {
            if (m13352m(2) == 0) {
                Tasks4 tasks4M11995d = CoroutineScheduler.this.globalCpuQueue.m11995d();
                return tasks4M11995d != null ? tasks4M11995d : CoroutineScheduler.this.globalBlockingQueue.m11995d();
            }
            Tasks4 tasks4M11995d2 = CoroutineScheduler.this.globalBlockingQueue.m11995d();
            return tasks4M11995d2 != null ? tasks4M11995d2 : CoroutineScheduler.this.globalCpuQueue.m11995d();
        }

        /* JADX INFO: renamed from: p */
        public final void m13355p() {
            loop0: while (true) {
                boolean z9 = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.state == d.TERMINATED) {
                        break loop0;
                    }
                    Tasks4 tasks4M13347g = m13347g(this.mayHaveLocalTasks);
                    if (tasks4M13347g != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        m13344d(tasks4M13347g);
                        break;
                    }
                    this.mayHaveLocalTasks = false;
                    if (this.minDelayUntilStealableTaskNs == 0) {
                        m13359t();
                    } else {
                        if (z9) {
                            m13360u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                            break;
                        }
                        z9 = true;
                    }
                }
            }
            m13360u(d.TERMINATED);
        }

        /* JADX INFO: renamed from: q */
        public final void m13356q(int i10) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.schedulerName);
            sb.append("-worker-");
            sb.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb.toString());
            this.indexInArray = i10;
        }

        /* JADX INFO: renamed from: r */
        public final void m13357r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m13355p();
        }

        /* JADX INFO: renamed from: s */
        public final boolean m13358s() {
            long j10;
            if (this.state == d.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f11975q;
            do {
                j10 = atomicLongFieldUpdater.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.f11975q.compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L));
            this.state = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: t */
        public final void m13359t() {
            if (!m13351l()) {
                CoroutineScheduler.this.m13330X(this);
                return;
            }
            f11986p.set(this, -1);
            while (m13351l() && f11986p.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.state != d.TERMINATED) {
                m13360u(d.PARKING);
                Thread.interrupted();
                m13353n();
            }
        }

        /* JADX INFO: renamed from: u */
        public final boolean m13360u(d newState) {
            d dVar = this.state;
            boolean z9 = dVar == d.CPU_ACQUIRED;
            if (z9) {
                CoroutineScheduler.f11975q.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (dVar != newState) {
                this.state = newState;
            }
            return z9;
        }

        /* JADX INFO: renamed from: v */
        public final Tasks4 m13361v(int stealingMode) {
            int i10 = (int) (CoroutineScheduler.f11975q.get(CoroutineScheduler.this) & 2097151);
            if (i10 < 2) {
                return null;
            }
            int iM13352m = m13352m(i10);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i11 = 0; i11 < i10; i11++) {
                iM13352m++;
                if (iM13352m > i10) {
                    iM13352m = 1;
                }
                c cVarM11886b = coroutineScheduler.workers.m11886b(iM13352m);
                if (cVarM11886b != null && cVarM11886b != this) {
                    long jM13381n = cVarM11886b.localQueue.m13381n(stealingMode, this.stolenTask);
                    if (jM13381n == -1) {
                        Ref4<Tasks4> ref4 = this.stolenTask;
                        Tasks4 tasks4 = ref4.f36707e;
                        ref4.f36707e = null;
                        return tasks4;
                    }
                    if (jM13381n > 0) {
                        jMin = Math.min(jMin, jM13381n);
                    }
                }
            }
            if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }

        /* JADX INFO: renamed from: w */
        public final void m13362w() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.workers) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.f11975q.get(coroutineScheduler) & 2097151)) <= coroutineScheduler.corePoolSize) {
                        return;
                    }
                    if (f11986p.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        m13356q(0);
                        coroutineScheduler.m13331f0(this, i10, 0);
                        int andDecrement = (int) (CoroutineScheduler.f11975q.getAndDecrement(coroutineScheduler) & 2097151);
                        if (andDecrement != i10) {
                            c cVarM11886b = coroutineScheduler.workers.m11886b(andDecrement);
                            Intrinsics3.m34264d(cVarM11886b);
                            c cVar = cVarM11886b;
                            coroutineScheduler.workers.m11887c(i10, cVar);
                            cVar.m13356q(i10);
                            coroutineScheduler.m13331f0(cVar, andDecrement, i10);
                        }
                        coroutineScheduler.workers.m11887c(andDecrement, null);
                        Unit unit = Unit.f31232a;
                        this.state = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(CoroutineScheduler coroutineScheduler, int i10) {
            this();
            m13356q(i10);
        }
    }
}
