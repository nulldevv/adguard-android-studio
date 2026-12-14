package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$acquireTransactionThread$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final X7.n0 $controlJob;

    public RoomDatabaseKt$acquireTransactionThread$2$1(X7.n0 item) {
        super(1);
        this.$controlJob = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        X7.n0 item = this.$controlJob;
        X7.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
