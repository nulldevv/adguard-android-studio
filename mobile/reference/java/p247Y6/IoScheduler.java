package p247Y6;

import androidx.p562lifecycle.C3554e;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Scheduler2;
import p167Q6.CompositeDisposable;
import p167Q6.Disposable;
import p197T6.EmptyDisposable;

/* JADX INFO: renamed from: Y6.e, reason: use source file name */
/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class IoScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final RxThreadFactory f12450e;

    /* JADX INFO: renamed from: f */
    public static final RxThreadFactory f12451f;

    /* JADX INFO: renamed from: i */
    public static final c f12454i;

    /* JADX INFO: renamed from: j */
    public static boolean f12455j;

    /* JADX INFO: renamed from: k */
    public static final a f12456k;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f12457c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<a> f12458d;

    /* JADX INFO: renamed from: h */
    public static final TimeUnit f12453h = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: g */
    public static final long f12452g = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: renamed from: Y6.e$a */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final long f12459e;

        /* JADX INFO: renamed from: i */
        public final ConcurrentLinkedQueue<c> f12460i;

        /* JADX INFO: renamed from: j */
        public final CompositeDisposable f12461j;

        /* JADX INFO: renamed from: k */
        public final ScheduledExecutorService f12462k;

        /* JADX INFO: renamed from: l */
        public final Future<?> f12463l;

        /* JADX INFO: renamed from: m */
        public final ThreadFactory f12464m;

        public a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f12459e = nanos;
            this.f12460i = new ConcurrentLinkedQueue<>();
            this.f12461j = new CompositeDisposable();
            this.f12464m = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, IoScheduler.f12451f);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f12462k = scheduledExecutorServiceNewScheduledThreadPool;
            this.f12463l = scheduledFutureScheduleWithFixedDelay;
        }

        /* JADX INFO: renamed from: a */
        public static void m13890a(ConcurrentLinkedQueue<c> concurrentLinkedQueue, CompositeDisposable compositeDisposable) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jM13891c = m13891c();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.m13895i() > jM13891c) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    compositeDisposable.mo10240c(cVar);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static long m13891c() {
            return System.nanoTime();
        }

        /* JADX INFO: renamed from: b */
        public c m13892b() {
            if (this.f12461j.m10242g()) {
                return IoScheduler.f12454i;
            }
            while (!this.f12460i.isEmpty()) {
                c cVarPoll = this.f12460i.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f12464m);
            this.f12461j.mo10239b(cVar);
            return cVar;
        }

        /* JADX INFO: renamed from: d */
        public void m13893d(c cVar) {
            cVar.m13896j(m13891c() + this.f12459e);
            this.f12460i.offer(cVar);
        }

        /* JADX INFO: renamed from: e */
        public void m13894e() {
            this.f12461j.dispose();
            Future<?> future = this.f12463l;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f12462k;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m13890a(this.f12460i, this.f12461j);
        }
    }

    /* JADX INFO: renamed from: Y6.e$b */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class b extends Scheduler2.b implements Runnable {

        /* JADX INFO: renamed from: i */
        public final a f12466i;

        /* JADX INFO: renamed from: j */
        public final c f12467j;

        /* JADX INFO: renamed from: k */
        public final AtomicBoolean f12468k = new AtomicBoolean();

        /* JADX INFO: renamed from: e */
        public final CompositeDisposable f12465e = new CompositeDisposable();

        public b(a aVar) {
            this.f12466i = aVar;
            this.f12467j = aVar.m13892b();
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f12465e.m10242g() ? EmptyDisposable.INSTANCE : this.f12467j.m13897f(runnable, j10, timeUnit, this.f12465e);
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f12468k.compareAndSet(false, true)) {
                this.f12465e.dispose();
                if (IoScheduler.f12455j) {
                    this.f12467j.m13897f(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f12466i.m13893d(this.f12467j);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12466i.m13893d(this.f12467j);
        }
    }

    /* JADX INFO: renamed from: Y6.e$c */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class c extends NewThreadWorker {

        /* JADX INFO: renamed from: j */
        public long f12469j;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f12469j = 0L;
        }

        /* JADX INFO: renamed from: i */
        public long m13895i() {
            return this.f12469j;
        }

        /* JADX INFO: renamed from: j */
        public void m13896j(long j10) {
            this.f12469j = j10;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f12454i = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        f12450e = rxThreadFactory;
        f12451f = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        f12455j = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, rxThreadFactory);
        f12456k = aVar;
        aVar.m13894e();
    }

    public IoScheduler() {
        this(f12450e);
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new b(this.f12458d.get());
    }

    /* JADX INFO: renamed from: e */
    public void m13889e() {
        a aVar = new a(f12452g, f12453h, this.f12457c);
        if (C3554e.m15112a(this.f12458d, f12456k, aVar)) {
            return;
        }
        aVar.m13894e();
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f12457c = threadFactory;
        this.f12458d = new AtomicReference<>(f12456k);
        m13889e();
    }
}
