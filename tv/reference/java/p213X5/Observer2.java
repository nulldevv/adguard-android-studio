package p213X5;

import p222Y5.Disposable;

/* JADX INFO: renamed from: X5.f, reason: use source file name */
/* JADX INFO: compiled from: Observer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface Observer2<T> {
    /* JADX INFO: renamed from: a */
    void mo7680a();

    /* JADX INFO: renamed from: b */
    void mo7681b(Disposable disposable);

    /* JADX INFO: renamed from: c */
    void mo7682c(T t9);

    void onError(Throwable th);
}
