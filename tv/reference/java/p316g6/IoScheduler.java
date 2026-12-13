package p316g6;

import androidx.p516lifecycle.C2833e;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Scheduler2;
import p222Y5.CompositeDisposable;
import p222Y5.Disposable;
import p255b6.EmptyDisposable;

/* JADX INFO: renamed from: g6.e, reason: use source file name */
/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class IoScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final RxThreadFactory f13540e;

    /* JADX INFO: renamed from: f */
    public static final RxThreadFactory f13541f;

    /* JADX INFO: renamed from: i */
    public static final c f13544i;

    /* JADX INFO: renamed from: j */
    public static boolean f13545j;

    /* JADX INFO: renamed from: k */
    public static final a f13546k;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f13547c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<a> f13548d;

    /* JADX INFO: renamed from: h */
    public static final TimeUnit f13543h = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: g */
    public static final long f13542g = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: renamed from: g6.e$a */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final long f13549e;

        /* JADX INFO: renamed from: i */
        public final ConcurrentLinkedQueue<c> f13550i;

        /* JADX INFO: renamed from: j */
        public final CompositeDisposable f13551j;

        /* JADX INFO: renamed from: k */
        public final ScheduledExecutorService f13552k;

        /* JADX INFO: renamed from: l */
        public final Future<?> f13553l;

        /* JADX INFO: renamed from: m */
        public final ThreadFactory f13554m;

        public a(long j9, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j9) : 0L;
            this.f13549e = nanos;
            this.f13550i = new ConcurrentLinkedQueue<>();
            this.f13551j = new CompositeDisposable();
            this.f13554m = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, IoScheduler.f13541f);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f13552k = scheduledExecutorServiceNewScheduledThreadPool;
            this.f13553l = scheduledFutureScheduleWithFixedDelay;
        }

        /* JADX INFO: renamed from: a */
        public static void m15194a(ConcurrentLinkedQueue<c> concurrentLinkedQueue, CompositeDisposable compositeDisposable) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jM15195c = m15195c();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.m15199i() > jM15195c) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    compositeDisposable.mo8288a(cVar);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static long m15195c() {
            return System.nanoTime();
        }

        /* JADX INFO: renamed from: b */
        public c m15196b() {
            if (this.f13551j.m8292g()) {
                return IoScheduler.f13544i;
            }
            while (!this.f13550i.isEmpty()) {
                c cVarPoll = this.f13550i.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f13554m);
            this.f13551j.mo8289b(cVar);
            return cVar;
        }

        /* JADX INFO: renamed from: d */
        public void m15197d(c cVar) {
            cVar.m15200j(m15195c() + this.f13549e);
            this.f13550i.offer(cVar);
        }

        /* JADX INFO: renamed from: e */
        public void m15198e() {
            this.f13551j.dispose();
            Future<?> future = this.f13553l;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f13552k;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m15194a(this.f13550i, this.f13551j);
        }
    }

    /* JADX INFO: renamed from: g6.e$b */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class b extends Scheduler2.b implements Runnable {

        /* JADX INFO: renamed from: i */
        public final a f13556i;

        /* JADX INFO: renamed from: j */
        public final c f13557j;

        /* JADX INFO: renamed from: k */
        public final AtomicBoolean f13558k = new AtomicBoolean();

        /* JADX INFO: renamed from: e */
        public final CompositeDisposable f13555e = new CompositeDisposable();

        public b(a aVar) {
            this.f13556i = aVar;
            this.f13557j = aVar.m15196b();
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            return this.f13555e.m8292g() ? EmptyDisposable.INSTANCE : this.f13557j.m15201f(runnable, j9, timeUnit, this.f13555e);
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f13558k.compareAndSet(false, true)) {
                this.f13555e.dispose();
                if (IoScheduler.f13545j) {
                    this.f13557j.m15201f(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f13556i.m15197d(this.f13557j);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13556i.m15197d(this.f13557j);
        }
    }

    /* JADX INFO: renamed from: g6.e$c */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class c extends NewThreadWorker {

        /* JADX INFO: renamed from: j */
        public long f13559j;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f13559j = 0L;
        }

        /* JADX INFO: renamed from: i */
        public long m15199i() {
            return this.f13559j;
        }

        /* JADX INFO: renamed from: j */
        public void m15200j(long j9) {
            this.f13559j = j9;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f13544i = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        f13540e = rxThreadFactory;
        f13541f = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        f13545j = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, rxThreadFactory);
        f13546k = aVar;
        aVar.m15198e();
    }

    public IoScheduler() {
        this(f13540e);
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new b(this.f13548d.get());
    }

    /* JADX INFO: renamed from: e */
    public void m15193e() {
        a aVar = new a(f13542g, f13543h, this.f13547c);
        if (C2833e.m9462a(this.f13548d, f13546k, aVar)) {
            return;
        }
        aVar.m15198e();
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f13547c = threadFactory;
        this.f13548d = new AtomicReference<>(f13546k);
        m15193e();
    }
}
