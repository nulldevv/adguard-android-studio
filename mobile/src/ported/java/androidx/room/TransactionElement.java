package androidx.room;

/** RoomDatabaseExt.kt */
public final class TransactionElement implements j7.g$b {
    public static final androidx.room.TransactionElement$Key Key;
    private final java.util.concurrent.atomic.AtomicInteger referenceCount;
    private final j7.e transactionDispatcher;
    private final P8.n0 transactionThreadControlJob;

    static {
        androidx.room.TransactionElement$Key key = new androidx.room.TransactionElement$Key((kotlin.jvm.internal.h) null);
        Key = key;
    }

    public TransactionElement(P8.n0 transactionThreadControlJob, j7.e transactionDispatcher) {
        kotlin.jvm.internal.p.g((Object) transactionThreadControlJob, "transactionThreadControlJob");
        kotlin.jvm.internal.p.g((Object) transactionDispatcher, "transactionDispatcher");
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
        return j7.g$b$a.a((j7.g$b) this, object, function2);
    }

    public j7.g$b get(j7.g$c item) {
        return j7.g$b$a.b((j7.g$b) this, item);
    }

    public j7.g$c getKey() {
        androidx.room.TransactionElement$Key key = androidx.room.TransactionElement.Key;
        return key;
    }

    public final j7.e getTransactionDispatcher$room_ktx_release() {
        return this.transactionDispatcher;
    }

    public j7.g minusKey(j7.g$c item) {
        return j7.g$b$a.c((j7.g$b) this, item);
    }

    public j7.g plus(j7.g item) {
        return j7.g$b$a.d((j7.g$b) this, item);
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
        P8.n0 item = this.transactionThreadControlJob;
        P8.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
