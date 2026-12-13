package p071H7;

/* JADX INFO: renamed from: H7.l, reason: use source file name */
/* JADX INFO: compiled from: SingleThreadValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class SingleThreadValue<T> {

    /* JADX INFO: renamed from: a */
    public final T f1972a;

    /* JADX INFO: renamed from: b */
    public final Thread f1973b = Thread.currentThread();

    public SingleThreadValue(T t9) {
        this.f1972a = t9;
    }

    /* JADX INFO: renamed from: a */
    public T m2344a() {
        if (m2345b()) {
            return this.f1972a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    /* JADX INFO: renamed from: b */
    public boolean m2345b() {
        return this.f1973b == Thread.currentThread();
    }
}
