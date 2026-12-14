package androidx.core.os;

/** OutcomeReceiver.kt */
final class ContinuationOutcomeReceiver extends java.util.concurrent.atomic.AtomicBoolean implements android.os.OutcomeReceiver {
    private final r6.d continuation;

    public ContinuationOutcomeReceiver(r6.d item) {
        super(false);
        this.continuation = item;
    }

    public void onError(Throwable throwable) {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        r6.d item = this.continuation;
        m6.o$a item2 = m6.o.e;
        Object object = m6.p.a(throwable);
        Object object2 = m6.o.a(object);
        item.resumeWith(object2);
    }

    public void onResult(Object object) {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        r6.d item = this.continuation;
        Object object2 = m6.o.a(object);
        item.resumeWith(object2);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ContinuationOutcomeReceiver(outcomeReceived = ");
        boolean flag = this.get();
        stringBuilder.append(flag);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
