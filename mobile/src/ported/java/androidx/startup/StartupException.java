package androidx.startup;

/** StartupException.java */
public final class StartupException extends RuntimeException {
    public StartupException(String text) {
        super(text);
    }

    public StartupException(String text, Throwable throwable) {
        super(text, throwable);
    }

    public StartupException(Throwable throwable) {
        super(throwable);
    }
}
