package p247Y6;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p157P6.Scheduler2;
import p167Q6.Disposable;
import p197T6.EmptyDisposable;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: Y6.m, reason: use source file name */
/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TrampolineScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public static final TrampolineScheduler f12490c = new TrampolineScheduler();

    /* JADX INFO: renamed from: Y6.m$a */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final Runnable f12491e;

        /* JADX INFO: renamed from: i */
        public final c f12492i;

        /* JADX INFO: renamed from: j */
        public final long f12493j;

        public a(Runnable runnable, c cVar, long j10) {
            this.f12491e = runnable;
            this.f12492i = cVar;
            this.f12493j = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12492i.f12501k) {
                return;
            }
            long jM9696a = this.f12492i.m9696a(TimeUnit.MILLISECONDS);
            long j10 = this.f12493j;
            if (j10 > jM9696a) {
                try {
                    Thread.sleep(j10 - jM9696a);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    RxJavaPlugins.m15686k(e10);
                    return;
                }
            }
            if (this.f12492i.f12501k) {
                return;
            }
            this.f12491e.run();
        }
    }

    /* JADX INFO: renamed from: Y6.m$b */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: e */
        public final Runnable f12494e;

        /* JADX INFO: renamed from: i */
        public final long f12495i;

        /* JADX INFO: renamed from: j */
        public final int f12496j;

        /* JADX INFO: renamed from: k */
        public volatile boolean f12497k;

        public b(Runnable runnable, Long l10, int i10) {
            this.f12494e = runnable;
            this.f12495i = l10.longValue();
            this.f12496j = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.f12495i, bVar.f12495i);
            return iCompare == 0 ? Integer.compare(this.f12496j, bVar.f12496j) : iCompare;
        }
    }

    /* JADX INFO: renamed from: Y6.m$c */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class c extends Scheduler2.b implements Disposable {

        /* JADX INFO: renamed from: e */
        public final PriorityBlockingQueue<b> f12498e = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: i */
        public final AtomicInteger f12499i = new AtomicInteger();

        /* JADX INFO: renamed from: j */
        public final AtomicInteger f12500j = new AtomicInteger();

        /* JADX INFO: renamed from: k */
        public volatile boolean f12501k;

        /* JADX INFO: renamed from: Y6.m$c$a */
        /* JADX INFO: compiled from: TrampolineScheduler.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: e */
            public final b f12502e;

            public a(b bVar) {
                this.f12502e = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f12502e.f12497k = true;
                c.this.f12498e.remove(this.f12502e);
            }
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo9697b(Runnable runnable) {
            return m13908f(runnable, m9696a(TimeUnit.MILLISECONDS));
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            long jM9696a = m9696a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j10);
            return m13908f(new a(runnable, this, jM9696a), jM9696a);
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            this.f12501k = true;
        }

        /* JADX INFO: renamed from: f */
        public Disposable m13908f(Runnable runnable, long j10) {
            if (this.f12501k) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f12500j.incrementAndGet());
            this.f12498e.add(bVar);
            if (this.f12499i.getAndIncrement() != 0) {
                return Disposable.m10243d(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f12501k) {
                b bVarPoll = this.f12498e.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f12499i.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.f12497k) {
                    bVarPoll.f12494e.run();
                }
            }
            this.f12498e.clear();
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e */
    public static TrampolineScheduler m13906e() {
        return f12490c;
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new c();
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            RxJavaPlugins.m15687l(runnable).run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m15686k(e10);
        }
        return EmptyDisposable.INSTANCE;
    }
}
