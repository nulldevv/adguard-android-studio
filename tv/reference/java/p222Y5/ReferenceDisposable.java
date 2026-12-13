package p222Y5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Y5.d, reason: use source file name */
/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t9) {
        super(t9);
        Objects.requireNonNull(t9, "value is null");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8295a() {
        return get() == null;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo8296b(T t9);

    @Override // p222Y5.Disposable
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo8296b(andSet);
    }
}
