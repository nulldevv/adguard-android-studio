package p298e8;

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
import p052F6.Random;
import p070H6._Ranges;
import p215X7.AbstractTimeSource;
import p215X7.AbstractTimeSource2;
import p215X7.DebugStrings;
import p267c8.ResizableAtomicArray;
import p267c8.Symbol;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: e8.a, reason: use source file name */
/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0003XYZB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010\u0013J)\u0010)\u001a\u00020\u00192\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u00020\u00192\n\u0010/\u001a\u00060-j\u0002`.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J-\u0010:\u001a\u00020\u00192\n\u00107\u001a\u00060-j\u0002`.2\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010#\u001a\u00020\u000e¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\f2\n\u00107\u001a\u00060-j\u0002`.2\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0019¢\u0006\u0004\b>\u00103J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020I8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010KR\u001e\u0010Q\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000N8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0011\u0010R\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bR\u0010 R\u000b\u0010T\u001a\u00020S8\u0002X\u0082\u0004R\u000b\u0010V\u001a\u00020U8\u0002X\u0082\u0004R\u000b\u0010W\u001a\u00020U8\u0002X\u0082\u0004¨\u0006["}, m19802d2 = {"Le8/a;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Le8/h;", "task", "", IntegerTokenConverter.CONVERTER_KEY, "(Le8/h;)Z", "Le8/a$c;", "S", "()Le8/a$c;", "worker", "N", "(Le8/a$c;)I", "stateSnapshot", "skipUnpark", "Lm6/E;", "s0", "(JZ)V", "state", "D0", "(J)Z", "L0", "()Z", "m", "()I", "tailDispatch", "A0", "(Le8/a$c;Le8/h;Z)Le8/h;", "u", "oldIndex", "newIndex", "W", "(Le8/a$c;II)V", "T", "(Le8/a$c;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "command", "execute", "(Ljava/lang/Runnable;)V", "close", "()V", "timeout", "o0", "(J)V", "block", "Le8/i;", "taskContext", "B", "(Ljava/lang/Runnable;Le8/i;Z)V", "o", "(Ljava/lang/Runnable;Le8/i;)Le8/h;", "v0", "toString", "()Ljava/lang/String;", "g0", "(Le8/h;)V", "e", "I", "j", "J", "k", "Ljava/lang/String;", "Le8/d;", "l", "Le8/d;", "globalCpuQueue", "globalBlockingQueue", "Lc8/A;", "n", "Lc8/A;", "workers", "isTerminated", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "Lkotlinx/atomicfu/AtomicLong;", "controlState", "parkedWorkersStack", "a", "c", DateTokenConverter.CONVERTER_KEY, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: p */
    public static final AtomicLongFieldUpdater f13076p = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: q */
    public static final AtomicLongFieldUpdater f13077q = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* JADX INFO: renamed from: r */
    public static final AtomicIntegerFieldUpdater f13078r = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* JADX INFO: renamed from: s */
    public static final Symbol f13079s = new Symbol("NOT_IN_STACK");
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

    /* JADX INFO: renamed from: e8.a$b */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13087a;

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
            f13087a = iArr;
        }
    }

    /* JADX INFO: renamed from: e8.a$d */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m19802d2 = {"Le8/a$d;", "", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public CoroutineScheduler(int i9, int i10, long j9, String str) {
        this.corePoolSize = i9;
        this.maxPoolSize = i10;
        this.idleWorkerKeepAliveNs = j9;
        this.schedulerName = str;
        if (i9 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i9 + " should be at least 1").toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(("Max pool size " + i10 + " should be greater than or equals to core pool size " + i9).toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i10 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j9 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j9 + " must be positive").toString());
        }
        this.globalCpuQueue = new Tasks();
        this.globalBlockingQueue = new Tasks();
        this.workers = new ResizableAtomicArray<>((i9 + 1) * 2);
        this.controlState = ((long) i9) << 42;
        this._isTerminated = 0;
    }

    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ boolean m14729H0(CoroutineScheduler coroutineScheduler, long j9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            j9 = f13077q.get(coroutineScheduler);
        }
        return coroutineScheduler.m14734D0(j9);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m14730J(CoroutineScheduler coroutineScheduler, Runnable runnable, Tasks5 tasks5, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            tasks5 = Tasks8.f13116g;
        }
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        coroutineScheduler.m14733B(runnable, tasks5, z9);
    }

    /* JADX INFO: renamed from: A0 */
    public final Tasks4 m14732A0(c cVar, Tasks4 tasks4, boolean z9) {
        if (cVar == null || cVar.state == d.TERMINATED) {
            return tasks4;
        }
        if (tasks4.taskContext.getTaskMode() == 0 && cVar.state == d.BLOCKING) {
            return tasks4;
        }
        cVar.mayHaveLocalTasks = true;
        return cVar.localQueue.m14776a(tasks4, z9);
    }

    /* JADX INFO: renamed from: B */
    public final void m14733B(Runnable block, Tasks5 taskContext, boolean tailDispatch) {
        AbstractTimeSource abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
        if (abstractTimeSourceM7932a != null) {
            abstractTimeSourceM7932a.m7925d();
        }
        Tasks4 tasks4M14743o = m14743o(block, taskContext);
        boolean z9 = false;
        boolean z10 = tasks4M14743o.taskContext.getTaskMode() == 1;
        long jAddAndGet = z10 ? f13077q.addAndGet(this, 2097152L) : 0L;
        c cVarM14746u = m14746u();
        Tasks4 tasks4M14732A0 = m14732A0(cVarM14746u, tasks4M14743o, tailDispatch);
        if (tasks4M14732A0 != null && !m14741i(tasks4M14732A0)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        if (tailDispatch && cVarM14746u != null) {
            z9 = true;
        }
        if (z10) {
            m14745s0(jAddAndGet, z9);
        } else {
            if (z9) {
                return;
            }
            m14747v0();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m14734D0(long state) {
        if (_Ranges.m2279c(((int) (2097151 & state)) - ((int) ((state & 4398044413952L) >> 21)), 0) < this.corePoolSize) {
            int iM14742m = m14742m();
            if (iM14742m == 1 && this.corePoolSize > 1) {
                m14742m();
            }
            if (iM14742m > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m14735L0() {
        c cVarM14737S;
        do {
            cVarM14737S = m14737S();
            if (cVarM14737S == null) {
                return false;
            }
        } while (!c.m14749j().compareAndSet(cVarM14737S, -1, 0));
        LockSupport.unpark(cVarM14737S);
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final int m14736N(c worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f13079s) {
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

    /* JADX INFO: renamed from: S */
    public final c m14737S() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f13076p;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(this);
            c cVarM10308b = this.workers.m10308b((int) (2097151 & j9));
            if (cVarM10308b == null) {
                return null;
            }
            long j10 = (2097152 + j9) & (-2097152);
            int iM14736N = m14736N(cVarM10308b);
            if (iM14736N >= 0 && f13076p.compareAndSet(this, j9, ((long) iM14736N) | j10)) {
                cVarM10308b.m14765r(f13079s);
                return cVarM10308b;
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m14738T(c worker) {
        long j9;
        int indexInArray;
        if (worker.getNextParkedWorker() != f13079s) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f13076p;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            indexInArray = worker.getIndexInArray();
            worker.m14765r(this.workers.m10308b((int) (2097151 & j9)));
        } while (!f13076p.compareAndSet(this, j9, ((2097152 + j9) & (-2097152)) | ((long) indexInArray)));
        return true;
    }

    /* JADX INFO: renamed from: W */
    public final void m14739W(c worker, int oldIndex, int newIndex) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f13076p;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(this);
            int iM14736N = (int) (2097151 & j9);
            long j10 = (2097152 + j9) & (-2097152);
            if (iM14736N == oldIndex) {
                iM14736N = newIndex == 0 ? m14736N(worker) : newIndex;
            }
            if (iM14736N >= 0 && f13076p.compareAndSet(this, j9, j10 | ((long) iM14736N))) {
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m14744o0(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        m14730J(this, command, null, false, 6, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m14740g0(Tasks4 task) {
        AbstractTimeSource abstractTimeSourceM7932a;
        try {
            task.run();
            abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
            if (abstractTimeSourceM7932a == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                abstractTimeSourceM7932a = AbstractTimeSource2.m7932a();
                if (abstractTimeSourceM7932a == null) {
                    return;
                }
            } catch (Throwable th2) {
                AbstractTimeSource abstractTimeSourceM7932a2 = AbstractTimeSource2.m7932a();
                if (abstractTimeSourceM7932a2 != null) {
                    abstractTimeSourceM7932a2.m7926e();
                }
                throw th2;
            }
        }
        abstractTimeSourceM7932a.m7926e();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14741i(Tasks4 task) {
        return task.taskContext.getTaskMode() == 1 ? this.globalBlockingQueue.m10414a(task) : this.globalCpuQueue.m10414a(task);
    }

    public final boolean isTerminated() {
        return f13078r.get(this) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m14742m() {
        synchronized (this.workers) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f13077q;
                long j9 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j9 & 2097151);
                int iM2279c = _Ranges.m2279c(i9 - ((int) ((j9 & 4398044413952L) >> 21)), 0);
                if (iM2279c >= this.corePoolSize) {
                    return 0;
                }
                if (i9 >= this.maxPoolSize) {
                    return 0;
                }
                int i10 = ((int) (f13077q.get(this) & 2097151)) + 1;
                if (i10 <= 0 || this.workers.m10308b(i10) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                c cVar = new c(this, i10);
                this.workers.m10309c(i10, cVar);
                if (i10 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i11 = iM2279c + 1;
                cVar.start();
                return i11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final Tasks4 m14743o(Runnable block, Tasks5 taskContext) {
        long jMo14771a = Tasks8.f13115f.mo14771a();
        if (!(block instanceof Tasks4)) {
            return new Tasks7(block, jMo14771a, taskContext);
        }
        Tasks4 tasks4 = (Tasks4) block;
        tasks4.submissionTime = jMo14771a;
        tasks4.taskContext = taskContext;
        return tasks4;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX INFO: renamed from: o0 */
    public final void m14744o0(long timeout) throws InterruptedException {
        int i9;
        Tasks4 tasks4M10417d;
        if (f13078r.compareAndSet(this, 0, 1)) {
            c cVarM14746u = m14746u();
            synchronized (this.workers) {
                i9 = (int) (f13077q.get(this) & 2097151);
            }
            if (1 <= i9) {
                int i10 = 1;
                while (true) {
                    c cVarM10308b = this.workers.m10308b(i10);
                    Intrinsics.m19856c(cVarM10308b);
                    c cVar = cVarM10308b;
                    if (cVar != cVarM14746u) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(timeout);
                        }
                        cVar.localQueue.m14781f(this.globalBlockingQueue);
                    }
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.globalBlockingQueue.m10415b();
            this.globalCpuQueue.m10415b();
            while (true) {
                if (cVarM14746u == null) {
                    tasks4M10417d = this.globalCpuQueue.m10417d();
                    if (tasks4M10417d == null && (tasks4M10417d = this.globalBlockingQueue.m10417d()) == null) {
                        break;
                    }
                } else {
                    tasks4M10417d = cVarM14746u.m14755g(true);
                    if (tasks4M10417d == null) {
                        tasks4M10417d = this.globalCpuQueue.m10417d();
                        if (tasks4M10417d == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m14740g0(tasks4M10417d);
            }
            if (cVarM14746u != null) {
                cVarM14746u.m14768u(d.TERMINATED);
            }
            f13076p.set(this, 0L);
            f13077q.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14745s0(long stateSnapshot, boolean skipUnpark) {
        if (skipUnpark || m14735L0() || m14734D0(stateSnapshot)) {
            return;
        }
        m14735L0();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM10307a = this.workers.m10307a();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iM10307a; i14++) {
            c cVarM10308b = this.workers.m10308b(i14);
            if (cVarM10308b != null) {
                int iM14780e = cVarM10308b.localQueue.m14780e();
                int i15 = b.f13087a[cVarM10308b.state.ordinal()];
                if (i15 == 1) {
                    i11++;
                } else if (i15 == 2) {
                    i10++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM14780e);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i15 == 3) {
                    i9++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM14780e);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i15 == 4) {
                    i12++;
                    if (iM14780e > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM14780e);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i15 == 5) {
                    i13++;
                }
            }
        }
        long j9 = f13077q.get(this);
        return this.schedulerName + '@' + DebugStrings.m7842b(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i9 + ", blocking = " + i10 + ", parked = " + i11 + ", dormant = " + i12 + ", terminated = " + i13 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.m10416c() + ", global blocking queue size = " + this.globalBlockingQueue.m10416c() + ", Control State {created workers= " + ((int) (2097151 & j9)) + ", blocking tasks = " + ((int) ((4398044413952L & j9) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((9223367638808264704L & j9) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: u */
    public final c m14746u() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.m19854a(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m14747v0() {
        if (m14735L0() || m14729H0(this, 0L, 1, null)) {
            return;
        }
        m14735L0();
    }

    /* JADX INFO: renamed from: e8.a$c */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010\u001cJ\u001d\u0010#\u001a\u0004\u0018\u00010\u000f2\n\u0010\"\u001a\u00060\u0004j\u0002`!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\fJ\u0015\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u001fR*\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0015R\u0014\u00106\u001a\u0002048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010?R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\b8\u0010D\"\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010?R\u0016\u0010H\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00100R\u0016\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010IR\b\u0010K\u001a\u00020J8\u0006¨\u0006L"}, m19802d2 = {"Le8/a$c;", "Ljava/lang/Thread;", "<init>", "(Le8/a;)V", "", "index", "(Le8/a;I)V", "", "s", "()Z", "Lm6/E;", "p", "()V", "t", "l", "Le8/h;", "task", DateTokenConverter.CONVERTER_KEY, "(Le8/h;)V", "taskMode", "c", "(I)V", "b", "n", "w", "mode", "k", "f", "()Le8/h;", "scanLocalQueue", "e", "(Z)Le8/h;", "o", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "v", "(I)Le8/h;", "Le8/a$d;", "newState", "u", "(Le8/a$d;)Z", "run", "upperBound", "m", "(I)I", "mayHaveLocalTasks", "g", "indexInArray", "I", "h", "()I", "q", "Le8/n;", "Le8/n;", "localQueue", "Lkotlin/jvm/internal/F;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/internal/F;", "stolenTask", "j", "Le8/a$d;", "state", "", "J", "terminationDeadline", "", "nextParkedWorker", "Ljava/lang/Object;", "()Ljava/lang/Object;", "r", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "Z", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public final class c extends Thread {

        /* JADX INFO: renamed from: p */
        public static final AtomicIntegerFieldUpdater f13088p = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final WorkQueue localQueue;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Ref3<Tasks4> stolenTask;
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
            this.stolenTask = new Ref3<>();
            this.state = d.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f13079s;
            this.rngState = Random.INSTANCE.mo1647c();
        }

        /* JADX INFO: renamed from: j */
        public static final AtomicIntegerFieldUpdater m14749j() {
            return f13088p;
        }

        /* JADX INFO: renamed from: b */
        public final void m14750b(int taskMode) {
            if (taskMode == 0) {
                return;
            }
            CoroutineScheduler.f13077q.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.state != d.TERMINATED) {
                this.state = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m14751c(int taskMode) {
            if (taskMode != 0 && m14768u(d.BLOCKING)) {
                CoroutineScheduler.this.m14747v0();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m14752d(Tasks4 task) {
            int taskMode = task.taskContext.getTaskMode();
            m14758k(taskMode);
            m14751c(taskMode);
            CoroutineScheduler.this.m14740g0(task);
            m14750b(taskMode);
        }

        /* JADX INFO: renamed from: e */
        public final Tasks4 m14753e(boolean scanLocalQueue) {
            Tasks4 tasks4M14762o;
            Tasks4 tasks4M14762o2;
            if (scanLocalQueue) {
                boolean z9 = m14760m(CoroutineScheduler.this.corePoolSize * 2) == 0;
                if (z9 && (tasks4M14762o2 = m14762o()) != null) {
                    return tasks4M14762o2;
                }
                Tasks4 tasks4M14782g = this.localQueue.m14782g();
                if (tasks4M14782g != null) {
                    return tasks4M14782g;
                }
                if (!z9 && (tasks4M14762o = m14762o()) != null) {
                    return tasks4M14762o;
                }
            } else {
                Tasks4 tasks4M14762o3 = m14762o();
                if (tasks4M14762o3 != null) {
                    return tasks4M14762o3;
                }
            }
            return m14769v(3);
        }

        /* JADX INFO: renamed from: f */
        public final Tasks4 m14754f() {
            Tasks4 tasks4M14783h = this.localQueue.m14783h();
            if (tasks4M14783h != null) {
                return tasks4M14783h;
            }
            Tasks4 tasks4M10417d = CoroutineScheduler.this.globalBlockingQueue.m10417d();
            return tasks4M10417d == null ? m14769v(1) : tasks4M10417d;
        }

        /* JADX INFO: renamed from: g */
        public final Tasks4 m14755g(boolean mayHaveLocalTasks) {
            return m14766s() ? m14753e(mayHaveLocalTasks) : m14754f();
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
        public final void m14758k(int mode) {
            this.terminationDeadline = 0L;
            if (this.state == d.PARKING) {
                this.state = d.BLOCKING;
            }
        }

        /* JADX INFO: renamed from: l */
        public final boolean m14759l() {
            return this.nextParkedWorker != CoroutineScheduler.f13079s;
        }

        /* JADX INFO: renamed from: m */
        public final int m14760m(int upperBound) {
            int i9 = this.rngState;
            int i10 = i9 ^ (i9 << 13);
            int i11 = i10 ^ (i10 >> 17);
            int i12 = i11 ^ (i11 << 5);
            this.rngState = i12;
            int i13 = upperBound - 1;
            return (i13 & upperBound) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % upperBound;
        }

        /* JADX INFO: renamed from: n */
        public final void m14761n() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                m14770w();
            }
        }

        /* JADX INFO: renamed from: o */
        public final Tasks4 m14762o() {
            if (m14760m(2) == 0) {
                Tasks4 tasks4M10417d = CoroutineScheduler.this.globalCpuQueue.m10417d();
                return tasks4M10417d != null ? tasks4M10417d : CoroutineScheduler.this.globalBlockingQueue.m10417d();
            }
            Tasks4 tasks4M10417d2 = CoroutineScheduler.this.globalBlockingQueue.m10417d();
            return tasks4M10417d2 != null ? tasks4M10417d2 : CoroutineScheduler.this.globalCpuQueue.m10417d();
        }

        /* JADX INFO: renamed from: p */
        public final void m14763p() {
            loop0: while (true) {
                boolean z9 = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.state == d.TERMINATED) {
                        break loop0;
                    }
                    Tasks4 tasks4M14755g = m14755g(this.mayHaveLocalTasks);
                    if (tasks4M14755g != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        m14752d(tasks4M14755g);
                        break;
                    }
                    this.mayHaveLocalTasks = false;
                    if (this.minDelayUntilStealableTaskNs == 0) {
                        m14767t();
                    } else {
                        if (z9) {
                            m14768u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                            break;
                        }
                        z9 = true;
                    }
                }
            }
            m14768u(d.TERMINATED);
        }

        /* JADX INFO: renamed from: q */
        public final void m14764q(int i9) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.schedulerName);
            sb.append("-worker-");
            sb.append(i9 == 0 ? "TERMINATED" : String.valueOf(i9));
            setName(sb.toString());
            this.indexInArray = i9;
        }

        /* JADX INFO: renamed from: r */
        public final void m14765r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m14763p();
        }

        /* JADX INFO: renamed from: s */
        public final boolean m14766s() {
            long j9;
            if (this.state == d.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f13077q;
            do {
                j9 = atomicLongFieldUpdater.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j9) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.f13077q.compareAndSet(coroutineScheduler, j9, j9 - 4398046511104L));
            this.state = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: t */
        public final void m14767t() {
            if (!m14759l()) {
                CoroutineScheduler.this.m14738T(this);
                return;
            }
            f13088p.set(this, -1);
            while (m14759l() && f13088p.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.state != d.TERMINATED) {
                m14768u(d.PARKING);
                Thread.interrupted();
                m14761n();
            }
        }

        /* JADX INFO: renamed from: u */
        public final boolean m14768u(d newState) {
            d dVar = this.state;
            boolean z9 = dVar == d.CPU_ACQUIRED;
            if (z9) {
                CoroutineScheduler.f13077q.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (dVar != newState) {
                this.state = newState;
            }
            return z9;
        }

        /* JADX INFO: renamed from: v */
        public final Tasks4 m14769v(int stealingMode) {
            int i9 = (int) (CoroutineScheduler.f13077q.get(CoroutineScheduler.this) & 2097151);
            if (i9 < 2) {
                return null;
            }
            int iM14760m = m14760m(i9);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i10 = 0; i10 < i9; i10++) {
                iM14760m++;
                if (iM14760m > i9) {
                    iM14760m = 1;
                }
                c cVarM10308b = coroutineScheduler.workers.m10308b(iM14760m);
                if (cVarM10308b != null && cVarM10308b != this) {
                    long jM14789n = cVarM10308b.localQueue.m14789n(stealingMode, this.stolenTask);
                    if (jM14789n == -1) {
                        Ref3<Tasks4> ref3 = this.stolenTask;
                        Tasks4 tasks4 = ref3.f16745e;
                        ref3.f16745e = null;
                        return tasks4;
                    }
                    if (jM14789n > 0) {
                        jMin = Math.min(jMin, jM14789n);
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
        public final void m14770w() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.workers) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.f13077q.get(coroutineScheduler) & 2097151)) <= coroutineScheduler.corePoolSize) {
                        return;
                    }
                    if (f13088p.compareAndSet(this, -1, 1)) {
                        int i9 = this.indexInArray;
                        m14764q(0);
                        coroutineScheduler.m14739W(this, i9, 0);
                        int andDecrement = (int) (CoroutineScheduler.f13077q.getAndDecrement(coroutineScheduler) & 2097151);
                        if (andDecrement != i9) {
                            c cVarM10308b = coroutineScheduler.workers.m10308b(andDecrement);
                            Intrinsics.m19856c(cVarM10308b);
                            c cVar = cVarM10308b;
                            coroutineScheduler.workers.m10309c(i9, cVar);
                            cVar.m14764q(i9);
                            coroutineScheduler.m14739W(cVar, andDecrement, i9);
                        }
                        coroutineScheduler.workers.m10309c(andDecrement, null);
                        Unit unit = Unit.f18551a;
                        this.state = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(CoroutineScheduler coroutineScheduler, int i9) {
            this();
            m14764q(i9);
        }
    }
}
