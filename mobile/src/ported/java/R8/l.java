package R8;

/** Channels.common.kt */
public final class l {
    private l() {}

    public static final void a(R8.t item, Throwable throwable) {
        if (throwable == null) {
            item.i((java.util.concurrent.CancellationException) null);
            return;
        }
        boolean flag = throwable instanceof java.util.concurrent.CancellationException;
        if (!flag) {
            if (0 != 0) {
                item.i((java.util.concurrent.CancellationException) null);
                return;
            }
            java.util.concurrent.CancellationException cancellationException = P8.c0.a("Channel was consumed, consumer had failed", throwable);
            item.i(cancellationException);
            return;
        }
        java.util.concurrent.CancellationException cancellationException2 = (java.util.concurrent.CancellationException) throwable;
        if (cancellationException2 != null) {
            item.i(cancellationException2);
            return;
        }
        java.util.concurrent.CancellationException cancellationException3 = P8.c0.a("Channel was consumed, consumer had failed", throwable);
        item.i(cancellationException3);
    }
}
