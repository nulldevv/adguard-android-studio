package androidx.room;

/** CoroutinesRoom.kt */
final class CoroutinesRoom$Companion$execute$4$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.CancellationSignal $cancellationSignal;
    final P8.n0 $job;

    public CoroutinesRoom$Companion$execute$4$1(android.os.CancellationSignal cancellationSignal, P8.n0 item) {
        super(1);
        this.$cancellationSignal = cancellationSignal;
        this.$job = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        android.os.CancellationSignal cancellationSignal = this.$cancellationSignal;
        androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.cancel(cancellationSignal);
        P8.n0 item = this.$job;
        P8.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
