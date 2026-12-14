package androidx.room;

/** RoomDatabaseExt.kt */
public final class TransactionElement implements r6.g$b {
    public static final androidx.room.TransactionElement$Key Key;
    private final java.util.concurrent.atomic.AtomicInteger referenceCount;
    private final r6.e transactionDispatcher;
    private final X7.n0 transactionThreadControlJob;

    static {
        androidx.room.TransactionElement$Key key = new androidx.room.TransactionElement$Key((kotlin.jvm.internal.h) null);
        Key = key;
    }

    public TransactionElement(X7.n0 transactionThreadControlJob, r6.e transactionDispatcher) {
        kotlin.jvm.internal.p.f((Object) transactionThreadControlJob, "transactionThreadControlJob");
        kotlin.jvm.internal.p.f((Object) transactionDispatcher, "transactionDispatcher");
        this.transactionThreadControlJob = transactionThreadControlJob;
        this.transactionDispatcher = transactionDispatcher;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.referenceCount = atomicInteger;
    }

    public final void acquire() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.referenceCount;
        atomicInteger.incrementAndGet();
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return r6.g$b$a.a((r6.g$b) this, object, function2);
    }

    public r6.g$b get(r6.g$c item) {
        return r6.g$b$a.b((r6.g$b) this, item);
    }

    public r6.g$c getKey() {
        androidx.room.TransactionElement$Key key = androidx.room.TransactionElement.Key;
        return key;
    }

    public final r6.e getTransactionDispatcher$room_ktx_release() {
        return this.transactionDispatcher;
    }

    public r6.g minusKey(r6.g$c item) {
        return r6.g$b$a.c((r6.g$b) this, item);
    }

    public r6.g plus(r6.g item) {
        return r6.g$b$a.d((r6.g$b) this, item);
    }

    public final void release() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.referenceCount;
        int value = atomicInteger.decrementAndGet();
        if (value < 0) {
            IllegalStateException illegalStateException = new IllegalStateException("Transaction was never started or was already released.");
            throw illegalStateException;
        }
        if (value != 0) {
            return;
        }
        X7.n0 item = this.transactionThreadControlJob;
        X7.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
