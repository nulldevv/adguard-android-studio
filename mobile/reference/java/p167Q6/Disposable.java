package p167Q6;

import java.util.Objects;
import p197T6.EmptyDisposable;

/* JADX INFO: renamed from: Q6.b, reason: use source file name */
/* JADX INFO: compiled from: Disposable.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Disposable {
    /* JADX INFO: renamed from: d */
    static Disposable m10243d(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    /* JADX INFO: renamed from: e */
    static Disposable m10244e() {
        return EmptyDisposable.INSTANCE;
    }

    void dispose();
}
