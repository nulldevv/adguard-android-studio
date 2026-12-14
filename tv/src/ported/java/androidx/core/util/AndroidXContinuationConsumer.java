package androidx.core.util;

/** AndroidXConsumer.kt */
final class AndroidXContinuationConsumer extends java.util.concurrent.atomic.AtomicBoolean implements androidx.core.util.Consumer {
    private final r6.d continuation;

    public AndroidXContinuationConsumer(r6.d item) {
        super(false);
        this.continuation = item;
    }

    public void accept(Object object) {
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
        stringBuilder.append("ContinuationConsumer(resultAccepted = ");
        boolean flag = this.get();
        stringBuilder.append(flag);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
