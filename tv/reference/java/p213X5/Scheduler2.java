package p213X5;

import java.util.concurrent.TimeUnit;
import p222Y5.Disposable;
import p316g6.NewThreadWorker;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: X5.g, reason: use source file name */
/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Scheduler2 {

    /* JADX INFO: renamed from: a */
    public static boolean f6342a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b */
    public static final long f6343b = m7683a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    /* JADX INFO: renamed from: X5.g$a */
    /* JADX INFO: compiled from: Scheduler.java */
    public static final class a implements Disposable, Runnable {

        /* JADX INFO: renamed from: e */
        public final Runnable f6344e;

        /* JADX INFO: renamed from: i */
        public final b f6345i;

        /* JADX INFO: renamed from: j */
        public Thread f6346j;

        public a(Runnable runnable, b bVar) {
            this.f6344e = runnable;
            this.f6345i = bVar;
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f6346j == Thread.currentThread()) {
                b bVar = this.f6345i;
                if (bVar instanceof NewThreadWorker) {
                    ((NewThreadWorker) bVar).m15203h();
                    return;
                }
            }
            this.f6345i.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6346j = Thread.currentThread();
            try {
                this.f6344e.run();
                dispose();
                this.f6346j = null;
            } catch (Throwable th) {
                try {
                    RxJavaPlugins.m18857k(th);
                    throw th;
                } catch (Throwable th2) {
                    dispose();
                    this.f6346j = null;
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: X5.g$b */
    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class b implements Disposable {
        /* JADX INFO: renamed from: a */
        public long m7685a(TimeUnit timeUnit) {
            return Scheduler2.m7684b(timeUnit);
        }

        /* JADX INFO: renamed from: b */
        public Disposable mo7686b(Runnable runnable) {
            return mo7358c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: c */
        public abstract Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit);
    }

    /* JADX INFO: renamed from: a */
    public static long m7683a(long j9, String str) {
        if ("seconds".equalsIgnoreCase(str)) {
            return TimeUnit.SECONDS.toNanos(j9);
        }
        return "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j9) : TimeUnit.MINUTES.toNanos(j9);
    }

    /* JADX INFO: renamed from: b */
    public static long m7684b(TimeUnit timeUnit) {
        return !f6342a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: c */
    public abstract b mo7356c();

    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        b bVarMo7356c = mo7356c();
        a aVar = new a(RxJavaPlugins.m18858l(runnable), bVarMo7356c);
        bVarMo7356c.mo7358c(aVar, j9, timeUnit);
        return aVar;
    }
}
