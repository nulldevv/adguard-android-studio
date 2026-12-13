package p157P6;

import p167Q6.Disposable;

/* JADX INFO: renamed from: P6.f, reason: use source file name */
/* JADX INFO: compiled from: Observer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Observer2<T> {
    /* JADX INFO: renamed from: a */
    void mo9691a();

    /* JADX INFO: renamed from: b */
    void mo9692b(Disposable disposable);

    /* JADX INFO: renamed from: c */
    void mo9693c(T t10);

    void onError(Throwable th);
}
