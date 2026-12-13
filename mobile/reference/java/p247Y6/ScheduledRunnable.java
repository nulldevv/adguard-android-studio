package p247Y6;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p167Q6.Disposable;
import p167Q6.DisposableContainer;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: Y6.j, reason: use source file name */
/* JADX INFO: compiled from: ScheduledRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {

    /* JADX INFO: renamed from: i */
    public static final Object f12477i = new Object();

    /* JADX INFO: renamed from: j */
    public static final Object f12478j = new Object();

    /* JADX INFO: renamed from: k */
    public static final Object f12479k = new Object();

    /* JADX INFO: renamed from: l */
    public static final Object f12480l = new Object();

    /* JADX INFO: renamed from: e */
    public final Runnable f12481e;

    public ScheduledRunnable(Runnable runnable, DisposableContainer disposableContainer) {
        super(3);
        this.f12481e = runnable;
        lazySet(0, disposableContainer);
    }

    /* JADX INFO: renamed from: a */
    public void m13901a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f12480l) {
                return;
            }
            if (obj == f12478j) {
                future.cancel(false);
                return;
            } else if (obj == f12479k) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f12480l || obj5 == (obj3 = f12478j) || obj5 == (obj4 = f12479k)) {
                break;
            }
            boolean z9 = get(2) != Thread.currentThread();
            if (z9) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 == null) {
                    break;
                }
                ((Future) obj5).cancel(z9);
                break;
            }
        }
        do {
            obj = get(0);
            if (obj == f12480l || obj == (obj2 = f12477i) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((DisposableContainer) obj).mo10238a(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.f12481e.run();
            Object obj3 = get(0);
            if (obj3 != f12477i && compareAndSet(0, obj3, f12480l) && obj3 != null) {
                ((DisposableContainer) obj3).mo10238a(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == f12478j || obj2 == f12479k) {
                    break;
                }
            } while (!compareAndSet(1, obj2, f12480l));
            lazySet(2, null);
        } catch (Throwable th) {
            try {
                RxJavaPlugins.m15686k(th);
                throw th;
            } catch (Throwable th2) {
                Object obj4 = get(0);
                if (obj4 != f12477i && compareAndSet(0, obj4, f12480l) && obj4 != null) {
                    ((DisposableContainer) obj4).mo10238a(this);
                }
                do {
                    obj = get(1);
                    if (obj == f12478j || obj == f12479k) {
                        break;
                    }
                } while (!compareAndSet(1, obj, f12480l));
                lazySet(2, null);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public String toString() {
        String str;
        Object obj = get(1);
        if (obj == f12480l) {
            str = "Finished";
        } else if (obj == f12478j) {
            str = "Disposed(Sync)";
        } else if (obj == f12479k) {
            str = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            if (obj2 == null) {
                str = "Waiting";
            } else {
                str = "Running on " + obj2;
            }
        }
        return ScheduledRunnable.class.getSimpleName() + "[" + str + "]";
    }
}
