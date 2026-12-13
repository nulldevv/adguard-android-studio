package p213X5;

import p222Y5.Disposable;

/* JADX INFO: renamed from: X5.c, reason: use source file name */
/* JADX INFO: compiled from: MaybeObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MaybeObserver<T> {
    /* JADX INFO: renamed from: a */
    void m7671a();

    /* JADX INFO: renamed from: b */
    void m7672b(Disposable disposable);

    void onError(Throwable th);
}
