package ch.qos.logback.core;

public class LogbackException extends RuntimeException {
    private static final long serialVersionUID = -799956346239073266L;

    public LogbackException(String text) {
        super(text);
    }

    public LogbackException(String text, Throwable throwable) {
        super(text, throwable);
    }
}
