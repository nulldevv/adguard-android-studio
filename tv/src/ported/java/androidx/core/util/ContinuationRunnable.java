package androidx.core.util;

/** Runnable.kt */
final class ContinuationRunnable extends java.util.concurrent.atomic.AtomicBoolean implements Runnable {
    private final r6.d continuation;

    public ContinuationRunnable(r6.d item) {
        super(false);
        this.continuation = item;
    }

    public void run() {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        r6.d item = this.continuation;
        m6.o$a item2 = m6.o.e;
        m6.E item3 = m6.E.a;
        Object object = m6.o.a((Object) item3);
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
