package ch.qos.logback.core.spi;

public class ScanException extends Exception {
    private static final long serialVersionUID = -3132040414328475658L;
    Throwable cause;

    public ScanException(String text) {
        super(text);
    }

    public ScanException(String text, Throwable throwable) {
        super(text);
        this.cause = throwable;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
