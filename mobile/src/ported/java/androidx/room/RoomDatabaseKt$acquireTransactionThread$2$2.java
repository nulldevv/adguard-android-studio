package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$acquireTransactionThread$2$2 implements Runnable {
    final P8.l $continuation;
    final P8.n0 $controlJob;

    public RoomDatabaseKt$acquireTransactionThread$2$2(P8.l item, P8.n0 item2) {
        this.$continuation = item;
        this.$controlJob = item2;
    }

    public final void run() {
        P8.l item = this.$continuation;
        P8.n0 item2 = this.$controlJob;
        androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 item3 = new androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1(item, item2, (j7.d) null);
        P8.g.d((j7.g) null, (kotlin.jvm.functions.Function2) item3, 1, (Object) null);
    }
}
