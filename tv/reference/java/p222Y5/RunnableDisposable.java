package p222Y5;

/* JADX INFO: renamed from: Y5.e, reason: use source file name */
/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    public RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // p222Y5.ReferenceDisposable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo8296b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + m8295a() + ", " + get() + ")";
    }
}
