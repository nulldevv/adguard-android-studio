package androidx.room;

/** R8$$SyntheticClass */
public final class z implements Runnable {
    public final Runnable e;
    public final androidx.room.TransactionExecutor i;

    public z(Runnable runnable, androidx.room.TransactionExecutor transactionExecutor) {
        this.e = runnable;
        this.i = transactionExecutor;
    }

    public final void run() {
        Runnable runnable = this.e;
        androidx.room.TransactionExecutor transactionExecutor = this.i;
        androidx.room.TransactionExecutor.a(runnable, transactionExecutor);
    }
}
