package p209U8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p159P8.CoroutineDispatcher;
import p159P8.CoroutineExceptionHandler2;
import p159P8.DefaultExecutor2;
import p159P8.Delay;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.m, reason: use source file name */
/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0017¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u00060\fj\u0002`\r0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010$\u001a\u00060 j\u0002`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u000b\u0010&\u001a\u00020%8\u0002X\u0082\u0004¨\u0006("}, m34209d2 = {"LU8/m;", "LP8/D;", "LP8/N;", "dispatcher", "", "parallelism", "<init>", "(LP8/D;I)V", "limitedParallelism", "(I)LP8/D;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatchYield", "", "P0", "()Z", "I0", "()Ljava/lang/Runnable;", "e", "LP8/D;", IntegerTokenConverter.CONVERTER_KEY, "I", "LU8/r;", "k", "LU8/r;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "l", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class LimitedDispatcher extends CoroutineDispatcher implements Delay {

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f10521m = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int parallelism;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Delay f10524j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final LockFreeTaskQueue<Runnable> queue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Object workerAllocationLock;
    private volatile int runningWorkers;

    /* JADX INFO: renamed from: U8.m$a */
    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LU8/m$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(LU8/m;Ljava/lang/Runnable;)V", "Le7/E;", "run", "()V", "e", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public final class a implements Runnable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    CoroutineExceptionHandler2.m9837a(CoroutineContextImpl4.f36107e, th);
                }
                Runnable runnableM11972I0 = LimitedDispatcher.this.m11972I0();
                if (runnableM11972I0 == null) {
                    return;
                }
                this.currentTask = runnableM11972I0;
                i10++;
                if (i10 >= 16 && LimitedDispatcher.this.dispatcher.isDispatchNeeded(LimitedDispatcher.this)) {
                    LimitedDispatcher.this.dispatcher.dispatch(LimitedDispatcher.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LimitedDispatcher(CoroutineDispatcher coroutineDispatcher, int i10) {
        this.dispatcher = coroutineDispatcher;
        this.parallelism = i10;
        Delay delay = coroutineDispatcher instanceof Delay ? (Delay) coroutineDispatcher : null;
        this.f10524j = delay == null ? DefaultExecutor2.m9867a() : delay;
        this.queue = new LockFreeTaskQueue<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: renamed from: I0 */
    public final Runnable m11972I0() {
        while (true) {
            Runnable runnableM11995d = this.queue.m11995d();
            if (runnableM11995d != null) {
                return runnableM11995d;
            }
            synchronized (this.workerAllocationLock) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10521m;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.queue.m11994c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m11973P0() {
        synchronized (this.workerAllocationLock) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10521m;
            if (atomicIntegerFieldUpdater.get(this) >= this.parallelism) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        Runnable runnableM11972I0;
        this.queue.m11992a(block);
        if (f10521m.get(this) >= this.parallelism || !m11973P0() || (runnableM11972I0 = m11972I0()) == null) {
            return;
        }
        this.dispatcher.dispatch(this, new a(runnableM11972I0));
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        Runnable runnableM11972I0;
        this.queue.m11992a(block);
        if (f10521m.get(this) >= this.parallelism || !m11973P0() || (runnableM11972I0 = m11972I0()) == null) {
            return;
        }
        this.dispatcher.dispatchYield(this, new a(runnableM11972I0));
    }

    @Override // p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m11974a(parallelism);
        return parallelism >= this.parallelism ? this : super.limitedParallelism(parallelism);
    }
}
