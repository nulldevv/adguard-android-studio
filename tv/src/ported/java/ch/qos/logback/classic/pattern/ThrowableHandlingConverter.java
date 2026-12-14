package ch.qos.logback.classic.pattern;

public abstract class ThrowableHandlingConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public ThrowableHandlingConverter() {
        super();
    }

    public boolean handlesThrowable() {
        return true;
    }
}
