package p418q8;

/* JADX INFO: renamed from: q8.a, reason: use source file name */
/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Subscriber<T> {
    /* JADX INFO: renamed from: a */
    void m23639a();

    /* JADX INFO: renamed from: b */
    void m23640b(Subscription subscription);

    /* JADX INFO: renamed from: c */
    void m23641c(T t9);

    void onError(Throwable th);
}
