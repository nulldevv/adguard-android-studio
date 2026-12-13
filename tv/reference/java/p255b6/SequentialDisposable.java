package p255b6;

import java.util.concurrent.atomic.AtomicReference;
import p222Y5.Disposable;

/* JADX INFO: renamed from: b6.d, reason: use source file name */
/* JADX INFO: compiled from: SequentialDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    public SequentialDisposable() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m10027a(Disposable disposable) {
        return DisposableHelper.replace(this, disposable);
    }

    @Override // p222Y5.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public SequentialDisposable(Disposable disposable) {
        lazySet(disposable);
    }
}
