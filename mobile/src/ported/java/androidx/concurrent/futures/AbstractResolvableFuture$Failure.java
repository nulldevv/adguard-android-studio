package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$Failure {
    static final androidx.concurrent.futures.AbstractResolvableFuture$Failure FALLBACK_INSTANCE;
    final Throwable exception;

    static {
        androidx.concurrent.futures.AbstractResolvableFuture$Failure$1 item = new androidx.concurrent.futures.AbstractResolvableFuture$Failure$1("Failure occurred while trying to finish a future.");
        androidx.concurrent.futures.AbstractResolvableFuture$Failure failure = new androidx.concurrent.futures.AbstractResolvableFuture$Failure((Throwable) item);
        FALLBACK_INSTANCE = failure;
    }

    public AbstractResolvableFuture$Failure(Throwable throwable) {
        Object object = androidx.concurrent.futures.AbstractResolvableFuture.checkNotNull((Object) throwable);
        Throwable throwable2 = (Throwable) object;
        this.exception = throwable2;
    }
}
