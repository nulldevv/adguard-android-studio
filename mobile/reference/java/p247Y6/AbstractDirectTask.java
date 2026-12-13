package p247Y6;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p167Q6.Disposable;
import p207U6.C2183a;

/* JADX INFO: renamed from: Y6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDirectTask.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable {

    /* JADX INFO: renamed from: k */
    public static final FutureTask<Void> f12408k;

    /* JADX INFO: renamed from: l */
    public static final FutureTask<Void> f12409l;

    /* JADX INFO: renamed from: e */
    public final Runnable f12410e;

    /* JADX INFO: renamed from: i */
    public final boolean f12411i;

    /* JADX INFO: renamed from: j */
    public Thread f12412j;

    static {
        Runnable runnable = C2183a.f10457b;
        f12408k = new FutureTask<>(runnable, null);
        f12409l = new FutureTask<>(runnable, null);
    }

    public AbstractDirectTask(Runnable runnable, boolean z9) {
        this.f12410e = runnable;
        this.f12411i = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m13879a(Future<?> future) {
        if (this.f12412j == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f12411i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13880b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f12408k) {
                return;
            }
            if (future2 == f12409l) {
                m13879a(future);
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p167Q6.Disposable
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f12408k || future == (futureTask = f12409l) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        m13879a(future);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        String str;
        Future<?> future = get();
        if (future == f12408k) {
            str = "Finished";
        } else if (future == f12409l) {
            str = "Disposed";
        } else if (this.f12412j != null) {
            str = "Running on " + this.f12412j;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
