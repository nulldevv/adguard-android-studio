package p197T6;

import java.util.concurrent.atomic.AtomicReference;
import p167Q6.Disposable;

/* JADX INFO: renamed from: T6.d, reason: use source file name */
/* JADX INFO: compiled from: SequentialDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    public SequentialDisposable() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m11628a(Disposable disposable) {
        return DisposableHelper.replace(this, disposable);
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public SequentialDisposable(Disposable disposable) {
        lazySet(disposable);
    }
}
