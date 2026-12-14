package ch.qos.logback.core.joran.spi;

public class JoranException extends Exception {
    private static final long serialVersionUID = 1112493363728774021L;

    public JoranException(String text) {
        super(text);
    }

    public JoranException(String text, Throwable throwable) {
        super(text, throwable);
    }
}
