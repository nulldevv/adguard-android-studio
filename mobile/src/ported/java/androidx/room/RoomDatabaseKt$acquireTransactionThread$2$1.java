package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$acquireTransactionThread$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final P8.n0 $controlJob;

    public RoomDatabaseKt$acquireTransactionThread$2$1(P8.n0 item) {
        super(1);
        this.$controlJob = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        P8.n0 item = this.$controlJob;
        P8.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
