package androidx.room;

/** CoroutinesRoom.kt */
final class CoroutinesRoom$Companion$execute$4$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final android.os.CancellationSignal $cancellationSignal;
    final X7.n0 $job;

    public CoroutinesRoom$Companion$execute$4$1(android.os.CancellationSignal cancellationSignal, X7.n0 item) {
        super(1);
        this.$cancellationSignal = cancellationSignal;
        this.$job = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        android.os.CancellationSignal cancellationSignal = this.$cancellationSignal;
        androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.cancel(cancellationSignal);
        X7.n0 item = this.$job;
        X7.n0$a.a(item, (java.util.concurrent.CancellationException) null, 1, (Object) null);
    }
}
