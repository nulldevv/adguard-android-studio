package p316g6;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p213X5.Scheduler2;
import p222Y5.Disposable;
import p222Y5.DisposableContainer;
import p255b6.EmptyDisposable;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: g6.g, reason: use source file name */
/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: classes2.dex */
public class NewThreadWorker extends Scheduler2.b implements Disposable {

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f13562e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f13563i;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f13562e = SchedulerPoolFactory.m15206a(threadFactory);
    }

    @Override // p213X5.Scheduler2.b
    /* JADX INFO: renamed from: b */
    public Disposable mo7686b(Runnable runnable) {
        return mo7358c(runnable, 0L, null);
    }

    @Override // p213X5.Scheduler2.b
    /* JADX INFO: renamed from: c */
    public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
        return this.f13563i ? EmptyDisposable.INSTANCE : m15201f(runnable, j9, timeUnit, null);
    }

    @Override // p222Y5.Disposable
    public void dispose() {
        if (this.f13563i) {
            return;
        }
        this.f13563i = true;
        this.f13562e.shutdownNow();
    }

    /* JADX INFO: renamed from: f */
    public ScheduledRunnable m15201f(Runnable runnable, long j9, TimeUnit timeUnit, DisposableContainer disposableContainer) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m18858l(runnable), disposableContainer);
        if (disposableContainer != null && !disposableContainer.mo8289b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            scheduledRunnable.m15205a(j9 <= 0 ? this.f13562e.submit((Callable) scheduledRunnable) : this.f13562e.schedule((Callable) scheduledRunnable, j9, timeUnit));
        } catch (RejectedExecutionException e9) {
            if (disposableContainer != null) {
                disposableContainer.mo8288a(scheduledRunnable);
            }
            RxJavaPlugins.m18857k(e9);
        }
        return scheduledRunnable;
    }

    /* JADX INFO: renamed from: g */
    public Disposable m15202g(Runnable runnable, long j9, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m18858l(runnable), true);
        try {
            scheduledDirectTask.m15184b(j9 <= 0 ? this.f13562e.submit(scheduledDirectTask) : this.f13562e.schedule(scheduledDirectTask, j9, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e9) {
            RxJavaPlugins.m18857k(e9);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m15203h() {
        if (this.f13563i) {
            return;
        }
        this.f13563i = true;
        this.f13562e.shutdown();
    }
}
