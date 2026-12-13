package p247Y6;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p157P6.Scheduler2;
import p167Q6.Disposable;
import p167Q6.DisposableContainer;
import p197T6.EmptyDisposable;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: Y6.g, reason: use source file name */
/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: classes3.dex */
public class NewThreadWorker extends Scheduler2.b implements Disposable {

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f12472e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f12473i;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f12472e = SchedulerPoolFactory.m13902a(threadFactory);
    }

    @Override // p157P6.Scheduler2.b
    /* JADX INFO: renamed from: b */
    public Disposable mo9697b(Runnable runnable) {
        return mo9289c(runnable, 0L, null);
    }

    @Override // p157P6.Scheduler2.b
    /* JADX INFO: renamed from: c */
    public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f12473i ? EmptyDisposable.INSTANCE : m13897f(runnable, j10, timeUnit, null);
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        if (this.f12473i) {
            return;
        }
        this.f12473i = true;
        this.f12472e.shutdownNow();
    }

    /* JADX INFO: renamed from: f */
    public ScheduledRunnable m13897f(Runnable runnable, long j10, TimeUnit timeUnit, DisposableContainer disposableContainer) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m15687l(runnable), disposableContainer);
        if (disposableContainer != null && !disposableContainer.mo10239b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            scheduledRunnable.m13901a(j10 <= 0 ? this.f12472e.submit((Callable) scheduledRunnable) : this.f12472e.schedule((Callable) scheduledRunnable, j10, timeUnit));
        } catch (RejectedExecutionException e10) {
            if (disposableContainer != null) {
                disposableContainer.mo10240c(scheduledRunnable);
            }
            RxJavaPlugins.m15686k(e10);
        }
        return scheduledRunnable;
    }

    /* JADX INFO: renamed from: g */
    public Disposable m13898g(Runnable runnable, long j10, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m15687l(runnable), true);
        try {
            scheduledDirectTask.m13880b(j10 <= 0 ? this.f12472e.submit(scheduledDirectTask) : this.f12472e.schedule(scheduledDirectTask, j10, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e10) {
            RxJavaPlugins.m15686k(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m13899h() {
        if (this.f12473i) {
            return;
        }
        this.f12473i = true;
        this.f12472e.shutdown();
    }
}
