package androidx.room;

/** RoomDatabaseExt.kt */
final class RoomDatabaseKt$createTransactionContext$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final X7.u $controlJob;

    public RoomDatabaseKt$createTransactionContext$2(X7.u item) {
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
        X7.u item = this.$controlJob;
        X7.n0$a.a((X7.n0) item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
