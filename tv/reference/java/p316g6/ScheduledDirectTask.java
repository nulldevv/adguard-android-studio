package p316g6;

import java.util.concurrent.Callable;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: g6.i, reason: use source file name */
/* JADX INFO: compiled from: ScheduledDirectTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    public ScheduledDirectTask(Runnable runnable, boolean z9) {
        super(runnable, z9);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f13502j = Thread.currentThread();
        try {
            try {
                this.f13500e.run();
                return null;
            } finally {
                lazySet(AbstractDirectTask.f13498k);
                this.f13502j = null;
            }
        } catch (Throwable th) {
            RxJavaPlugins.m18857k(th);
            throw th;
        }
    }

    @Override // p316g6.AbstractDirectTask, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
