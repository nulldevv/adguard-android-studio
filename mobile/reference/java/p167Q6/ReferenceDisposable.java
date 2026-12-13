package p167Q6;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Q6.d, reason: use source file name */
/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t10) {
        super(t10);
        Objects.requireNonNull(t10, "value is null");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10245a() {
        return get() == null;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo10246b(T t10);

    @Override // p167Q6.Disposable
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo10246b(andSet);
    }
}
