package p424n9;

/* JADX INFO: renamed from: n9.a, reason: use source file name */
/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Subscriber<T> {
    /* JADX INFO: renamed from: a */
    void m35457a();

    /* JADX INFO: renamed from: b */
    void m35458b(Subscription subscription);

    /* JADX INFO: renamed from: c */
    void m35459c(T t10);

    void onError(Throwable th);
}
