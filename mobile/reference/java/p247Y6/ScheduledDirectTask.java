package p247Y6;

import java.util.concurrent.Callable;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: Y6.i, reason: use source file name */
/* JADX INFO: compiled from: ScheduledDirectTask.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    public ScheduledDirectTask(Runnable runnable, boolean z9) {
        super(runnable, z9);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f12412j = Thread.currentThread();
        try {
            try {
                this.f12410e.run();
                return null;
            } finally {
                lazySet(AbstractDirectTask.f12408k);
                this.f12412j = null;
            }
        } catch (Throwable th) {
            RxJavaPlugins.m15686k(th);
            throw th;
        }
    }

    @Override // p247Y6.AbstractDirectTask, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
