package ch.qos.logback.core.util;

public class PropertySetterException extends Exception {
    private static final long serialVersionUID = -2771077768281663949L;

    public PropertySetterException(String text) {
        super(text);
    }

    public PropertySetterException(String text, Throwable throwable) {
        super(text, throwable);
    }

    public PropertySetterException(Throwable throwable) {
        super(throwable);
    }
}
