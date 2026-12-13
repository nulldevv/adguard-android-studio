package p316g6;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Scheduler2;
import p222Y5.CompositeDisposable;
import p222Y5.Disposable;
import p255b6.EmptyDisposable;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: g6.l, reason: use source file name */
/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final RxThreadFactory f13573e;

    /* JADX INFO: renamed from: f */
    public static final ScheduledExecutorService f13574f;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f13575c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<ScheduledExecutorService> f13576d;

    /* JADX INFO: renamed from: g6.l$a */
    /* JADX INFO: compiled from: SingleScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final ScheduledExecutorService f13577e;

        /* JADX INFO: renamed from: i */
        public final CompositeDisposable f13578i = new CompositeDisposable();

        /* JADX INFO: renamed from: j */
        public volatile boolean f13579j;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f13577e = scheduledExecutorService;
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            if (this.f13579j) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m18858l(runnable), this.f13578i);
            this.f13578i.mo8289b(scheduledRunnable);
            try {
                scheduledRunnable.m15205a(j9 <= 0 ? this.f13577e.submit((Callable) scheduledRunnable) : this.f13577e.schedule((Callable) scheduledRunnable, j9, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e9) {
                dispose();
                RxJavaPlugins.m18857k(e9);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f13579j) {
                return;
            }
            this.f13579j = true;
            this.f13578i.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f13574f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f13573e = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public SingleScheduler() {
        this(f13573e);
    }

    /* JADX INFO: renamed from: e */
    public static ScheduledExecutorService m15209e(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.m15206a(threadFactory);
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new a(this.f13576d.get());
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m18858l(runnable), true);
        try {
            scheduledDirectTask.m15184b(j9 <= 0 ? this.f13576d.get().submit(scheduledDirectTask) : this.f13576d.get().schedule(scheduledDirectTask, j9, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e9) {
            RxJavaPlugins.m18857k(e9);
            return EmptyDisposable.INSTANCE;
        }
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f13576d = atomicReference;
        this.f13575c = threadFactory;
        atomicReference.lazySet(m15209e(threadFactory));
    }
}
