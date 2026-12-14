package androidx.core.util;

/** Runnable.kt */
final class ContinuationRunnable extends java.util.concurrent.atomic.AtomicBoolean implements Runnable {
    private final j7.d continuation;

    public ContinuationRunnable(j7.d item) {
        super(false);
        this.continuation = item;
    }

    public void run() {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        j7.d item = this.continuation;
        e7.o$a item2 = e7.o.e;
        e7.E item3 = e7.E.a;
        Object object = e7.o.a((Object) item3);
        item.resumeWith(object);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ContinuationRunnable(ran = ");
        boolean flag = this.get();
        stringBuilder.append(flag);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
