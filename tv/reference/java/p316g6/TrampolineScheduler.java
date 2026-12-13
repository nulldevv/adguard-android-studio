package p316g6;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p213X5.Scheduler2;
import p222Y5.Disposable;
import p255b6.EmptyDisposable;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: g6.m, reason: use source file name */
/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TrampolineScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public static final TrampolineScheduler f13580c = new TrampolineScheduler();

    /* JADX INFO: renamed from: g6.m$a */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final Runnable f13581e;

        /* JADX INFO: renamed from: i */
        public final c f13582i;

        /* JADX INFO: renamed from: j */
        public final long f13583j;

        public a(Runnable runnable, c cVar, long j9) {
            this.f13581e = runnable;
            this.f13582i = cVar;
            this.f13583j = j9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13582i.f13591k) {
                return;
            }
            long jM7685a = this.f13582i.m7685a(TimeUnit.MILLISECONDS);
            long j9 = this.f13583j;
            if (j9 > jM7685a) {
                try {
                    Thread.sleep(j9 - jM7685a);
                } catch (InterruptedException e9) {
                    Thread.currentThread().interrupt();
                    RxJavaPlugins.m18857k(e9);
                    return;
                }
            }
            if (this.f13582i.f13591k) {
                return;
            }
            this.f13581e.run();
        }
    }

    /* JADX INFO: renamed from: g6.m$b */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: e */
        public final Runnable f13584e;

        /* JADX INFO: renamed from: i */
        public final long f13585i;

        /* JADX INFO: renamed from: j */
        public final int f13586j;

        /* JADX INFO: renamed from: k */
        public volatile boolean f13587k;

        public b(Runnable runnable, Long l9, int i9) {
            this.f13584e = runnable;
            this.f13585i = l9.longValue();
            this.f13586j = i9;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.f13585i, bVar.f13585i);
            return iCompare == 0 ? Integer.compare(this.f13586j, bVar.f13586j) : iCompare;
        }
    }

    /* JADX INFO: renamed from: g6.m$c */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class c extends Scheduler2.b implements Disposable {

        /* JADX INFO: renamed from: e */
        public final PriorityBlockingQueue<b> f13588e = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: i */
        public final AtomicInteger f13589i = new AtomicInteger();

        /* JADX INFO: renamed from: j */
        public final AtomicInteger f13590j = new AtomicInteger();

        /* JADX INFO: renamed from: k */
        public volatile boolean f13591k;

        /* JADX INFO: renamed from: g6.m$c$a */
        /* JADX INFO: compiled from: TrampolineScheduler.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final b f13592e;

            public a(b bVar) {
                this.f13592e = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13592e.f13587k = true;
                c.this.f13588e.remove(this.f13592e);
            }
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo7686b(Runnable runnable) {
            return m15212f(runnable, m7685a(TimeUnit.MILLISECONDS));
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            long jM7685a = m7685a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j9);
            return m15212f(new a(runnable, this, jM7685a), jM7685a);
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            this.f13591k = true;
        }

        /* JADX INFO: renamed from: f */
        public Disposable m15212f(Runnable runnable, long j9) {
            if (this.f13591k) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j9), this.f13590j.incrementAndGet());
            this.f13588e.add(bVar);
            if (this.f13589i.getAndIncrement() != 0) {
                return Disposable.m8293d(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f13591k) {
                b bVarPoll = this.f13588e.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f13589i.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.f13587k) {
                    bVarPoll.f13584e.run();
                }
            }
            this.f13588e.clear();
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e */
    public static TrampolineScheduler m15210e() {
        return f13580c;
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new c();
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j9);
            RxJavaPlugins.m18858l(runnable).run();
        } catch (InterruptedException e9) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m18857k(e9);
        }
        return EmptyDisposable.INSTANCE;
    }
}
