package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$Cancellation {
    static final AbstractResolvableFuture$Cancellation CAUSELESS_CANCELLED;
    static final AbstractResolvableFuture$Cancellation CAUSELESS_INTERRUPTED;
    final Throwable cause;
    final boolean wasInterrupted;

    static {
        if (AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES) {
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
        } else {
            CAUSELESS_CANCELLED = new AbstractResolvableFuture$Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new AbstractResolvableFuture$Cancellation(true, null);
        }
    }

    public AbstractResolvableFuture$Cancellation(boolean wasInterrupted, Throwable cause) {
        this.wasInterrupted = wasInterrupted;
        this.cause = cause;
    }
}
