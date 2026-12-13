package p247Y6;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Scheduler2;
import p167Q6.CompositeDisposable;
import p167Q6.Disposable;
import p197T6.EmptyDisposable;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: Y6.l, reason: use source file name */
/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SingleScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final RxThreadFactory f12483e;

    /* JADX INFO: renamed from: f */
    public static final ScheduledExecutorService f12484f;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f12485c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<ScheduledExecutorService> f12486d;

    /* JADX INFO: renamed from: Y6.l$a */
    /* JADX INFO: compiled from: SingleScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final ScheduledExecutorService f12487e;

        /* JADX INFO: renamed from: i */
        public final CompositeDisposable f12488i = new CompositeDisposable();

        /* JADX INFO: renamed from: j */
        public volatile boolean f12489j;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f12487e = scheduledExecutorService;
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f12489j) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m15687l(runnable), this.f12488i);
            this.f12488i.mo10239b(scheduledRunnable);
            try {
                scheduledRunnable.m13901a(j10 <= 0 ? this.f12487e.submit((Callable) scheduledRunnable) : this.f12487e.schedule((Callable) scheduledRunnable, j10, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e10) {
                dispose();
                RxJavaPlugins.m15686k(e10);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f12489j) {
                return;
            }
            this.f12489j = true;
            this.f12488i.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f12484f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f12483e = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public SingleScheduler() {
        this(f12483e);
    }

    /* JADX INFO: renamed from: e */
    public static ScheduledExecutorService m13905e(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.m13902a(threadFactory);
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new a(this.f12486d.get());
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m15687l(runnable), true);
        try {
            scheduledDirectTask.m13880b(j10 <= 0 ? this.f12486d.get().submit(scheduledDirectTask) : this.f12486d.get().schedule(scheduledDirectTask, j10, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e10) {
            RxJavaPlugins.m15686k(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f12486d = atomicReference;
        this.f12485c = threadFactory;
        atomicReference.lazySet(m13905e(threadFactory));
    }
}
