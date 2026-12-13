package p157P6;

import java.util.concurrent.TimeUnit;
import p167Q6.Disposable;
import p247Y6.NewThreadWorker;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: P6.g, reason: use source file name */
/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Scheduler2 {

    /* JADX INFO: renamed from: a */
    public static boolean f8395a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b */
    public static final long f8396b = m9694a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    /* JADX INFO: renamed from: P6.g$a */
    /* JADX INFO: compiled from: Scheduler.java */
    public static final class a implements Disposable, Runnable {

        /* JADX INFO: renamed from: e */
        public final Runnable f8397e;

        /* JADX INFO: renamed from: i */
        public final b f8398i;

        /* JADX INFO: renamed from: j */
        public Thread f8399j;

        public a(Runnable runnable, b bVar) {
            this.f8397e = runnable;
            this.f8398i = bVar;
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f8399j == Thread.currentThread()) {
                b bVar = this.f8398i;
                if (bVar instanceof NewThreadWorker) {
                    ((NewThreadWorker) bVar).m13899h();
                    return;
                }
            }
            this.f8398i.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8399j = Thread.currentThread();
            try {
                this.f8397e.run();
                dispose();
                this.f8399j = null;
            } catch (Throwable th) {
                try {
                    RxJavaPlugins.m15686k(th);
                    throw th;
                } catch (Throwable th2) {
                    dispose();
                    this.f8399j = null;
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: P6.g$b */
    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class b implements Disposable {
        /* JADX INFO: renamed from: a */
        public long m9696a(TimeUnit timeUnit) {
            return Scheduler2.m9695b(timeUnit);
        }

        /* JADX INFO: renamed from: b */
        public Disposable mo9697b(Runnable runnable) {
            return mo9289c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: c */
        public abstract Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit);
    }

    /* JADX INFO: renamed from: a */
    public static long m9694a(long j10, String str) {
        if ("seconds".equalsIgnoreCase(str)) {
            return TimeUnit.SECONDS.toNanos(j10);
        }
        return "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j10) : TimeUnit.MINUTES.toNanos(j10);
    }

    /* JADX INFO: renamed from: b */
    public static long m9695b(TimeUnit timeUnit) {
        return !f8395a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: c */
    public abstract b mo9287c();

    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        b bVarMo9287c = mo9287c();
        a aVar = new a(RxJavaPlugins.m15687l(runnable), bVarMo9287c);
        bVarMo9287c.mo9289c(aVar, j10, timeUnit);
        return aVar;
    }
}
