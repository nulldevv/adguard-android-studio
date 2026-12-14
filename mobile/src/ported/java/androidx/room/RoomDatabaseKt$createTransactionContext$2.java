package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$createTransactionContext$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final P8.u $controlJob;

    public RoomDatabaseKt$createTransactionContext$2(P8.u item) {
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
        P8.u item = this.$controlJob;
        P8.n0$a.a((P8.n0) item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
