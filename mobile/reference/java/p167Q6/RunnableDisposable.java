package p167Q6;

/* JADX INFO: renamed from: Q6.e, reason: use source file name */
/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    public RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // p167Q6.ReferenceDisposable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo10246b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + m10245a() + ", " + get() + ")";
    }
}
