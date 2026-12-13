package p222Y5;

import java.util.Objects;
import p255b6.EmptyDisposable;

/* JADX INFO: renamed from: Y5.b, reason: use source file name */
/* JADX INFO: compiled from: Disposable.java */
/* JADX INFO: loaded from: classes2.dex */
public interface Disposable {
    /* JADX INFO: renamed from: d */
    static Disposable m8293d(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    /* JADX INFO: renamed from: e */
    static Disposable m8294e() {
        return EmptyDisposable.INSTANCE;
    }

    void dispose();
}
