package p553z8;

/* JADX INFO: renamed from: z8.l, reason: use source file name */
/* JADX INFO: compiled from: SingleThreadValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class SingleThreadValue<T> {

    /* JADX INFO: renamed from: a */
    public final T f42547a;

    /* JADX INFO: renamed from: b */
    public final Thread f42548b = Thread.currentThread();

    public SingleThreadValue(T t10) {
        this.f42547a = t10;
    }

    /* JADX INFO: renamed from: a */
    public T m40886a() {
        if (m40887b()) {
            return this.f42547a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    /* JADX INFO: renamed from: b */
    public boolean m40887b() {
        return this.f42548b == Thread.currentThread();
    }
}
