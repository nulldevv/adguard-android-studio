package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$Failure {
    static final androidx.work.impl.utils.futures.AbstractFuture$Failure FALLBACK_INSTANCE;
    final Throwable exception;

    static {
        androidx.work.impl.utils.futures.AbstractFuture$Failure$1 item = new androidx.work.impl.utils.futures.AbstractFuture$Failure$1("Failure occurred while trying to finish a future.");
        androidx.work.impl.utils.futures.AbstractFuture$Failure failure = new androidx.work.impl.utils.futures.AbstractFuture$Failure((Throwable) item);
        FALLBACK_INSTANCE = failure;
    }

    public AbstractFuture$Failure(Throwable throwable) {
        Object object = androidx.work.impl.utils.futures.AbstractFuture.checkNotNull((Object) throwable);
        Throwable throwable2 = (Throwable) object;
        this.exception = throwable2;
    }
}
