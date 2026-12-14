package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$acquireTransactionThread$2$2 implements Runnable {
    final X7.l $continuation;
    final X7.n0 $controlJob;

    public RoomDatabaseKt$acquireTransactionThread$2$2(X7.l item, X7.n0 item2) {
        this.$continuation = item;
        this.$controlJob = item2;
    }

    public final void run() {
        X7.l item = this.$continuation;
        X7.n0 item2 = this.$controlJob;
        androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 item3 = new androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1(item, item2, (r6.d) null);
        X7.g.d((r6.g) null, (kotlin.jvm.functions.Function2) item3, 1, (Object) null);
    }
}
