package P8;

/** Exceptions.kt */
public final class c0 {
    private c0() {}

    public static final java.util.concurrent.CancellationException a(String text, Throwable throwable) {
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException(text);
        ((Throwable) cancellationException).initCause(throwable);
        return cancellationException;
    }
}
