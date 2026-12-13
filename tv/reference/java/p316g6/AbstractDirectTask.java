package p316g6;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p222Y5.Disposable;
import p265c6.C3469a;

/* JADX INFO: renamed from: g6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDirectTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable {

    /* JADX INFO: renamed from: k */
    public static final FutureTask<Void> f13498k;

    /* JADX INFO: renamed from: l */
    public static final FutureTask<Void> f13499l;

    /* JADX INFO: renamed from: e */
    public final Runnable f13500e;

    /* JADX INFO: renamed from: i */
    public final boolean f13501i;

    /* JADX INFO: renamed from: j */
    public Thread f13502j;

    static {
        Runnable runnable = C3469a.f8534b;
        f13498k = new FutureTask<>(runnable, null);
        f13499l = new FutureTask<>(runnable, null);
    }

    public AbstractDirectTask(Runnable runnable, boolean z9) {
        this.f13500e = runnable;
        this.f13501i = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m15183a(Future<?> future) {
        if (this.f13502j == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f13501i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m15184b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f13498k) {
                return;
            }
            if (future2 == f13499l) {
                m15183a(future);
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p222Y5.Disposable
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f13498k || future == (futureTask = f13499l) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        m15183a(future);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        String str;
        Future<?> future = get();
        if (future == f13498k) {
            str = "Finished";
        } else if (future == f13499l) {
            str = "Disposed";
        } else if (this.f13502j != null) {
            str = "Running on " + this.f13502j;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
