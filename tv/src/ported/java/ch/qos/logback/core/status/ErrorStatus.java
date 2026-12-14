package ch.qos.logback.core.status;

public class ErrorStatus extends ch.qos.logback.core.status.StatusBase {
    public ErrorStatus(String text, Object object) {
        super(2, text, object);
    }

    public ErrorStatus(String text, Object object, Throwable throwable) {
        super(2, text, object, throwable);
    }
}
