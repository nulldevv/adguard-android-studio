package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$Cancellation {
    static final AbstractFuture$Cancellation CAUSELESS_CANCELLED;
    static final AbstractFuture$Cancellation CAUSELESS_INTERRUPTED;
    final Throwable cause;
    final boolean wasInterrupted;

    static {
        if (AbstractFuture.GENERATE_CANCELLATION_CAUSES) {
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
        } else {
            CAUSELESS_CANCELLED = new AbstractFuture$Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new AbstractFuture$Cancellation(true, null);
        }
    }

    public AbstractFuture$Cancellation(boolean wasInterrupted, Throwable cause) {
        this.wasInterrupted = wasInterrupted;
        this.cause = cause;
    }
}
