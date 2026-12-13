package p157P6;

import p167Q6.Disposable;

/* JADX INFO: renamed from: P6.c, reason: use source file name */
/* JADX INFO: compiled from: MaybeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public interface MaybeObserver<T> {
    /* JADX INFO: renamed from: a */
    void m9682a();

    /* JADX INFO: renamed from: b */
    void m9683b(Disposable disposable);

    void onError(Throwable th);
}
